package com.worldheart.ui.prediction

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.worldheart.data.model.HealthData
import com.worldheart.data.model.PredictionResponse
import com.worldheart.data.repository.HealthRepository
import com.worldheart.data.repository.PredictionRepository
import com.worldheart.ml.DiabetesPredictor
import com.worldheart.ml.FeatureProcessor
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class PredictionViewModel @Inject constructor(
    private val diabetesPredictor: DiabetesPredictor,
    private val featureProcessor: FeatureProcessor,
    private val healthRepository: HealthRepository,
    private val predictionRepository: PredictionRepository
) : ViewModel() {

    private val _predictionState = MutableLiveData<PredictionState>()
    val predictionState: LiveData<PredictionState> = _predictionState

    private val _voiceAnnouncementEnabled = MutableLiveData<Boolean>(false)
    val voiceAnnouncementEnabled: LiveData<Boolean> = _voiceAnnouncementEnabled

    private var currentPrediction: PredictionResponse? = null

    sealed class PredictionState {
        object Idle : PredictionState()
        object Loading : PredictionState()
        data class Success(val response: PredictionResponse) : PredictionState()
        data class Error(val message: String) : PredictionState()
    }

    init {
        _predictionState.value = PredictionState.Idle
    }

    fun predictDiabetes(healthData: HealthData) {
        viewModelScope.launch {
            try {
                _predictionState.value = PredictionState.Loading

                if (!validateHealthData(healthData)) {
                    _predictionState.value = PredictionState.Error("Invalid health data")
                    return@launch
                }

                val healthMetrics = featureProcessor.processHealthData(healthData)
                val predictionResponse = diabetesPredictor.predict(healthMetrics)

                val savedHealthData = healthRepository.saveHealthData(healthData)
                predictionRepository.savePredictionResult(
                    predictionResponse,
                    savedHealthData.id
                )

                currentPrediction = predictionResponse
                _predictionState.value = PredictionState.Success(predictionResponse)

                Timber.d("Prediction completed successfully: ${predictionResponse.prediction}")
            } catch (e: Exception) {
                _predictionState.value = PredictionState.Error("Prediction failed: ${e.message}")
                Timber.e(e, "Prediction error")
            }
        }
    }

    fun toggleVoiceAnnouncement() {
        val currentState = _voiceAnnouncementEnabled.value ?: false
        _voiceAnnouncementEnabled.value = !currentState
    }

    fun isVoiceAnnouncementEnabled(): Boolean {
        return _voiceAnnouncementEnabled.value ?: false
    }

    fun savePredictionResult() {
        currentPrediction?.let { prediction ->
            viewModelScope.launch {
                try {
                    predictionRepository.syncPredictionResult(prediction)
                    Timber.d("Prediction result synced successfully")
                } catch (e: Exception) {
                    Timber.e(e, "Failed to sync prediction result")
                }
            }
        }
    }

    private fun validateHealthData(healthData: HealthData): Boolean {
        return try {
            val validationResult = featureProcessor.validateInputs(healthData)
            if (!validationResult.isValid) {
                Timber.e("Health data validation failed: ${validationResult.errors}")
                return false
            }
            true
        } catch (e: Exception) {
            Timber.e(e, "Health data validation error")
            false
        }
    }

    fun updateGender(gender: String) {
        Timber.d("Gender updated: $gender")
    }

    fun resetPredictionState() {
        _predictionState.value = PredictionState.Idle
        currentPrediction = null
    }

    override fun onCleared() {
        super.onCleared()
        try {
            diabetesPredictor.close()
        } catch (e: Exception) {
            Timber.e(e, "Error closing predictor")
        }
    }
}
