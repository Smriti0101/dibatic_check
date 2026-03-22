package com.worldheart.ui.history

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.worldheart.R
import com.worldheart.data.model.PredictionResult
import com.worldheart.data.model.RiskLevel
import com.worldheart.databinding.ItemHealthHistoryBinding
import java.text.SimpleDateFormat
import java.util.*

class HealthHistoryAdapter(
    private val onItemClick: (PredictionResult) -> Unit
) : ListAdapter<PredictionResult, HealthHistoryAdapter.ViewHolder>(DiffCallback()) {
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemHealthHistoryBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding, onItemClick)
    }
    
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
    
    class ViewHolder(
        private val binding: ItemHealthHistoryBinding,
        private val onItemClick: (PredictionResult) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {
        
        fun bind(result: PredictionResult) {
            binding.tvDate.text = formatDate(result.createdAt)
            binding.tvPrediction.text = result.prediction.name.replace("_", " ")
            binding.tvRiskLevel.text = result.riskLevel.name
            binding.tvProbability.text = "${(result.probability * 100).toInt()}%"
            
            val riskColor = when (result.riskLevel) {
                RiskLevel.CRITICAL -> R.color.risk_critical
                RiskLevel.HIGH -> R.color.risk_high
                RiskLevel.MEDIUM -> R.color.risk_medium
                RiskLevel.LOW -> R.color.risk_low
            }
            
            binding.tvRiskLevel.setTextColor(
                ContextCompat.getColor(binding.root.context, riskColor)
            )
            
            binding.root.setOnClickListener {
                onItemClick(result)
            }
        }
        
        private fun formatDate(date: Date): String {
            val format = SimpleDateFormat("MMM dd, yyyy HH:mm", Locale.getDefault())
            return format.format(date)
        }
    }
    
    class DiffCallback : DiffUtil.ItemCallback<PredictionResult>() {
        override fun areItemsTheSame(oldItem: PredictionResult, newItem: PredictionResult): Boolean {
            return oldItem.id == newItem.id
        }
        
        override fun areContentsTheSame(oldItem: PredictionResult, newItem: PredictionResult): Boolean {
            return oldItem == newItem
        }
    }
}

