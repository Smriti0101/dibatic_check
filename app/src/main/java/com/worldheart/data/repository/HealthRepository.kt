package com.worldheart.data.repository

import com.worldheart.data.local.dao.HealthDataDao
import com.worldheart.data.model.HealthData
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HealthRepository @Inject constructor(
    private val healthDataDao: HealthDataDao
) {
    
    suspend fun saveHealthData(healthData: HealthData): HealthData {
        val id = healthDataDao.insertHealthData(healthData)
        return healthData.copy(id = id)
    }
    
    suspend fun getHealthDataById(id: Long): HealthData? {
        return healthDataDao.getHealthDataById(id)
    }
    
    fun getAllHealthData(userId: String): Flow<List<HealthData>> {
        return healthDataDao.getAllHealthData(userId)
    }
    
    suspend fun getRecentHealthData(userId: String, limit: Int = 10): List<HealthData> {
        return healthDataDao.getRecentHealthData(userId, limit)
    }
    
    suspend fun getUnsyncedHealthData(userId: String): List<HealthData> {
        return healthDataDao.getUnsyncedHealthData(userId)
    }
    
    suspend fun deleteHealthData(id: Long) {
        healthDataDao.deleteHealthDataById(id)
    }
    
    suspend fun markAsSynced(id: Long) {
        healthDataDao.markAsSynced(id)
    }
    
    suspend fun getHealthDataCount(userId: String): Int {
        return healthDataDao.getHealthDataCount(userId)
    }
    
    suspend fun getHealthDataByDateRange(userId: String, startDate: java.util.Date, endDate: java.util.Date): List<HealthData> {
        return healthDataDao.getHealthDataByDateRange(userId, startDate, endDate)
    }
}

