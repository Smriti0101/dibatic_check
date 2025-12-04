package com.worldheart.ml

import android.content.Context
import android.util.Log
import com.worldheart.data.model.HealthMetrics
import com.worldheart.data.model.Prediction
import com.worldheart.data.model.PredictionResponse
import com.worldheart.data.model.RiskLevel
import org.tensorflow.lite.Interpreter
import org.tensorflow.lite.gpu.CompatibilityList
import org.tensorflow.lite.gpu.GpuDelegate
import java.io.FileInputStream
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.nio.channels.FileChannel
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HeartDiseasePredictor @Inject constructor(
    private val context: Context
) {
    private var interpreter: Interpreter? = null
    private var gpuDelegate: GpuDelegate? = null
    
    companion object {
        private const val TAG = "HeartDiseasePredictor"
        private const val MODEL_PATH = "models/heart_disease_model.tflite"
        private const val INPUT_SIZE = 13
        private const val OUTPUT_SIZE = 2
    }

    init {
        try {
            initializeModel()
        } catch (e: Exception) {
            Log.e(TAG, "Failed to initialize model: ${e.message}. Using mock predictions.")
            // Continue without model - will use mock predictions
        }
    }

    private fun initializeModel() {
        try {
            val modelBuffer = loadModelFile()
            val options = Interpreter.Options().apply {
                setNumThreads(4)
                
                // GPU acceleration disabled for compatibility
                // Will use CPU for inference
                Log.d(TAG, "Using CPU for inference")
            }
            
            interpreter = Interpreter(modelBuffer, options)
            Log.d(TAG, "TensorFlow Lite model initialized successfully")
        } catch (e: Exception) {
            Log.e(TAG, "Failed to initialize model: ${e.message}")
            // Don't throw - allow app to continue with mock predictions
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
        // If model is not available, use mock prediction
        if (interpreter == null) {
            Log.w(TAG, "Model not initialized, using mock prediction")
            return createMockPrediction(healthMetrics)
        }

        val startTime = System.currentTimeMillis()
        
        try {
            // Prepare input data
            val inputData = prepareInputData(healthMetrics)
            val inputBuffer = ByteBuffer.allocateDirect(INPUT_SIZE * 4).apply {
                order(ByteOrder.nativeOrder())
                asFloatBuffer().put(inputData)
            }

            // Prepare output buffer
            val outputBuffer = Array(1) { FloatArray(OUTPUT_SIZE) }

            // Run inference
            interpreter?.run(inputBuffer, outputBuffer)

            // Process results
            val results = outputBuffer[0]
            val noDiseaseProbability = results[0]
            val diseaseProbability = results[1]

            val prediction = if (diseaseProbability > noDiseaseProbability) {
                Prediction.HEART_DISEASE
            } else {
                Prediction.NO_HEART_DISEASE
            }

            val probability = if (prediction == Prediction.HEART_DISEASE) {
                diseaseProbability
            } else {
                noDiseaseProbability
            }

            val riskLevel = calculateRiskLevel(probability, prediction)
            val confidence = probability
            val recommendations = generateRecommendations(riskLevel, healthMetrics)
            val featureImportance = calculateFeatureImportance(healthMetrics)

            val processingTime = System.currentTimeMillis() - startTime

            Log.d(TAG, "Prediction completed in ${processingTime}ms")
            Log.d(TAG, "Result: $prediction (${probability * 100}%)")

            return PredictionResponse(
                prediction = prediction,
                probability = probability.toDouble(),
                riskLevel = riskLevel,
                confidence = confidence.toDouble(),
                recommendations = recommendations,
                featureImportance = featureImportance,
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
            metrics.age.toFloat(),
            metrics.gender.toFloat(),
            metrics.chestPainType.toFloat(),
            metrics.restingBloodPressure.toFloat(),
            metrics.cholesterol.toFloat(),
            metrics.fastingBloodSugar.toFloat(),
            metrics.restingEcg.toFloat(),
            metrics.maxHeartRate.toFloat(),
            metrics.exerciseInducedAngina.toFloat(),
            metrics.oldpeak.toFloat(),
            metrics.slope.toFloat(),
            metrics.ca.toFloat(),
            metrics.thal.toFloat()
        )
    }

    private fun calculateRiskLevel(probability: Float, prediction: Prediction): RiskLevel {
        val prob = probability * 100
        
        return when {
            prediction == Prediction.NO_HEART_DISEASE -> RiskLevel.LOW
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
                recommendations.add("Seek immediate medical attention")
                recommendations.add("Consult with a cardiologist within 24 hours")
                recommendations.add("Consider emergency medical evaluation")
            }
            RiskLevel.HIGH -> {
                recommendations.add("Schedule appointment with healthcare provider")
                recommendations.add("Monitor blood pressure regularly")
                recommendations.add("Adopt heart-healthy diet")
            }
            RiskLevel.MEDIUM -> {
                recommendations.add("Maintain regular exercise routine")
                recommendations.add("Monitor cholesterol levels")
                recommendations.add("Reduce stress through relaxation techniques")
            }
            RiskLevel.LOW -> {
                recommendations.add("Continue healthy lifestyle habits")
                recommendations.add("Regular health check-ups")
                recommendations.add("Maintain balanced diet and exercise")
            }
        }

        // Add specific recommendations based on metrics
        if (metrics.cholesterol > 240) {
            recommendations.add("Work on reducing cholesterol levels")
        }
        
        if (metrics.restingBloodPressure > 140) {
            recommendations.add("Monitor and manage blood pressure")
        }
        
        if (metrics.age > 65) {
            recommendations.add("Regular senior health screenings")
        }

        return recommendations.take(5) // Limit to top 5 recommendations
    }

    private fun calculateFeatureImportance(metrics: HealthMetrics): Map<String, Double> {
        // Simplified feature importance calculation
        // In a real implementation, this would use SHAP or LIME explanations
        return mapOf(
            "age" to (metrics.age / 100.0),
            "cholesterol" to (metrics.cholesterol / 400.0),
            "blood_pressure" to (metrics.restingBloodPressure / 200.0),
            "max_heart_rate" to (metrics.maxHeartRate / 220.0),
            "chest_pain" to (metrics.chestPainType / 4.0)
        )
    }

    private fun createMockPrediction(healthMetrics: HealthMetrics): PredictionResponse {
        // Simple mock prediction based on health metrics
        val riskScore = calculateMockRiskScore(healthMetrics)
        val probability = riskScore / 100.0
        val prediction = if (probability > 0.5) Prediction.HEART_DISEASE else Prediction.NO_HEART_DISEASE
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
            modelVersion = "1.0.0-mock",
            processingTime = 50
        )
    }
    
    private fun calculateMockRiskScore(metrics: HealthMetrics): Double {
        var score = 0.0
        score += (metrics.age - 18) * 0.5 // Age factor
        score += metrics.cholesterol / 10.0 // Cholesterol factor
        score += metrics.restingBloodPressure / 5.0 // BP factor
        score += if (metrics.chestPainType > 1) 20.0 else 0.0 // Chest pain factor
        score += if (metrics.exerciseInducedAngina == 1) 15.0 else 0.0 // Exercise angina
        score += metrics.oldpeak * 10.0 // Oldpeak factor
        return score.coerceIn(0.0, 100.0)
    }

    fun close() {
        try {
            interpreter?.close()
            gpuDelegate?.close()
            Log.d(TAG, "Model resources released")
        } catch (e: Exception) {
            Log.e(TAG, "Error releasing model resources: ${e.message}")
        }
    }
}