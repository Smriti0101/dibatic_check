package com.worldheart.data.local.dao

import androidx.room.*
import com.worldheart.data.model.PredictionResult
import com.worldheart.data.model.RiskLevel
import kotlinx.coroutines.flow.Flow

@Dao
interface PredictionResultDao {
    
    @Query("SELECT * FROM prediction_results WHERE userId = :userId ORDER BY createdAt DESC")
    fun getAllPredictionResults(userId: String): Flow<List<PredictionResult>>
    
    @Query("SELECT * FROM prediction_results WHERE id = :id")
    suspend fun getPredictionResultById(id: Long): PredictionResult?
    
    @Query("SELECT * FROM prediction_results WHERE userId = :userId AND synced = 0")
    suspend fun getUnsyncedPredictionResults(userId: String): List<PredictionResult>
    
    @Query("SELECT * FROM prediction_results WHERE userId = :userId ORDER BY createdAt DESC LIMIT :limit")
    suspend fun getRecentPredictionResults(userId: String, limit: Int = 10): List<PredictionResult>
    
    @Query("SELECT * FROM prediction_results WHERE userId = :userId AND riskLevel = :riskLevel ORDER BY createdAt DESC")
    suspend fun getPredictionResultsByRiskLevel(userId: String, riskLevel: RiskLevel): List<PredictionResult>
    
    @Query("SELECT COUNT(*) FROM prediction_results WHERE userId = :userId")
    suspend fun getPredictionResultCount(userId: String): Int
    
    @Query("SELECT COUNT(*) FROM prediction_results WHERE userId = :userId AND riskLevel = :riskLevel")
    suspend fun getPredictionResultCountByRiskLevel(userId: String, riskLevel: RiskLevel): Int
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPredictionResult(predictionResult: PredictionResult): Long
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllPredictionResults(predictionResults: List<PredictionResult>)
    
    @Update
    suspend fun updatePredictionResult(predictionResult: PredictionResult)
    
    @Delete
    suspend fun deletePredictionResult(predictionResult: PredictionResult)
    
    @Query("DELETE FROM prediction_results WHERE id = :id")
    suspend fun deletePredictionResultById(id: Long)
    
    @Query("UPDATE prediction_results SET synced = 1 WHERE id = :id")
    suspend fun markAsSynced(id: Long)
    
    @Query("SELECT * FROM prediction_results WHERE userId = :userId AND createdAt BETWEEN :startDate AND :endDate ORDER BY createdAt DESC")
    suspend fun getPredictionResultsByDateRange(userId: String, startDate: java.util.Date, endDate: java.util.Date): List<PredictionResult>
    
    @Query("SELECT AVG(probability) FROM prediction_results WHERE userId = :userId")
    suspend fun getAverageProbability(userId: String): Double?
    
    @Query("SELECT * FROM prediction_results WHERE userId = :userId ORDER BY probability DESC LIMIT 1")
    suspend fun getHighestRiskPrediction(userId: String): PredictionResult?
}

