package com.worldheart.data.repository

import com.worldheart.data.local.dao.PredictionResultDao
import com.worldheart.data.model.PredictionResponse
import com.worldheart.data.model.PredictionResult
import com.worldheart.data.model.RiskLevel
import com.worldheart.utils.PreferenceManager
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PredictionRepository @Inject constructor(
    private val predictionResultDao: PredictionResultDao
) {
    
    suspend fun savePredictionResult(
        predictionResponse: PredictionResponse,
        healthDataId: Long
    ): PredictionResult {
        val user = PreferenceManager.getUser()
        val userId = user?.id ?: "unknown"
        
        val predictionResult = PredictionResult(
            id = 0,
            userId = userId,
            healthDataId = healthDataId,
            prediction = predictionResponse.prediction,
            probability = predictionResponse.probability,
            riskLevel = predictionResponse.riskLevel,
            confidence = predictionResponse.confidence,
            recommendations = predictionResponse.recommendations,
            featureImportance = predictionResponse.featureImportance,
            modelVersion = predictionResponse.modelVersion,
            synced = false
        )
        
        val id = predictionResultDao.insertPredictionResult(predictionResult)
        return predictionResult.copy(id = id)
    }
    
    suspend fun syncPredictionResult(predictionResponse: PredictionResponse) {
        // In production, this would sync with the backend API
        // For now, we mark local results as synced
    }
    
    suspend fun getPredictionResultById(id: Long): PredictionResult? {
        return predictionResultDao.getPredictionResultById(id)
    }
    
    fun getAllPredictionResults(userId: String): Flow<List<PredictionResult>> {
        return predictionResultDao.getAllPredictionResults(userId)
    }
    
    suspend fun getRecentPredictionResults(userId: String, limit: Int = 10): List<PredictionResult> {
        return predictionResultDao.getRecentPredictionResults(userId, limit)
    }
    
    suspend fun getUnsyncedPredictionResults(userId: String): List<PredictionResult> {
        return predictionResultDao.getUnsyncedPredictionResults(userId)
    }
    
    suspend fun markAsSynced(id: Long) {
        predictionResultDao.markAsSynced(id)
    }
    
    suspend fun getPredictionResultsByRiskLevel(userId: String, riskLevel: RiskLevel): List<PredictionResult> {
        return predictionResultDao.getPredictionResultsByRiskLevel(userId, riskLevel)
    }
    
    suspend fun getPredictionResultCount(userId: String): Int {
        return predictionResultDao.getPredictionResultCount(userId)
    }
    
    suspend fun getAverageProbability(userId: String): Double? {
        return predictionResultDao.getAverageProbability(userId)
    }
    
    suspend fun getHighestRiskPrediction(userId: String): PredictionResult? {
        return predictionResultDao.getHighestRiskPrediction(userId)
    }
    
    suspend fun getPredictionResultsByDateRange(userId: String, startDate: java.util.Date, endDate: java.util.Date): List<PredictionResult> {
        return predictionResultDao.getPredictionResultsByDateRange(userId, startDate, endDate)
    }
}

