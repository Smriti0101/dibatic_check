package com.worldheart.ui.auth

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.worldheart.R
import com.worldheart.data.model.UserRole
import com.worldheart.databinding.ActivitySignupBinding
import com.worldheart.ui.dashboard.DashboardActivity
import com.worldheart.utils.PreferenceManager
import com.worldheart.utils.showToast
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch
import timber.log.Timber

@AndroidEntryPoint
class SignupActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySignupBinding
    private val viewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignupBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupUI()
        observeViewModel()
    }

    private fun setupUI() {
        // Set up sign up button
        binding.btnSignUp.setOnClickListener {
            performSignup()
        }

        // Set up login text
        binding.tvLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }

        // Add text change listeners for real-time validation
        binding.etEmail.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) {
                validateEmail()
            }
        }

        binding.etPassword.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) {
                validatePassword()
            }
        }

        binding.etConfirmPassword.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) {
                validateConfirmPassword()
            }
        }
    }

    private fun observeViewModel() {
        viewModel.signupState.observe(this) { state ->
            when (state) {
                is AuthViewModel.AuthState.Loading -> {
                    showLoading(true)
                }
                is AuthViewModel.AuthState.Success -> {
                    showLoading(false)
                    PreferenceManager.saveUser(state.user)
                    PreferenceManager.saveAuthToken(state.token)
                    navigateToDashboard()
                }
                is AuthViewModel.AuthState.Error -> {
                    showLoading(false)
                    showError(state.message)
                }
                else -> {
                    // Handle other states if needed
                }
            }
        }
    }

    private fun performSignup() {
        if (!validateInputs()) {
            return
        }

        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString().trim()
        val name = binding.etName.text.toString().trim()
        val role = if (binding.rbPatient.isChecked) UserRole.PATIENT else UserRole.EMPLOYEE
        val phoneNumber = binding.etPhoneNumber.text.toString().trim().takeIf { it.isNotEmpty() }
        val dateOfBirth = binding.etDateOfBirth.text.toString().trim().takeIf { it.isNotEmpty() }

        lifecycleScope.launch {
            viewModel.signup(email, password, name, role, phoneNumber, dateOfBirth)
        }
    }

    private fun validateInputs(): Boolean {
        val isEmailValid = validateEmail()
        val isPasswordValid = validatePassword()
        val isConfirmPasswordValid = validateConfirmPassword()
        val isNameValid = validateName()
        
        return isEmailValid && isPasswordValid && isConfirmPasswordValid && isNameValid
    }

    private fun validateEmail(): Boolean {
        val email = binding.etEmail.text.toString().trim()
        
        return when {
            email.isEmpty() -> {
                binding.tilEmail.error = "Email is required"
                false
            }
            !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                binding.tilEmail.error = "Invalid email format"
                false
            }
            else -> {
                binding.tilEmail.error = null
                true
            }
        }
    }

    private fun validatePassword(): Boolean {
        val password = binding.etPassword.text.toString()
        
        return when {
            password.isEmpty() -> {
                binding.tilPassword.error = "Password is required"
                false
            }
            password.length < 6 -> {
                binding.tilPassword.error = "Password must be at least 6 characters"
                false
            }
            else -> {
                binding.tilPassword.error = null
                true
            }
        }
    }

    private fun validateConfirmPassword(): Boolean {
        val password = binding.etPassword.text.toString()
        val confirmPassword = binding.etConfirmPassword.text.toString()
        
        return when {
            confirmPassword.isEmpty() -> {
                binding.tilConfirmPassword.error = "Please confirm your password"
                false
            }
            password != confirmPassword -> {
                binding.tilConfirmPassword.error = "Passwords do not match"
                false
            }
            else -> {
                binding.tilConfirmPassword.error = null
                true
            }
        }
    }

    private fun validateName(): Boolean {
        val name = binding.etName.text.toString().trim()
        
        return when {
            name.isEmpty() -> {
                binding.tilName.error = "Name is required"
                false
            }
            name.length < 2 -> {
                binding.tilName.error = "Name must be at least 2 characters"
                false
            }
            else -> {
                binding.tilName.error = null
                true
            }
        }
    }

    private fun showLoading(show: Boolean) {
        binding.progressBar.visibility = if (show) View.VISIBLE else View.GONE
        binding.btnSignUp.isEnabled = !show
        binding.btnSignUp.text = if (show) "Creating account..." else "Sign Up"
    }

    private fun showError(message: String) {
        showToast(message)
        Timber.e("Signup error: $message")
    }

    private fun navigateToDashboard() {
        val intent = Intent(this, DashboardActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }

    override fun onDestroy() {
        super.onDestroy()
        // Clean up resources if needed
    }
}

