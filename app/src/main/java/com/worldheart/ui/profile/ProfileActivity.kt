package com.worldheart.ui.profile

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import com.worldheart.R
import com.worldheart.databinding.ActivityProfileBinding
import com.worldheart.ui.auth.LoginActivity
import com.worldheart.utils.PreferenceManager
import com.worldheart.utils.ThemeManager
import com.worldheart.utils.showToast
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ProfileActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProfileBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
        setupThemeToggle()
        loadUserData()
    }

    private fun setupUI() {
        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Profile"

        binding.btnLogout.setOnClickListener {
            performLogout()
        }

        binding.btnEditProfile.setOnClickListener {
            showToast("Edit profile functionality coming soon")
        }
    }

    private fun setupThemeToggle() {
        when (ThemeManager.getThemeMode(this)) {
            ThemeManager.ThemeMode.LIGHT -> binding.toggleTheme.check(R.id.btnThemeLight)
            ThemeManager.ThemeMode.DARK -> binding.toggleTheme.check(R.id.btnThemeDark)
            ThemeManager.ThemeMode.SYSTEM -> binding.toggleTheme.check(R.id.btnThemeSystem)
        }
        binding.toggleTheme.addOnButtonCheckedListener { _, checkedId, isChecked ->
            if (!isChecked) return@addOnButtonCheckedListener
            val mode = when (checkedId) {
                R.id.btnThemeLight -> ThemeManager.ThemeMode.LIGHT
                R.id.btnThemeDark -> ThemeManager.ThemeMode.DARK
                else -> ThemeManager.ThemeMode.SYSTEM
            }
            if (mode == ThemeManager.getThemeMode(this)) return@addOnButtonCheckedListener
            ThemeManager.setThemeMode(this, mode)
            recreate()
        }
    }

    private fun loadUserData() {
        val user = PreferenceManager.getUser()
        user?.let {
            binding.tvName.text = it.name
            binding.tvEmail.text = it.email
            binding.tvRole.text = it.role.name
            it.phoneNumber?.let { phone ->
                binding.tvPhoneNumber.text = phone
            } ?: run {
                binding.tvPhoneNumber.text = "Not provided"
            }
            it.dateOfBirth?.let { dob ->
                binding.tvDateOfBirth.text = dob
            } ?: run {
                binding.tvDateOfBirth.text = "Not provided"
            }
        } ?: run {
            showToast("Failed to load user data")
            finish()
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

