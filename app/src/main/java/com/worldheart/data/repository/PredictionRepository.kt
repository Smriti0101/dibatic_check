package com.worldheart.data.repository

import com.worldheart.data.model.PredictionResponse
import com.worldheart.data.model.PredictionResult
import com.worldheart.data.model.User
import com.worldheart.utils.PreferenceManager
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PredictionRepository @Inject constructor() {
    
    private val predictionResults = mutableListOf<PredictionResult>()
    private var nextId = 1L
    
    // Mock implementation - replace with actual database operations
    suspend fun savePredictionResult(
        predictionResponse: PredictionResponse,
        healthDataId: Long
    ): PredictionResult {
        // Simulate database delay
        kotlinx.coroutines.delay(100)
        
        val user = PreferenceManager.getUser()
        val userId = user?.id ?: "unknown"
        
        val predictionResult = PredictionResult(
            id = nextId++,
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
        
        predictionResults.add(predictionResult)
        return predictionResult
    }
    
    suspend fun syncPredictionResult(predictionResponse: PredictionResponse) {
        // Simulate network sync delay
        kotlinx.coroutines.delay(500)
        // In production, this would sync with the backend API
    }
    
    suspend fun getPredictionResultById(id: Long): PredictionResult? {
        kotlinx.coroutines.delay(50)
        return predictionResults.find { it.id == id }
    }
    
    suspend fun getAllPredictionResults(userId: String): List<PredictionResult> {
        kotlinx.coroutines.delay(50)
        return predictionResults.filter { it.userId == userId }
    }
}

