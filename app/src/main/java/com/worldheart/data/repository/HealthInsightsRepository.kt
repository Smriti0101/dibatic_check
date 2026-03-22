package com.worldheart.data.repository

import com.worldheart.data.local.dao.HealthDataDao
import com.worldheart.data.local.dao.PredictionResultDao
import com.worldheart.data.model.HealthData
import com.worldheart.data.model.PredictionResult
import com.worldheart.data.model.RiskLevel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.combine
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HealthInsightsRepository @Inject constructor(
    private val healthDataDao: HealthDataDao,
    private val predictionResultDao: PredictionResultDao
) {
    
    suspend fun getHealthTrends(userId: String, days: Int = 30): HealthTrends {
        val endDate = java.util.Date()
        val startDate = java.util.Date(endDate.time - (days * 24 * 60 * 60 * 1000L))
        
        val predictions = predictionResultDao.getPredictionResultsByDateRange(userId, startDate, endDate)
        val healthData = healthDataDao.getHealthDataByDateRange(userId, startDate, endDate)
        
        return HealthTrends(
            totalPredictions = predictions.size,
            averageRisk = predictions.map { it.probability }.average(),
            riskDistribution = predictions.groupBy { it.riskLevel }.mapValues { it.value.size },
            trendDirection = calculateTrendDirection(predictions),
            criticalAlerts = predictions.count { it.riskLevel == RiskLevel.CRITICAL },
            healthMetrics = healthData.map { 
                HealthMetricTrend(
                    date = it.createdAt,
                    bloodPressure = it.restingBloodPressure,
                    cholesterol = it.cholesterol,
                    heartRate = it.maxHeartRate
                )
            }
        )
    }
    
    suspend fun getRiskStatistics(userId: String): RiskStatistics {
        val allPredictions = predictionResultDao.getAllPredictionResults(userId)
        
        return kotlinx.coroutines.runBlocking {
            val predictions = allPredictions.first()
            
            RiskStatistics(
                totalPredictions = predictions.size,
                lowRiskCount = predictions.count { it.riskLevel == RiskLevel.LOW },
                mediumRiskCount = predictions.count { it.riskLevel == RiskLevel.MEDIUM },
                highRiskCount = predictions.count { it.riskLevel == RiskLevel.HIGH },
                criticalRiskCount = predictions.count { it.riskLevel == RiskLevel.CRITICAL },
                averageProbability = predictions.map { it.probability }.average(),
                highestRisk = predictionResultDao.getHighestRiskPrediction(userId)
            )
        }
    }
    
    private fun calculateTrendDirection(predictions: List<PredictionResult>): TrendDirection {
        if (predictions.size < 2) return TrendDirection.STABLE
        
        val recent = predictions.takeLast(5).map { it.probability }.average()
        val older = predictions.take(5).map { it.probability }.average()
        
        return when {
            recent > older + 0.1 -> TrendDirection.INCREASING
            recent < older - 0.1 -> TrendDirection.DECREASING
            else -> TrendDirection.STABLE
        }
    }
}

data class HealthTrends(
    val totalPredictions: Int,
    val averageRisk: Double,
    val riskDistribution: Map<RiskLevel, Int>,
    val trendDirection: TrendDirection,
    val criticalAlerts: Int,
    val healthMetrics: List<HealthMetricTrend>
)

data class HealthMetricTrend(
    val date: java.util.Date,
    val bloodPressure: Int,
    val cholesterol: Int,
    val heartRate: Int
)

data class RiskStatistics(
    val totalPredictions: Int,
    val lowRiskCount: Int,
    val mediumRiskCount: Int,
    val highRiskCount: Int,
    val criticalRiskCount: Int,
    val averageProbability: Double,
    val highestRisk: PredictionResult?
)

enum class TrendDirection {
    INCREASING, DECREASING, STABLE
}

