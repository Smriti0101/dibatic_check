package com.worldheart.ui.auth

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.worldheart.data.model.AuthResponse
import com.worldheart.data.model.LoginRequest
import com.worldheart.data.model.SignupRequest
import com.worldheart.data.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel() {

    private val _loginState = MutableLiveData<AuthState>()
    val loginState: LiveData<AuthState> = _loginState

    private val _signupState = MutableLiveData<AuthState>()
    val signupState: LiveData<AuthState> = _signupState

    sealed class AuthState {
        object Idle : AuthState()
        object Loading : AuthState()
        data class Success(val user: com.worldheart.data.model.User, val token: String) : AuthState()
        data class Error(val message: String) : AuthState()
    }

    init {
        _loginState.value = AuthState.Idle
        _signupState.value = AuthState.Idle
    }

    fun login(email: String, password: String) {
        viewModelScope.launch {
            try {
                _loginState.value = AuthState.Loading
                
                val loginRequest = LoginRequest(email, password)
                val response = authRepository.login(loginRequest)
                
                if (response.isSuccessful) {
                    val authResponse = response.body()
                    authResponse?.let {
                        _loginState.value = AuthState.Success(it.user, it.token)
                        Timber.d("Login successful for user: ${it.user.email}")
                    } ?: run {
                        _loginState.value = AuthState.Error("Invalid response from server")
                    }
                } else {
                    val errorMessage = when (response.code()) {
                        401 -> "Invalid email or password"
                        403 -> "Account is locked or disabled"
                        429 -> "Too many login attempts. Please try again later"
                        else -> "Login failed: ${response.message()}"
                    }
                    _loginState.value = AuthState.Error(errorMessage)
                    Timber.e("Login failed: ${response.code()} - ${response.message()}")
                }
            } catch (e: Exception) {
                _loginState.value = AuthState.Error("Network error: ${e.message}")
                Timber.e(e, "Login error")
            }
        }
    }

    fun signup(
        email: String,
        password: String,
        name: String,
        role: com.worldheart.data.model.UserRole,
        phoneNumber: String? = null,
        dateOfBirth: String? = null
    ) {
        viewModelScope.launch {
            try {
                _signupState.value = AuthState.Loading
                
                val signupRequest = SignupRequest(
                    email = email,
                    password = password,
                    name = name,
                    role = role,
                    phoneNumber = phoneNumber,
                    dateOfBirth = dateOfBirth
                )
                
                val response = authRepository.signup(signupRequest)
                
                if (response.isSuccessful) {
                    val authResponse = response.body()
                    authResponse?.let {
                        _signupState.value = AuthState.Success(it.user, it.token)
                        Timber.d("Signup successful for user: ${it.user.email}")
                    } ?: run {
                        _signupState.value = AuthState.Error("Invalid response from server")
                    }
                } else {
                    val errorMessage = when (response.code()) {
                        400 -> "Invalid input data"
                        409 -> "Email already exists"
                        else -> "Signup failed: ${response.message()}"
                    }
                    _signupState.value = AuthState.Error(errorMessage)
                    Timber.e("Signup failed: ${response.code()} - ${response.message()}")
                }
            } catch (e: Exception) {
                _signupState.value = AuthState.Error("Network error: ${e.message}")
                Timber.e(e, "Signup error")
            }
        }
    }

    fun resetLoginState() {
        _loginState.value = AuthState.Idle
    }

    fun resetSignupState() {
        _signupState.value = AuthState.Idle
    }

    fun validateEmail(email: String): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    fun validatePassword(password: String): Boolean {
        return password.length >= 6
    }

    fun validateName(name: String): Boolean {
        return name.trim().length >= 2
    }
}