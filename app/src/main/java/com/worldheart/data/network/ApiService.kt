package com.worldheart.data.network

import com.worldheart.data.model.AuthResponse
import com.worldheart.data.model.LoginRequest
import com.worldheart.data.model.SignupRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

/**
 * API Service interface for backend communication
 * 
 * To connect to a real backend:
 * 1. Update the base URL in NetworkModule
 * 2. Ensure your backend implements these endpoints
 * 3. The app will automatically use real API calls
 */
interface ApiService {
    
    @POST("auth/login")
    suspend fun login(@Body request: LoginRequest): Response<AuthResponse>
    
    @POST("auth/signup")
    suspend fun signup(@Body request: SignupRequest): Response<AuthResponse>
    
    // Add more endpoints as needed:
    // @POST("predictions/create")
    // suspend fun createPrediction(@Body request: PredictionRequest): Response<PredictionResponse>
    
    // @GET("health-data")
    // suspend fun getHealthData(): Response<List<HealthData>>
}

