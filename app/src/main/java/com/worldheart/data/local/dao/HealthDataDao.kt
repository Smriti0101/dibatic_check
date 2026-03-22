package com.worldheart.data.local.dao

import androidx.room.*
import com.worldheart.data.model.HealthData
import kotlinx.coroutines.flow.Flow

@Dao
interface HealthDataDao {
    
    @Query("SELECT * FROM health_data WHERE userId = :userId ORDER BY createdAt DESC")
    fun getAllHealthData(userId: String): Flow<List<HealthData>>
    
    @Query("SELECT * FROM health_data WHERE id = :id")
    suspend fun getHealthDataById(id: Long): HealthData?
    
    @Query("SELECT * FROM health_data WHERE userId = :userId AND synced = 0")
    suspend fun getUnsyncedHealthData(userId: String): List<HealthData>
    
    @Query("SELECT * FROM health_data WHERE userId = :userId ORDER BY createdAt DESC LIMIT :limit")
    suspend fun getRecentHealthData(userId: String, limit: Int = 10): List<HealthData>
    
    @Query("SELECT COUNT(*) FROM health_data WHERE userId = :userId")
    suspend fun getHealthDataCount(userId: String): Int
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHealthData(healthData: HealthData): Long
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAllHealthData(healthDataList: List<HealthData>)
    
    @Update
    suspend fun updateHealthData(healthData: HealthData)
    
    @Delete
    suspend fun deleteHealthData(healthData: HealthData)
    
    @Query("DELETE FROM health_data WHERE id = :id")
    suspend fun deleteHealthDataById(id: Long)
    
    @Query("UPDATE health_data SET synced = 1 WHERE id = :id")
    suspend fun markAsSynced(id: Long)
    
    @Query("SELECT * FROM health_data WHERE userId = :userId AND createdAt BETWEEN :startDate AND :endDate ORDER BY createdAt DESC")
    suspend fun getHealthDataByDateRange(userId: String, startDate: java.util.Date, endDate: java.util.Date): List<HealthData>
}

