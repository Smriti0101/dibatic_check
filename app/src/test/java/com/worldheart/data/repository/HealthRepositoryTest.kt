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
        val healthData = createTestHealthData()
        whenever(healthDataDao.insertHealthData(any())).thenReturn(1L)

        val result = repository.saveHealthData(healthData)

        assertEquals(1L, result.id)
        verify(healthDataDao).insertHealthData(healthData)
    }

    @Test
    fun `getAllHealthData should return flow of health data`() = runTest {
        val userId = "test_user"
        val healthDataList = listOf(createTestHealthData())
        whenever(healthDataDao.getAllHealthData(userId)).thenReturn(flowOf(healthDataList))

        val result = repository.getAllHealthData(userId).first()

        assertEquals(healthDataList, result)
    }

    private fun createTestHealthData(): HealthData {
        return HealthData(
            id = 0,
            userId = "test_user",
            age = 45,
            gender = Gender.MALE,
            pregnancies = 0,
            glucose = 120,
            bloodPressure = 72,
            skinThickness = 20,
            insulin = 80,
            bmi = 28.5,
            diabetesPedigreeFunction = 0.45
        )
    }
}
