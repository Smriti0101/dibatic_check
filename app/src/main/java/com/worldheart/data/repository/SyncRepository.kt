package com.worldheart.data.repository

import com.worldheart.data.local.dao.HealthDataDao
import com.worldheart.data.local.dao.PredictionResultDao
import com.worldheart.data.network.ApiService
import com.worldheart.utils.PreferenceManager
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SyncRepository @Inject constructor(
    private val healthDataDao: HealthDataDao,
    private val predictionResultDao: PredictionResultDao,
    private val apiService: ApiService
) {
    
    suspend fun syncAllData(userId: String): Flow<SyncResult> = flow {
        try {
            emit(SyncResult.Syncing)
            
            // Sync health data
            val unsyncedHealthData = healthDataDao.getUnsyncedHealthData(userId)
            unsyncedHealthData.forEach { healthData ->
                try {
                    // In production, call API to sync
                    // apiService.syncHealthData(healthData)
                    healthDataDao.markAsSynced(healthData.id)
                } catch (e: Exception) {
                    // Handle sync error
                }
            }
            
            // Sync prediction results
            val unsyncedPredictions = predictionResultDao.getUnsyncedPredictionResults(userId)
            unsyncedPredictions.forEach { prediction ->
                try {
                    // In production, call API to sync
                    // apiService.syncPredictionResult(prediction)
                    predictionResultDao.markAsSynced(prediction.id)
                } catch (e: Exception) {
                    // Handle sync error
                }
            }
            
            emit(SyncResult.Success)
        } catch (e: Exception) {
            emit(SyncResult.Error(e.message ?: "Unknown error"))
        }
    }
    
    suspend fun isSyncNeeded(userId: String): Boolean {
        val unsyncedHealthData = healthDataDao.getUnsyncedHealthData(userId)
        val unsyncedPredictions = predictionResultDao.getUnsyncedPredictionResults(userId)
        return unsyncedHealthData.isNotEmpty() || unsyncedPredictions.isNotEmpty()
    }
}

sealed class SyncResult {
    object Syncing : SyncResult()
    object Success : SyncResult()
    data class Error(val message: String) : SyncResult()
}

