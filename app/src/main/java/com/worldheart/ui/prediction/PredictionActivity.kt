package com.worldheart.ui.prediction

import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.worldheart.R
import com.worldheart.data.model.Gender
import com.worldheart.data.model.HealthData
import com.worldheart.data.model.Prediction
import com.worldheart.data.model.PredictionResponse
import com.worldheart.databinding.ActivityPredictionBinding
import com.worldheart.utils.AnalyticsHelper
import com.worldheart.utils.NotificationHelper
import com.worldheart.utils.PreferenceManager
import com.worldheart.utils.showToast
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
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.diabetes_prediction)

        binding.rgGender.setOnCheckedChangeListener { _, checkedId ->
            when (checkedId) {
                R.id.rbMale -> viewModel.updateGender("male")
                R.id.rbFemale -> viewModel.updateGender("female")
                R.id.rbOther -> viewModel.updateGender("other")
            }
        }

        binding.btnPredict.setOnClickListener {
            performPrediction()
        }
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
                else -> {}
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
            viewModel.predictDiabetes(healthData)
        } catch (e: Exception) {
            showError("Invalid input: ${e.message}")
            Timber.e(e, "Error collecting health data")
        }
    }

    private fun validateIntField(
        text: String,
        layout: com.google.android.material.textfield.TextInputLayout,
        validator: (Int) -> Boolean,
        errorRes: Int
    ): Boolean {
        if (text.isEmpty()) {
            layout.error = getString(R.string.error_empty_field)
            return false
        }
        val v = text.toIntOrNull()
        if (v == null || !validator(v)) {
            layout.error = getString(errorRes)
            return false
        }
        layout.error = null
        return true
    }

    private fun validateInputs(): Boolean {
        var ok = true
        val ageText = binding.etAge.text.toString()
        if (ageText.isEmpty()) {
            binding.tilAge.error = getString(R.string.error_empty_field)
            ok = false
        } else {
            val age = ageText.toIntOrNull()
            if (age == null || age < 18 || age > 120) {
                binding.tilAge.error = getString(R.string.error_invalid_age)
                ok = false
            } else {
                binding.tilAge.error = null
            }
        }

        ok = validateIntField(
            binding.etPregnancies.text.toString(),
            binding.tilPregnancies,
            { it in 0..20 },
            R.string.error_invalid_pregnancies
        ) && ok

        ok = validateIntField(
            binding.etGlucose.text.toString(),
            binding.tilGlucose,
            { it in 0..250 },
            R.string.error_invalid_glucose
        ) && ok

        ok = validateIntField(
            binding.etBloodPressure.text.toString(),
            binding.tilBloodPressure,
            { it in 0..200 },
            R.string.error_invalid_blood_pressure
        ) && ok

        ok = validateIntField(
            binding.etSkinThickness.text.toString(),
            binding.tilSkinThickness,
            { it in 0..120 },
            R.string.error_invalid_skin
        ) && ok

        ok = validateIntField(
            binding.etInsulin.text.toString(),
            binding.tilInsulin,
            { it in 0..900 },
            R.string.error_invalid_insulin
        ) && ok

        val bmiText = binding.etBmi.text.toString()
        if (bmiText.isEmpty()) {
            binding.tilBmi.error = getString(R.string.error_empty_field)
            ok = false
        } else {
            val bmi = bmiText.toDoubleOrNull()
            if (bmi == null || bmi < 10.0 || bmi > 70.0) {
                binding.tilBmi.error = getString(R.string.error_invalid_bmi)
                ok = false
            } else {
                binding.tilBmi.error = null
            }
        }

        val pedText = binding.etDiabetesPedigree.text.toString()
        if (pedText.isEmpty()) {
            binding.tilDiabetesPedigree.error = getString(R.string.error_empty_field)
            ok = false
        } else {
            val ped = pedText.toDoubleOrNull()
            if (ped == null || ped < 0.0 || ped > 3.0) {
                binding.tilDiabetesPedigree.error = getString(R.string.error_invalid_pedigree)
                ok = false
            } else {
                binding.tilDiabetesPedigree.error = null
            }
        }

        if (binding.rgGender.checkedRadioButtonId == -1) {
            showToast("Please select gender")
            ok = false
        }

        return ok
    }

    private fun collectHealthData(): HealthData {
        val gender = when (binding.rgGender.checkedRadioButtonId) {
            R.id.rbMale -> Gender.MALE
            R.id.rbFemale -> Gender.FEMALE
            else -> Gender.OTHER
        }
        val user = PreferenceManager.getUser()
        return HealthData(
            userId = user?.id ?: "default_user",
            age = binding.etAge.text.toString().toInt(),
            gender = gender,
            pregnancies = binding.etPregnancies.text.toString().toInt(),
            glucose = binding.etGlucose.text.toString().toInt(),
            bloodPressure = binding.etBloodPressure.text.toString().toInt(),
            skinThickness = binding.etSkinThickness.text.toString().toInt(),
            insulin = binding.etInsulin.text.toString().toInt(),
            bmi = binding.etBmi.text.toString().toDouble(),
            diabetesPedigreeFunction = binding.etDiabetesPedigree.text.toString().toDouble()
        )
    }

    private fun displayPredictionResult(response: PredictionResponse) {
        binding.cardResult.visibility = View.VISIBLE
        val predictionText = when (response.prediction) {
            Prediction.DIABETES -> getString(R.string.diabetes_elevated_risk)
            else -> getString(R.string.no_diabetes)
        }
        binding.tvPrediction.text = predictionText

        val predictionColor = when (response.riskLevel) {
            com.worldheart.data.model.RiskLevel.CRITICAL -> R.color.risk_critical
            com.worldheart.data.model.RiskLevel.HIGH -> R.color.risk_high
            com.worldheart.data.model.RiskLevel.MEDIUM -> R.color.risk_medium
            else -> R.color.risk_low
        }

        binding.tvPrediction.setTextColor(ContextCompat.getColor(this, predictionColor))
        binding.tvProbability.text = "${getString(R.string.probability)}: ${(response.probability * 100).toInt()}%"
        binding.tvRiskLevel.text = "${getString(R.string.risk_level)}: ${response.riskLevel.name}"
        binding.tvRiskLevel.setTextColor(ContextCompat.getColor(this, predictionColor))

        val recommendationsText = response.recommendations.joinToString("\n• ", "• ")
        binding.tvRecommendations.text = "${getString(R.string.recommendations)}:\n$recommendationsText"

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

    private fun showLoading(show: Boolean) {
        binding.progressBar.visibility = if (show) View.VISIBLE else View.GONE
        binding.btnPredict.isEnabled = !show
        binding.btnPredict.text = if (show) "Analyzing…" else getString(R.string.predict_diabetes)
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
