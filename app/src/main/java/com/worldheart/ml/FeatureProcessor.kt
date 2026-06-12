package com.worldheart.ml

import com.worldheart.data.model.HealthData
import com.worldheart.data.model.HealthMetrics
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class FeatureProcessor @Inject constructor() {

    fun processHealthData(healthData: HealthData): HealthMetrics {
        return HealthMetrics(
            pregnancies = healthData.pregnancies,
            glucose = healthData.glucose,
            bloodPressure = healthData.bloodPressure,
            skinThickness = healthData.skinThickness,
            insulin = healthData.insulin,
            bmi = healthData.bmi,
            diabetesPedigreeFunction = healthData.diabetesPedigreeFunction,
            age = healthData.age
        )
    }

    fun validateInputs(healthData: HealthData): ValidationResult {
        val errors = mutableListOf<String>()

        if (healthData.age < 18 || healthData.age > 120) {
            errors.add("Age must be between 18 and 120")
        }

        if (healthData.pregnancies < 0 || healthData.pregnancies > 20) {
            errors.add("Pregnancies must be between 0 and 20")
        }

        if (healthData.glucose < 0 || healthData.glucose > 250) {
            errors.add("Glucose must be between 0 and 250 mg/dL")
        }

        if (healthData.bloodPressure < 0 || healthData.bloodPressure > 200) {
            errors.add("Blood pressure must be between 0 and 200 mm Hg")
        }

        if (healthData.skinThickness < 0 || healthData.skinThickness > 120) {
            errors.add("Skin thickness must be between 0 and 120 mm")
        }

        if (healthData.insulin < 0 || healthData.insulin > 900) {
            errors.add("Insulin must be between 0 and 900 μU/mL")
        }

        if (healthData.bmi < 10.0 || healthData.bmi > 70.0) {
            errors.add("BMI must be between 10.0 and 70.0")
        }

        if (healthData.diabetesPedigreeFunction < 0.0 || healthData.diabetesPedigreeFunction > 3.0) {
            errors.add("Diabetes pedigree function must be between 0.0 and 3.0")
        }

        return ValidationResult(
            isValid = errors.isEmpty(),
            errors = errors
        )
    }

    fun normalizeFeatures(metrics: HealthMetrics): FloatArray {
        return floatArrayOf(
            metrics.pregnancies / 20.0f,
            metrics.glucose / 250.0f,
            metrics.bloodPressure / 200.0f,
            metrics.skinThickness / 120.0f,
            metrics.insulin / 900.0f,
            metrics.bmi.toFloat() / 70.0f,
            metrics.diabetesPedigreeFunction.toFloat() / 3.0f,
            metrics.age / 120.0f
        )
    }

    fun getFeatureDescriptions(): Map<String, String> {
        return mapOf(
            "pregnancies" to "Number of pregnancies",
            "glucose" to "Plasma glucose concentration (mg/dL)",
            "bloodPressure" to "Blood pressure (mm Hg)",
            "skinThickness" to "Triceps skin fold thickness (mm)",
            "insulin" to "2-Hour serum insulin (μU/mL)",
            "bmi" to "Body mass index",
            "diabetesPedigreeFunction" to "Diabetes pedigree function",
            "age" to "Age in years"
        )
    }
}

data class ValidationResult(
    val isValid: Boolean,
    val errors: List<String>
)
