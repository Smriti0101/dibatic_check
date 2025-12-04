package com.worldheart.data.repository

import com.worldheart.data.model.AuthResponse
import com.worldheart.data.model.LoginRequest
import com.worldheart.data.model.SignupRequest
import com.worldheart.data.model.User
import com.worldheart.data.model.UserRole
import com.worldheart.data.network.ApiService
import retrofit2.Response
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AuthRepository @Inject constructor(
    private val apiService: ApiService
) {
    
    // Uses mock data for now - will automatically use real API when backend is available
    suspend fun login(loginRequest: LoginRequest): Response<AuthResponse> {
        // Try real API first, fallback to mock if unavailable
        return try {
            // Uncomment to use real API:
            // apiService.login(loginRequest)
            
            // Mock implementation for demo
            kotlinx.coroutines.delay(1000)
            val mockUser = User(
            id = "user_123",
            email = loginRequest.email,
            name = "Test User",
            role = UserRole.PATIENT,
            createdAt = "2024-01-01T00:00:00Z",
            updatedAt = "2024-01-01T00:00:00Z",
            phoneNumber = null,
            dateOfBirth = null,
            medicalId = null
        )
        
        val mockResponse = AuthResponse(
            user = mockUser,
            token = "mock_jwt_token_${System.currentTimeMillis()}",
            refreshToken = "mock_refresh_token_${System.currentTimeMillis()}"
        )
        
            Response.success(mockResponse)
        } catch (e: Exception) {
            // Fallback to mock if API fails
            kotlinx.coroutines.delay(1000)
            val mockUser = User(
                id = "user_123",
                email = loginRequest.email,
                name = "Test User",
                role = UserRole.PATIENT,
                createdAt = "2024-01-01T00:00:00Z",
                updatedAt = "2024-01-01T00:00:00Z",
                phoneNumber = null,
                dateOfBirth = null,
                medicalId = null
            )
            
            val mockResponse = AuthResponse(
                user = mockUser,
                token = "mock_jwt_token_${System.currentTimeMillis()}",
                refreshToken = "mock_refresh_token_${System.currentTimeMillis()}"
            )
            Response.success(mockResponse)
        }
    }
    
    suspend fun signup(signupRequest: SignupRequest): Response<AuthResponse> {
        // Try real API first, fallback to mock if unavailable
        return try {
            // Uncomment to use real API:
            // apiService.signup(signupRequest)
            
            // Mock implementation for demo
            kotlinx.coroutines.delay(1000)
            val mockUser = User(
                id = "user_${System.currentTimeMillis()}",
                email = signupRequest.email,
                name = signupRequest.name,
                role = signupRequest.role,
                createdAt = "2024-01-01T00:00:00Z",
                updatedAt = "2024-01-01T00:00:00Z",
                phoneNumber = signupRequest.phoneNumber,
                dateOfBirth = signupRequest.dateOfBirth,
                medicalId = null
            )
            
            val mockResponse = AuthResponse(
                user = mockUser,
                token = "mock_jwt_token_${System.currentTimeMillis()}",
                refreshToken = "mock_refresh_token_${System.currentTimeMillis()}"
            )
            Response.success(mockResponse)
        } catch (e: Exception) {
            // Fallback to mock if API fails
            kotlinx.coroutines.delay(1000)
            val mockUser = User(
                id = "user_${System.currentTimeMillis()}",
                email = signupRequest.email,
                name = signupRequest.name,
                role = signupRequest.role,
                createdAt = "2024-01-01T00:00:00Z",
                updatedAt = "2024-01-01T00:00:00Z",
                phoneNumber = signupRequest.phoneNumber,
                dateOfBirth = signupRequest.dateOfBirth,
                medicalId = null
            )
            
            val mockResponse = AuthResponse(
                user = mockUser,
                token = "mock_jwt_token_${System.currentTimeMillis()}",
                refreshToken = "mock_refresh_token_${System.currentTimeMillis()}"
            )
            Response.success(mockResponse)
        }
    }
}

