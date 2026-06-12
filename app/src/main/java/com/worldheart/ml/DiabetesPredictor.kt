package com.worldheart.ml

import android.content.Context
import android.util.Log
import com.worldheart.data.model.HealthMetrics
import com.worldheart.data.model.Prediction
import com.worldheart.data.model.PredictionResponse
import com.worldheart.data.model.RiskLevel
import org.tensorflow.lite.Interpreter
import java.io.FileInputStream
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.channels.FileChannel
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DiabetesPredictor @Inject constructor(
    private val context: Context
) {
    private var interpreter: Interpreter? = null

    companion object {
        private const val TAG = "DiabetesPredictor"
        private const val MODEL_PATH = "models/diabetes_model.tflite"
        private const val INPUT_SIZE = 8
        private const val OUTPUT_SIZE = 2
    }

    init {
        try {
            initializeModel()
        } catch (e: Exception) {
            Log.e(TAG, "Failed to initialize model: ${e.message}. Using heuristic predictions.")
        }
    }

    private fun initializeModel() {
        try {
            val modelBuffer = loadModelFile()
            val options = Interpreter.Options().apply {
                setNumThreads(4)
                Log.d(TAG, "Using CPU for inference")
            }
            interpreter = Interpreter(modelBuffer, options)
            Log.d(TAG, "TensorFlow Lite model initialized successfully")
        } catch (e: Exception) {
            Log.e(TAG, "Failed to initialize model: ${e.message}")
        }
    }

    private fun loadModelFile(): ByteBuffer {
        val assetManager = context.assets
        val fileDescriptor = assetManager.openFd(MODEL_PATH)
        val inputStream = FileInputStream(fileDescriptor.fileDescriptor)
        val fileChannel = inputStream.channel
        val startOffset = fileDescriptor.startOffset
        val declaredLength = fileDescriptor.declaredLength
        return fileChannel.map(FileChannel.MapMode.READ_ONLY, startOffset, declaredLength).also {
            inputStream.close()
        }
    }

    fun predict(healthMetrics: HealthMetrics): PredictionResponse {
        if (interpreter == null) {
            Log.w(TAG, "Model not initialized, using heuristic prediction")
            return createHeuristicPrediction(healthMetrics)
        }

        val startTime = System.currentTimeMillis()

        return try {
            val inputData = prepareInputData(healthMetrics)
            val inputBuffer = ByteBuffer.allocateDirect(INPUT_SIZE * 4).apply {
                order(ByteOrder.nativeOrder())
                asFloatBuffer().put(inputData)
            }
            val outputBuffer = Array(1) { FloatArray(OUTPUT_SIZE) }
            interpreter?.run(inputBuffer, outputBuffer)

            val results = outputBuffer[0]
            val noDiabetesProbability = results[0]
            val diabetesProbability = results[1]

            val prediction = if (diabetesProbability > noDiabetesProbability) {
                Prediction.DIABETES
            } else {
                Prediction.NO_DIABETES
            }

            val probability = if (prediction == Prediction.DIABETES) {
                diabetesProbability
            } else {
                noDiabetesProbability
            }

            val riskLevel = calculateRiskLevel(probability, prediction)
            val processingTime = System.currentTimeMillis() - startTime

            Log.d(TAG, "Prediction completed in ${processingTime}ms: $prediction (${probability * 100}%)")

            PredictionResponse(
                prediction = prediction,
                probability = probability.toDouble(),
                riskLevel = riskLevel,
                confidence = probability.toDouble(),
                recommendations = generateRecommendations(riskLevel, healthMetrics),
                featureImportance = calculateFeatureImportance(healthMetrics),
                modelVersion = "1.0.0",
                processingTime = processingTime
            )
        } catch (e: Exception) {
            Log.e(TAG, "Prediction failed: ${e.message}")
            throw RuntimeException("Prediction failed", e)
        }
    }

    private fun prepareInputData(metrics: HealthMetrics): FloatArray {
        return floatArrayOf(
            metrics.pregnancies.toFloat(),
            metrics.glucose.toFloat(),
            metrics.bloodPressure.toFloat(),
            metrics.skinThickness.toFloat(),
            metrics.insulin.toFloat(),
            metrics.bmi.toFloat(),
            metrics.diabetesPedigreeFunction.toFloat(),
            metrics.age.toFloat()
        )
    }

    private fun calculateRiskLevel(probability: Float, prediction: Prediction): RiskLevel {
        val prob = probability * 100
        return when {
            prediction == Prediction.NO_DIABETES -> RiskLevel.LOW
            prob >= 80 -> RiskLevel.CRITICAL
            prob >= 60 -> RiskLevel.HIGH
            prob >= 40 -> RiskLevel.MEDIUM
            else -> RiskLevel.LOW
        }
    }

    private fun generateRecommendations(riskLevel: RiskLevel, metrics: HealthMetrics): List<String> {
        val recommendations = mutableListOf<String>()
        when (riskLevel) {
            RiskLevel.CRITICAL -> {
                recommendations.add("Seek medical evaluation soon for blood sugar testing (e.g. HbA1c, fasting glucose)")
                recommendations.add("Discuss results with a primary care physician or endocrinologist")
                recommendations.add("Do not ignore frequent thirst, urination, or unexplained weight change")
            }
            RiskLevel.HIGH -> {
                recommendations.add("Schedule a clinical diabetes screening with your healthcare provider")
                recommendations.add("Focus on balanced meals, portion control, and regular physical activity")
                recommendations.add("Limit sugary drinks and refined carbohydrates where possible")
            }
            RiskLevel.MEDIUM -> {
                recommendations.add("Maintain a healthy weight and stay physically active")
                recommendations.add("Monitor glucose if your clinician has advised screening")
                recommendations.add("Choose whole foods with fiber to support steady blood sugar")
            }
            RiskLevel.LOW -> {
                recommendations.add("Keep up routine check-ups and periodic blood work as recommended")
                recommendations.add("Stay active and follow a balanced diet")
                recommendations.add("This tool is informational only—not a medical diagnosis")
            }
        }
        if (metrics.glucose >= 126) {
            recommendations.add("Glucose in the diabetic range on a lab test warrants clinical follow-up")
        }
        if (metrics.bmi >= 30) {
            recommendations.add("Higher BMI increases diabetes risk; weight management can help")
        }
        if (metrics.age >= 45) {
            recommendations.add("Adults 45+ are often advised periodic diabetes screening—ask your clinician")
        }
        return recommendations.take(5)
    }

    private fun calculateFeatureImportance(metrics: HealthMetrics): Map<String, Double> {
        return mapOf(
            "glucose" to (metrics.glucose / 250.0).coerceIn(0.0, 1.0),
            "bmi" to (metrics.bmi / 40.0).coerceIn(0.0, 1.0),
            "age" to (metrics.age / 100.0).coerceIn(0.0, 1.0),
            "insulin" to (metrics.insulin / 900.0).coerceIn(0.0, 1.0),
            "pedigree" to (metrics.diabetesPedigreeFunction / 2.0).coerceIn(0.0, 1.0)
        )
    }

    private fun createHeuristicPrediction(healthMetrics: HealthMetrics): PredictionResponse {
        val riskScore = calculateHeuristicRiskScore(healthMetrics)
        val probability = (riskScore / 100.0).coerceIn(0.0, 1.0)
        val prediction = if (probability > 0.5) Prediction.DIABETES else Prediction.NO_DIABETES
        val riskLevel = when {
            probability >= 0.8 -> RiskLevel.CRITICAL
            probability >= 0.6 -> RiskLevel.HIGH
            probability >= 0.4 -> RiskLevel.MEDIUM
            else -> RiskLevel.LOW
        }
        return PredictionResponse(
            prediction = prediction,
            probability = probability,
            riskLevel = riskLevel,
            confidence = 0.75,
            recommendations = generateRecommendations(riskLevel, healthMetrics),
            featureImportance = calculateFeatureImportance(healthMetrics),
            modelVersion = "1.0.0-heuristic",
            processingTime = 50
        )
    }

    private fun calculateHeuristicRiskScore(metrics: HealthMetrics): Double {
        var score = 0.0
        score += metrics.glucose * 0.15
        score += metrics.bmi * 1.2
        score += metrics.age * 0.25
        score += metrics.diabetesPedigreeFunction * 15.0
        score += metrics.pregnancies * 1.5
        score += if (metrics.insulin > 200) 8.0 else metrics.insulin / 120.0
        score += if (metrics.bloodPressure > 90) 5.0 else 0.0
        return score.coerceIn(0.0, 100.0)
    }

    fun close() {
        try {
            interpreter?.close()
            Log.d(TAG, "Model resources released")
        } catch (e: Exception) {
            Log.e(TAG, "Error releasing model resources: ${e.message}")
        }
    }
}
