package com.worldheart.data.repository

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.worldheart.data.local.dao.HealthDataDao
import com.worldheart.data.model.Gender
import com.worldheart.data.model.HealthData
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.*
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.mockito.kotlin.*

class HealthRepositoryTest {
    
    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()
    
    private lateinit var healthDataDao: HealthDataDao
    private lateinit var repository: HealthRepository
    
    @Before
    fun setup() {
        healthDataDao = mock()
        repository = HealthRepository(healthDataDao)
    }
    
    @Test
    fun `saveHealthData should insert and return saved data`() = runTest {
        // Given
        val healthData = createTestHealthData()
        whenever(healthDataDao.insertHealthData(any())).thenReturn(1L)
        
        // When
        val result = repository.saveHealthData(healthData)
        
        // Then
        assertEquals(1L, result.id)
        verify(healthDataDao).insertHealthData(healthData)
    }
    
    @Test
    fun `getAllHealthData should return flow of health data`() = runTest {
        // Given
        val userId = "test_user"
        val healthDataList = listOf(createTestHealthData())
        whenever(healthDataDao.getAllHealthData(userId)).thenReturn(flowOf(healthDataList))
        
        // When
        val result = repository.getAllHealthData(userId).first()
        
        // Then
        assertEquals(healthDataList, result)
    }
    
    private fun createTestHealthData(): HealthData {
        return HealthData(
            id = 0,
            userId = "test_user",
            age = 45,
            gender = Gender.MALE,
            chestPainType = com.worldheart.data.model.ChestPainType.TYPICAL_ANGINA,
            restingBloodPressure = 120,
            cholesterol = 200,
            fastingBloodSugar = false,
            restingEcg = com.worldheart.data.model.RestingEcg.NORMAL,
            maxHeartRate = 150,
            exerciseInducedAngina = false,
            oldpeak = 1.5,
            slope = com.worldheart.data.model.Slope.FLAT,
            ca = 0,
            thal = com.worldheart.data.model.Thalassemia.NORMAL
        )
    }
}

