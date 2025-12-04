package com.worldheart.data.network;

/**
 * API Service interface for backend communication
 *
 * To connect to a real backend:
 * 1. Update the base URL in NetworkModule
 * 2. Ensure your backend implements these endpoints
 * 3. The app will automatically use real API calls
 */
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J!\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\u0006H\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0007J!\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0001\u0010\u0005\u001a\u00020\tH\u00a7@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u000b"}, d2 = {"Lcom/worldheart/data/network/ApiService;", "", "login", "Lretrofit2/Response;", "Lcom/worldheart/data/model/AuthResponse;", "request", "Lcom/worldheart/data/model/LoginRequest;", "(Lcom/worldheart/data/model/LoginRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signup", "Lcom/worldheart/data/model/SignupRequest;", "(Lcom/worldheart/data/model/SignupRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public abstract interface ApiService {
    
    @retrofit2.http.POST(value = "auth/login")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object login(@retrofit2.http.Body
    @org.jetbrains.annotations.NotNull
    com.worldheart.data.model.LoginRequest request, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.worldheart.data.model.AuthResponse>> $completion);
    
    @retrofit2.http.POST(value = "auth/signup")
    @org.jetbrains.annotations.Nullable
    public abstract java.lang.Object signup(@retrofit2.http.Body
    @org.jetbrains.annotations.NotNull
    com.worldheart.data.model.SignupRequest request, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super retrofit2.Response<com.worldheart.data.model.AuthResponse>> $completion);
}