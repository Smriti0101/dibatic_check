package com.worldheart.ui.history

import android.os.Bundle
import android.view.MenuItem
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.components.XAxis
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import androidx.recyclerview.widget.LinearLayoutManager
import com.worldheart.R
import com.worldheart.databinding.ActivityHealthHistoryBinding
import com.worldheart.utils.PreferenceManager
import com.worldheart.utils.showToast
import dagger.hilt.android.AndroidEntryPoint
import java.text.SimpleDateFormat
import java.util.*

@AndroidEntryPoint
class HealthHistoryActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityHealthHistoryBinding
    private val viewModel: HealthHistoryViewModel by viewModels()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHealthHistoryBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerViewHistory.layoutManager = LinearLayoutManager(this)
        
        setupToolbar()
        setupViewModel()
        loadHistory()
    }
    
    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.health_history)
    }
    
    private fun setupViewModel() {
        viewModel.predictionResults.observe(this) { results ->
            if (results.isNotEmpty()) {
                binding.tvEmptyState.visibility = android.view.View.GONE
                binding.chartContainer.visibility = android.view.View.VISIBLE
                binding.recyclerViewHistory.visibility = android.view.View.VISIBLE
                displayHistory(results)
                setupCharts(results)
            } else {
                binding.tvEmptyState.visibility = android.view.View.VISIBLE
                binding.chartContainer.visibility = android.view.View.GONE
                binding.recyclerViewHistory.visibility = android.view.View.GONE
            }
        }
        
        viewModel.healthTrends.observe(this) { trends ->
            displayTrends(trends)
        }
    }
    
    private fun loadHistory() {
        val user = PreferenceManager.getUser()
        if (user != null) {
            viewModel.loadHistory(user.id)
            viewModel.loadTrends(user.id)
        }
    }
    
    private fun displayHistory(results: List<com.worldheart.data.model.PredictionResult>) {
        val adapter = HealthHistoryAdapter { result ->
            showToast("Prediction from ${formatDate(result.createdAt)}")
        }
        binding.recyclerViewHistory.adapter = adapter
        adapter.submitList(results)
    }
    
    private fun setupCharts(results: List<com.worldheart.data.model.PredictionResult>) {
        setupRiskChart(results)
        setupProbabilityChart(results)
    }
    
    private fun setupRiskChart(results: List<com.worldheart.data.model.PredictionResult>) {
        val entries = results.mapIndexed { index, result ->
            Entry(index.toFloat(), result.probability.toFloat() * 100f)
        }
        
        val dataSet = LineDataSet(entries, "Risk Probability (%)").apply {
            color = getColor(R.color.risk_high)
            valueTextColor = getColor(R.color.text_primary)
            lineWidth = 2f
            setCircleColor(getColor(R.color.risk_high))
            circleRadius = 4f
            setDrawCircleHole(false)
        }
        
        val lineData = LineData(dataSet)
        binding.chartRisk.data = lineData
        binding.chartRisk.description.text = "Risk Over Time"
        binding.chartRisk.invalidate()
    }
    
    private fun setupProbabilityChart(results: List<com.worldheart.data.model.PredictionResult>) {
        val entries = results.mapIndexed { index, result ->
            Entry(index.toFloat(), result.confidence.toFloat() * 100f)
        }
        
        val dataSet = LineDataSet(entries, "Confidence (%)").apply {
            color = getColor(R.color.risk_medium)
            valueTextColor = getColor(R.color.text_primary)
            lineWidth = 2f
            setCircleColor(getColor(R.color.risk_medium))
            circleRadius = 4f
            setDrawCircleHole(false)
        }
        
        val lineData = LineData(dataSet)
        binding.chartConfidence.data = lineData
        binding.chartConfidence.description.text = "Confidence Over Time"
        binding.chartConfidence.invalidate()
    }
    
    private fun displayTrends(trends: com.worldheart.data.repository.HealthTrends) {
        binding.tvTotalPredictions.text = "Total Predictions: ${trends.totalPredictions}"
        binding.tvAverageRisk.text = "Average Risk: ${(trends.averageRisk * 100).toInt()}%"
        binding.tvCriticalAlerts.text = "Critical Alerts: ${trends.criticalAlerts}"
        
        val trendText = when (trends.trendDirection) {
            com.worldheart.data.repository.TrendDirection.INCREASING -> "Trend: Increasing Risk"
            com.worldheart.data.repository.TrendDirection.DECREASING -> "Trend: Decreasing Risk"
            com.worldheart.data.repository.TrendDirection.STABLE -> "Trend: Stable"
        }
        binding.tvTrend.text = trendText
    }
    
    private fun formatDate(date: Date): String {
        val format = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault())
        return format.format(date)
    }
    
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                finish()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}

