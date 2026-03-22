package com.worldheart.ui.history

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.worldheart.data.model.PredictionResult
import com.worldheart.data.repository.HealthInsightsRepository
import com.worldheart.data.repository.HealthTrends
import com.worldheart.data.repository.PredictionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HealthHistoryViewModel @Inject constructor(
    private val predictionRepository: PredictionRepository,
    private val healthInsightsRepository: HealthInsightsRepository
) : ViewModel() {
    
    private val _predictionResults = MutableLiveData<List<PredictionResult>>()
    val predictionResults: LiveData<List<PredictionResult>> = _predictionResults
    
    private val _healthTrends = MutableLiveData<HealthTrends>()
    val healthTrends: LiveData<HealthTrends> = _healthTrends
    
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    
    fun loadHistory(userId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val results = predictionRepository.getAllPredictionResults(userId).first()
                _predictionResults.value = results
            } catch (e: Exception) {
                // Handle error
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun loadTrends(userId: String) {
        viewModelScope.launch {
            try {
                val trends = healthInsightsRepository.getHealthTrends(userId)
                _healthTrends.value = trends
            } catch (e: Exception) {
                // Handle error
            }
        }
    }
}

