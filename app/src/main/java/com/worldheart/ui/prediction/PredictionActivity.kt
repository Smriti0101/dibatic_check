package com.worldheart.ui.prediction

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.worldheart.R
import com.worldheart.data.model.HealthData
import com.worldheart.data.model.PredictionResponse
import com.worldheart.databinding.ActivityPredictionBinding
import com.worldheart.utils.PreferenceManager
import com.worldheart.utils.showToast
import com.worldheart.utils.AnalyticsHelper
import com.worldheart.utils.NotificationHelper
import com.worldheart.utils.PDFReportGenerator
import dagger.hilt.android.AndroidEntryPoint
import timber.log.Timber
import java.util.Locale

@AndroidEntryPoint
class PredictionActivity : AppCompatActivity(), TextToSpeech.OnInitListener {

    private lateinit var binding: ActivityPredictionBinding
    private val viewModel: PredictionViewModel by viewModels()
    private var textToSpeech: TextToSpeech? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPredictionBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
        setupViewModel()
        initializeTextToSpeech()
    }

    private fun setupUI() {
        // Set up toolbar
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.heart_disease_prediction)

        // Set up input form
        setupInputForm()

        // Set up buttons
        binding.btnPredict.setOnClickListener {
            performPrediction()
        }
    }

    private fun setupInputForm() {
        // Set up gender radio buttons
        binding.rgGender.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId) {
                R.id.rbMale -> viewModel.updateGender("male")
                R.id.rbFemale -> viewModel.updateGender("female")
                R.id.rbOther -> viewModel.updateGender("other")
            }
        }

        // Set up chest pain type spinner
        val chestPainTypes = arrayOf(
            getString(R.string.typical_angina),
            getString(R.string.atypical_angina),
            getString(R.string.non_anginal_pain),
            getString(R.string.asymptomatic)
        )
        binding.spinnerChestPainType.adapter = android.widget.ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            chestPainTypes
        )

        // Set up resting ECG spinner
        val restingEcgs = arrayOf(
            getString(R.string.normal),
            getString(R.string.st_t_abnormality),
            getString(R.string.left_ventricular_hypertrophy)
        )
        binding.spinnerRestingEcg.adapter = android.widget.ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            restingEcgs
        )

        // Set up slope spinner
        val slopes = arrayOf(
            getString(R.string.upsloping),
            getString(R.string.flat),
            getString(R.string.downsloping)
        )
        binding.spinnerSlope.adapter = android.widget.ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            slopes
        )

        // Set up thalassemia spinner
        val thalassemias = arrayOf(
            getString(R.string.thal_normal),
            getString(R.string.thal_fixed_defect),
            getString(R.string.thal_reversable_defect)
        )
        binding.spinnerThal.adapter = android.widget.ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            thalassemias
        )
    }

    private fun setupViewModel() {
        viewModel.predictionState.observe(this) { state ->
            when (state) {
                is PredictionViewModel.PredictionState.Loading -> {
                    showLoading(true)
                }
                is PredictionViewModel.PredictionState.Success -> {
                    showLoading(false)
                    displayPredictionResult(state.response)
                    AnalyticsHelper.logPrediction(
                        state.response.prediction.name,
                        state.response.riskLevel.name,
                        state.response.probability
                    )
                    
                    // Show notification for high risk
                    if (state.response.riskLevel == com.worldheart.data.model.RiskLevel.HIGH ||
                        state.response.riskLevel == com.worldheart.data.model.RiskLevel.CRITICAL) {
                        NotificationHelper.showHighRiskAlert(
                            this,
                            state.response.riskLevel.name
                        )
                    }
                }
                is PredictionViewModel.PredictionState.Error -> {
                    showLoading(false)
                    showError(state.message)
                }
                else -> {
                    // Handle other states
                }
            }
        }
    }

    private fun performPrediction() {
        if (!validateInputs()) {
            showError("Please fill in all required fields correctly")
            return
        }

        try {
            val healthData = collectHealthData()
            viewModel.predictHeartDisease(healthData)
        } catch (e: Exception) {
            showError("Invalid input: ${e.message}")
            Timber.e(e, "Error collecting health data")
        }
    }

    private fun validateInputs(): Boolean {
        var isValid = true

        // Validate age
        val ageText = binding.etAge.text.toString()
        if (ageText.isEmpty()) {
            binding.tilAge.error = getString(R.string.error_empty_field)
            isValid = false
        } else {
            val age = ageText.toIntOrNull()
            if (age == null || age < 18 || age > 120) {
                binding.tilAge.error = getString(R.string.error_invalid_age)
                isValid = false
            } else {
                binding.tilAge.error = null
            }
        }

        // Validate blood pressure
        val bpText = binding.etRestingBp.text.toString()
        if (bpText.isEmpty()) {
            binding.tilRestingBp.error = getString(R.string.error_empty_field)
            isValid = false
        } else {
            val bp = bpText.toIntOrNull()
            if (bp == null || bp < 70 || bp > 250) {
                binding.tilRestingBp.error = getString(R.string.error_invalid_blood_pressure)
                isValid = false
            } else {
                binding.tilRestingBp.error = null
            }
        }

        // Validate cholesterol
        val cholText = binding.etCholesterol.text.toString()
        if (cholText.isEmpty()) {
            binding.tilCholesterol.error = getString(R.string.error_empty_field)
            isValid = false
        } else {
            val chol = cholText.toIntOrNull()
            if (chol == null || chol < 100 || chol > 600) {
                binding.tilCholesterol.error = getString(R.string.error_invalid_cholesterol)
                isValid = false
            } else {
                binding.tilCholesterol.error = null
            }
        }

        // Validate heart rate
        val hrText = binding.etMaxHeartRate.text.toString()
        if (hrText.isEmpty()) {
            binding.tilMaxHeartRate.error = getString(R.string.error_empty_field)
            isValid = false
        } else {
            val hr = hrText.toIntOrNull()
            val age = binding.etAge.text.toString().toIntOrNull() ?: 50
            val maxExpected = 220 - age
            if (hr == null || hr < 60 || hr > maxExpected) {
                binding.tilMaxHeartRate.error = getString(R.string.error_invalid_heart_rate, maxExpected)
                isValid = false
            } else {
                binding.tilMaxHeartRate.error = null
            }
        }

        // Validate oldpeak
        val oldpeakText = binding.etOldpeak.text.toString()
        if (oldpeakText.isEmpty()) {
            binding.tilOldpeak.error = getString(R.string.error_empty_field)
            isValid = false
        } else {
            val oldpeak = oldpeakText.toDoubleOrNull()
            if (oldpeak == null || oldpeak < 0.0 || oldpeak > 10.0) {
                binding.tilOldpeak.error = getString(R.string.error_invalid_oldpeak)
                isValid = false
            } else {
                binding.tilOldpeak.error = null
            }
        }

        // Validate CA
        val caText = binding.etCa.text.toString()
        if (caText.isEmpty()) {
            binding.tilCa.error = getString(R.string.error_empty_field)
            isValid = false
        } else {
            val ca = caText.toIntOrNull()
            if (ca == null || ca < 0 || ca > 4) {
                binding.tilCa.error = getString(R.string.error_invalid_ca)
                isValid = false
            } else {
                binding.tilCa.error = null
            }
        }

        // Validate gender selection
        if (binding.rgGender.checkedRadioButtonId == -1) {
            showToast("Please select gender")
            isValid = false
        }

        return isValid
    }

    private fun collectHealthData(): HealthData {
        val age = binding.etAge.text.toString().toInt()
        val gender = when (binding.rgGender.checkedRadioButtonId) {
            R.id.rbMale -> com.worldheart.data.model.Gender.MALE
            R.id.rbFemale -> com.worldheart.data.model.Gender.FEMALE
            else -> com.worldheart.data.model.Gender.OTHER
        }
        
        val chestPainType = when (binding.spinnerChestPainType.selectedItemPosition) {
            0 -> com.worldheart.data.model.ChestPainType.TYPICAL_ANGINA
            1 -> com.worldheart.data.model.ChestPainType.ATYPICAL_ANGINA
            2 -> com.worldheart.data.model.ChestPainType.NON_ANGINAL_PAIN
            else -> com.worldheart.data.model.ChestPainType.ASYMPTOMATIC
        }

        val restingEcg = when (binding.spinnerRestingEcg.selectedItemPosition) {
            0 -> com.worldheart.data.model.RestingEcg.NORMAL
            1 -> com.worldheart.data.model.RestingEcg.ST_T_ABNORMALITY
            else -> com.worldheart.data.model.RestingEcg.LEFT_VENTRICULAR_HYPERTROPHY
        }

        val slope = when (binding.spinnerSlope.selectedItemPosition) {
            0 -> com.worldheart.data.model.Slope.UPSLOPING
            1 -> com.worldheart.data.model.Slope.FLAT
            else -> com.worldheart.data.model.Slope.DOWNSLOPING
        }

        val thal = when (binding.spinnerThal.selectedItemPosition) {
            0 -> com.worldheart.data.model.Thalassemia.NORMAL
            1 -> com.worldheart.data.model.Thalassemia.FIXED_DEFECT
            else -> com.worldheart.data.model.Thalassemia.REVERSABLE_DEFECT
        }

        val user = PreferenceManager.getUser()
        return HealthData(
            userId = user?.id ?: "default_user",
            age = age,
            gender = gender,
            chestPainType = chestPainType,
            restingBloodPressure = binding.etRestingBp.text.toString().toInt(),
            cholesterol = binding.etCholesterol.text.toString().toInt(),
            fastingBloodSugar = binding.switchFastingBloodSugar.isChecked,
            restingEcg = restingEcg,
            maxHeartRate = binding.etMaxHeartRate.text.toString().toInt(),
            exerciseInducedAngina = binding.switchExerciseAngina.isChecked,
            oldpeak = binding.etOldpeak.text.toString().toDouble(),
            slope = slope,
            ca = binding.etCa.text.toString().toInt(),
            thal = thal
        )
    }

    private fun displayPredictionResult(response: PredictionResponse) {
        binding.cardResult.visibility = View.VISIBLE
        
        // Set prediction text and color
        val predictionText = when (response.prediction) {
            com.worldheart.data.model.Prediction.HEART_DISEASE -> getString(R.string.heart_disease_detected)
            else -> getString(R.string.no_heart_disease)
        }
        binding.tvPrediction.text = predictionText

        val predictionColor = when (response.riskLevel) {
            com.worldheart.data.model.RiskLevel.CRITICAL -> R.color.risk_critical
            com.worldheart.data.model.RiskLevel.HIGH -> R.color.risk_high
            com.worldheart.data.model.RiskLevel.MEDIUM -> R.color.risk_medium
            else -> R.color.risk_low
        }

        binding.tvPrediction.setTextColor(ContextCompat.getColor(this, predictionColor))
        
        // Set probability and risk level
        binding.tvProbability.text = "${getString(R.string.probability)}: ${(response.probability * 100).toInt()}%"
        binding.tvRiskLevel.text = "${getString(R.string.risk_level)}: ${response.riskLevel.name}"
        binding.tvRiskLevel.setTextColor(ContextCompat.getColor(this, predictionColor))

        // Set recommendations
        val recommendationsText = response.recommendations.joinToString("\n• ", "• ")
        binding.tvRecommendations.text = "${getString(R.string.recommendations)}:\n$recommendationsText"

        // Auto-announce result if enabled
        if (viewModel.isVoiceAnnouncementEnabled()) {
            announceResult(response)
        }
    }

    private fun initializeTextToSpeech() {
        textToSpeech = TextToSpeech(this, this)
    }

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            textToSpeech?.language = Locale.US
            textToSpeech?.setSpeechRate(0.8f)
        }
    }

    private fun toggleVoiceAnnouncement() {
        viewModel.toggleVoiceAnnouncement()
    }

    private fun announceResult(response: PredictionResponse) {
        val announcement = buildString {
            append("Prediction result. ")
            append("Risk level: ${response.riskLevel.name}. ")
            append("Confidence: ${(response.confidence * 100).toInt()} percent. ")
            append("Recommendations: ")
            append(response.recommendations.joinToString(", "))
        }

        textToSpeech?.speak(announcement, TextToSpeech.QUEUE_FLUSH, null, null)
    }

    private fun savePredictionResult() {
        viewModel.savePredictionResult()
        showToast(getString(R.string.prediction_saved))
    }

    private fun resetForm() {
        binding.cardResult.visibility = View.GONE
        
        // Clear form fields
        binding.etAge.text?.clear()
        binding.etRestingBp.text?.clear()
        binding.etCholesterol.text?.clear()
        binding.etMaxHeartRate.text?.clear()
        binding.etOldpeak.text?.clear()
        binding.etCa.text?.clear()
        
        // Reset switches
        binding.switchFastingBloodSugar.isChecked = false
        binding.switchExerciseAngina.isChecked = false
        
        // Reset radio buttons
        binding.rgGender.clearCheck()
        
        // Reset spinners
        binding.spinnerChestPainType.setSelection(0)
        binding.spinnerRestingEcg.setSelection(0)
        binding.spinnerSlope.setSelection(0)
        binding.spinnerThal.setSelection(0)
    }

    private fun showLoading(show: Boolean) {
        binding.progressBar.visibility = if (show) View.VISIBLE else View.GONE
        binding.btnPredict.isEnabled = !show
        binding.btnPredict.setText(if (show) "Analyzing..." else getString(R.string.predict_heart_disease))
    }

    private fun showError(message: String) {
        showToast(message)
        Timber.e("Prediction error: $message")
    }

    override fun onDestroy() {
        textToSpeech?.shutdown()
        super.onDestroy()
    }

    override fun onSupportNavigateUp(): Boolean {
        onBackPressed()
        return true
    }
}
