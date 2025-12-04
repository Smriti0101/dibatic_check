package com.worldheart.data.repository

import com.worldheart.data.model.HealthData
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HealthRepository @Inject constructor() {
    
    private val healthDataList = mutableListOf<HealthData>()
    private var nextId = 1L
    
    // Mock implementation - replace with actual database operations
    suspend fun saveHealthData(healthData: HealthData): HealthData {
        // Simulate database delay
        kotlinx.coroutines.delay(100)
        
        val savedData = healthData.copy(id = nextId++)
        healthDataList.add(savedData)
        return savedData
    }
    
    suspend fun getHealthDataById(id: Long): HealthData? {
        kotlinx.coroutines.delay(50)
        return healthDataList.find { it.id == id }
    }
    
    suspend fun getAllHealthData(userId: String): List<HealthData> {
        kotlinx.coroutines.delay(50)
        return healthDataList.filter { it.userId == userId }
    }
    
    suspend fun deleteHealthData(id: Long) {
        kotlinx.coroutines.delay(50)
        healthDataList.removeAll { it.id == id }
    }
}

