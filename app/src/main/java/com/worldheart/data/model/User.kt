package com.worldheart.data.model

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize

@Parcelize
@Entity(tableName = "users")
data class User(
    @PrimaryKey
    @SerializedName("id")
    val id: String,
    
    @SerializedName("email")
    val email: String,
    
    @SerializedName("name")
    val name: String,
    
    @SerializedName("role")
    val role: UserRole,
    
    @SerializedName("createdAt")
    val createdAt: String,
    
    @SerializedName("updatedAt")
    val updatedAt: String,
    
    @SerializedName("profilePicture")
    val profilePicture: String? = null,
    
    @SerializedName("phoneNumber")
    val phoneNumber: String? = null,
    
    @SerializedName("dateOfBirth")
    val dateOfBirth: String? = null,
    
    @SerializedName("medicalId")
    val medicalId: String? = null
) : Parcelable

enum class UserRole {
    @SerializedName("patient")
    PATIENT,
    
    @SerializedName("employee")
    EMPLOYEE,
    
    @SerializedName("admin")
    ADMIN
}

@Parcelize
data class LoginRequest(
    @SerializedName("email")
    val email: String,
    
    @SerializedName("password")
    val password: String
) : Parcelable

@Parcelize
data class SignupRequest(
    @SerializedName("email")
    val email: String,
    
    @SerializedName("password")
    val password: String,
    
    @SerializedName("name")
    val name: String,
    
    @SerializedName("role")
    val role: UserRole,
    
    @SerializedName("phoneNumber")
    val phoneNumber: String? = null,
    
    @SerializedName("dateOfBirth")
    val dateOfBirth: String? = null
) : Parcelable

@Parcelize
data class AuthResponse(
    @SerializedName("user")
    val user: User,
    
    @SerializedName("token")
    val token: String,
    
    @SerializedName("refreshToken")
    val refreshToken: String
) : Parcelable