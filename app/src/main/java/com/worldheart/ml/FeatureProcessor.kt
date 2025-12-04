package com.worldheart.ml

import com.worldheart.data.model.HealthData
import com.worldheart.data.model.HealthMetrics
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FeatureProcessor @Inject constructor() {

    fun processHealthData(healthData: HealthData): HealthMetrics {
        return HealthMetrics(
            age = healthData.age,
            gender = when (healthData.gender) {
                com.worldheart.data.model.Gender.MALE -> 1
                com.worldheart.data.model.Gender.FEMALE -> 0
                else -> 0
            },
            chestPainType = when (healthData.chestPainType) {
                com.worldheart.data.model.ChestPainType.TYPICAL_ANGINA -> 0
                com.worldheart.data.model.ChestPainType.ATYPICAL_ANGINA -> 1
                com.worldheart.data.model.ChestPainType.NON_ANGINAL_PAIN -> 2
                com.worldheart.data.model.ChestPainType.ASYMPTOMATIC -> 3
            },
            restingBloodPressure = healthData.restingBloodPressure,
            cholesterol = healthData.cholesterol,
            fastingBloodSugar = if (healthData.fastingBloodSugar) 1 else 0,
            restingEcg = when (healthData.restingEcg) {
                com.worldheart.data.model.RestingEcg.NORMAL -> 0
                com.worldheart.data.model.RestingEcg.ST_T_ABNORMALITY -> 1
                com.worldheart.data.model.RestingEcg.LEFT_VENTRICULAR_HYPERTROPHY -> 2
            },
            maxHeartRate = healthData.maxHeartRate,
            exerciseInducedAngina = if (healthData.exerciseInducedAngina) 1 else 0,
            oldpeak = healthData.oldpeak,
            slope = when (healthData.slope) {
                com.worldheart.data.model.Slope.UPSLOPING -> 0
                com.worldheart.data.model.Slope.FLAT -> 1
                com.worldheart.data.model.Slope.DOWNSLOPING -> 2
            },
            ca = healthData.ca,
            thal = when (healthData.thal) {
                com.worldheart.data.model.Thalassemia.NORMAL -> 0
                com.worldheart.data.model.Thalassemia.FIXED_DEFECT -> 1
                com.worldheart.data.model.Thalassemia.REVERSABLE_DEFECT -> 2
            }
        )
    }

    fun validateInputs(healthData: HealthData): ValidationResult {
        val errors = mutableListOf<String>()

        // Age validation
        if (healthData.age < 18 || healthData.age > 120) {
            errors.add("Age must be between 18 and 120")
        }

        // Blood pressure validation
        if (healthData.restingBloodPressure < 70 || healthData.restingBloodPressure > 250) {
            errors.add("Resting blood pressure must be between 70 and 250")
        }

        // Cholesterol validation
        if (healthData.cholesterol < 100 || healthData.cholesterol > 600) {
            errors.add("Cholesterol must be between 100 and 600")
        }

        // Max heart rate validation
        val maxExpectedHeartRate = 220 - healthData.age
        if (healthData.maxHeartRate < 60 || healthData.maxHeartRate > maxExpectedHeartRate) {
            errors.add("Maximum heart rate must be between 60 and ${maxExpectedHeartRate}")
        }

        // Oldpeak validation
        if (healthData.oldpeak < 0.0 || healthData.oldpeak > 10.0) {
            errors.add("Oldpeak must be between 0.0 and 10.0")
        }

        // CA validation
        if (healthData.ca < 0 || healthData.ca > 4) {
            errors.add("Number of major vessels (CA) must be between 0 and 4")
        }

        return ValidationResult(
            isValid = errors.isEmpty(),
            errors = errors
        )
    }

    fun normalizeFeatures(metrics: HealthMetrics): FloatArray {
        // Normalize features to the ranges expected by the ML model
        return floatArrayOf(
            metrics.age / 120.0f, // Normalize age (0-1)
            metrics.gender.toFloat(), // Binary (0 or 1)
            metrics.chestPainType / 4.0f, // Normalize chest pain type (0-1)
            metrics.restingBloodPressure / 250.0f, // Normalize blood pressure (0-1)
            metrics.cholesterol / 600.0f, // Normalize cholesterol (0-1)
            metrics.fastingBloodSugar.toFloat(), // Binary (0 or 1)
            metrics.restingEcg / 3.0f, // Normalize ECG (0-1)
            metrics.maxHeartRate / 220.0f, // Normalize max heart rate (0-1)
            metrics.exerciseInducedAngina.toFloat(), // Binary (0 or 1)
            metrics.oldpeak.toFloat() / 10.0f, // Normalize oldpeak (0-1)
            metrics.slope / 3.0f, // Normalize slope (0-1)
            metrics.ca / 4.0f, // Normalize CA (0-1)
            metrics.thal / 3.0f // Normalize thal (0-1)
        )
    }

    fun getFeatureDescriptions(): Map<String, String> {
        return mapOf(
            "age" to "Age in years",
            "gender" to "Gender (0 = Female, 1 = Male)",
            "chestPainType" to "Chest pain type (0-3)",
            "restingBloodPressure" to "Resting blood pressure (mm Hg)",
            "cholesterol" to "Serum cholesterol (mg/dl)",
            "fastingBloodSugar" to "Fasting blood sugar > 120 mg/dl",
            "restingEcg" to "Resting ECG results (0-2)",
            "maxHeartRate" to "Maximum heart rate achieved",
            "exerciseInducedAngina" to "Exercise induced angina",
            "oldpeak" to "ST depression induced by exercise",
            "slope" to "Slope of peak exercise ST segment",
            "ca" to "Number of major vessels (0-4)",
            "thal" to "Thalassemia (0-2)"
        )
    }
}

data class ValidationResult(
    val isValid: Boolean,
    val errors: List<String>
)