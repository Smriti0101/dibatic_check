package com.worldheart.data.model

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize
import java.util.Date

@Parcelize
@Entity(tableName = "prediction_results")
data class PredictionResult(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    
    @SerializedName("userId")
    val userId: String,
    
    @SerializedName("healthDataId")
    val healthDataId: Long,
    
    @SerializedName("prediction")
    val prediction: Prediction,
    
    @SerializedName("probability")
    val probability: Double,
    
    @SerializedName("riskLevel")
    val riskLevel: RiskLevel,
    
    @SerializedName("confidence")
    val confidence: Double,
    
    @SerializedName("recommendations")
    val recommendations: List<String>,
    
    @SerializedName("featureImportance")
    val featureImportance: Map<String, Double>,
    
    @SerializedName("modelVersion")
    val modelVersion: String,
    
    @SerializedName("createdAt")
    val createdAt: Date = Date(),
    
    @SerializedName("synced")
    val synced: Boolean = false
) : Parcelable

enum class Prediction {
    @SerializedName("no_heart_disease")
    NO_HEART_DISEASE,
    
    @SerializedName("heart_disease")
    HEART_DISEASE
}

enum class RiskLevel {
    @SerializedName("low")
    LOW,
    
    @SerializedName("medium")
    MEDIUM,
    
    @SerializedName("high")
    HIGH,
    
    @SerializedName("critical")
    CRITICAL
}

@Parcelize
data class PredictionRequest(
    @SerializedName("healthMetrics")
    val healthMetrics: HealthMetrics,
    
    @SerializedName("userId")
    val userId: String
) : Parcelable

@Parcelize
data class PredictionResponse(
    @SerializedName("prediction")
    val prediction: Prediction,
    
    @SerializedName("probability")
    val probability: Double,
    
    @SerializedName("riskLevel")
    val riskLevel: RiskLevel,
    
    @SerializedName("confidence")
    val confidence: Double,
    
    @SerializedName("recommendations")
    val recommendations: List<String>,
    
    @SerializedName("featureImportance")
    val featureImportance: Map<String, Double>,
    
    @SerializedName("modelVersion")
    val modelVersion: String,
    
    @SerializedName("processingTime")
    val processingTime: Long
) : Parcelable