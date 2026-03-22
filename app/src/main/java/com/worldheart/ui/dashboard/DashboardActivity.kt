package com.worldheart.ui.dashboard

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import com.worldheart.R
import com.worldheart.databinding.ActivityDashboardBinding
import com.worldheart.ui.auth.LoginActivity
import com.worldheart.ui.prediction.PredictionActivity
import com.worldheart.ui.profile.ProfileActivity
import com.worldheart.ui.history.HealthHistoryActivity
import com.worldheart.utils.PreferenceManager
import com.worldheart.utils.showToast
import com.worldheart.utils.AnalyticsHelper
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class DashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDashboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        AnalyticsHelper.logScreenView("Dashboard")
        
        setupToolbar()
        setupButtons()
    }

    private fun setupToolbar() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.title = getString(R.string.dashboard)
    }

    private fun setupButtons() {
        binding.btnNewPrediction.setOnClickListener {
            AnalyticsHelper.logUserAction("new_prediction_clicked")
            startActivity(Intent(this, PredictionActivity::class.java))
        }

        binding.btnProfile.setOnClickListener {
            AnalyticsHelper.logUserAction("profile_clicked")
            startActivity(Intent(this, ProfileActivity::class.java))
        }

        binding.btnHistory.setOnClickListener {
            AnalyticsHelper.logUserAction("history_clicked")
            startActivity(Intent(this, HealthHistoryActivity::class.java))
        }

        binding.btnLogout.setOnClickListener {
            AnalyticsHelper.logUserAction("logout_clicked")
            performLogout()
        }
    }

    private fun performLogout() {
        PreferenceManager.clearUserData()
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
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
