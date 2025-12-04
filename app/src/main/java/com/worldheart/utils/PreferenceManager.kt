package com.worldheart.utils

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.worldheart.data.model.User

object PreferenceManager {
    
    private const val PREF_NAME = "WorldHeartPrefs"
    private const val KEY_USER = "user"
    private const val KEY_AUTH_TOKEN = "auth_token"
    private const val KEY_REFRESH_TOKEN = "refresh_token"
    private const val KEY_FIRST_LAUNCH = "first_launch"
    private const val KEY_VOICE_ANNOUNCEMENT = "voice_announcement"
    private const val KEY_DARK_MODE = "dark_mode"
    
    private lateinit var sharedPreferences: SharedPreferences
    private val gson = Gson()
    
    fun initialize(context: Context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
    }
    
    fun saveUser(user: User) {
        if (!::sharedPreferences.isInitialized) {
            return
        }
        val userJson = gson.toJson(user)
        sharedPreferences.edit().putString(KEY_USER, userJson).apply()
    }
    
    fun getUser(): User? {
        if (!::sharedPreferences.isInitialized) {
            return null
        }
        val userJson = sharedPreferences.getString(KEY_USER, null)
        return if (userJson != null) {
            gson.fromJson(userJson, User::class.java)
        } else {
            null
        }
    }
    
    fun saveAuthToken(token: String) {
        if (!::sharedPreferences.isInitialized) {
            return
        }
        sharedPreferences.edit().putString(KEY_AUTH_TOKEN, token).apply()
    }
    
    fun getAuthToken(): String? {
        if (!::sharedPreferences.isInitialized) {
            return null
        }
        return sharedPreferences.getString(KEY_AUTH_TOKEN, null)
    }
    
    fun saveRefreshToken(token: String) {
        if (!::sharedPreferences.isInitialized) {
            return
        }
        sharedPreferences.edit().putString(KEY_REFRESH_TOKEN, token).apply()
    }
    
    fun getRefreshToken(): String? {
        if (!::sharedPreferences.isInitialized) {
            return null
        }
        return sharedPreferences.getString(KEY_REFRESH_TOKEN, null)
    }
    
    fun isLoggedIn(): Boolean {
        if (!::sharedPreferences.isInitialized) {
            return false
        }
        return getAuthToken() != null && getUser() != null
    }
    
    fun clearUserData() {
        if (!::sharedPreferences.isInitialized) {
            return
        }
        sharedPreferences.edit().clear().apply()
    }
    
    fun setFirstLaunch(isFirstLaunch: Boolean) {
        if (!::sharedPreferences.isInitialized) {
            return
        }
        sharedPreferences.edit().putBoolean(KEY_FIRST_LAUNCH, isFirstLaunch).apply()
    }
    
    fun isFirstLaunch(): Boolean {
        if (!::sharedPreferences.isInitialized) {
            return true
        }
        return sharedPreferences.getBoolean(KEY_FIRST_LAUNCH, true)
    }
    
    fun setVoiceAnnouncementEnabled(enabled: Boolean) {
        if (!::sharedPreferences.isInitialized) {
            return
        }
        sharedPreferences.edit().putBoolean(KEY_VOICE_ANNOUNCEMENT, enabled).apply()
    }
    
    fun isVoiceAnnouncementEnabled(): Boolean {
        if (!::sharedPreferences.isInitialized) {
            return false
        }
        return sharedPreferences.getBoolean(KEY_VOICE_ANNOUNCEMENT, false)
    }
    
    fun setDarkModeEnabled(enabled: Boolean) {
        if (!::sharedPreferences.isInitialized) {
            return
        }
        sharedPreferences.edit().putBoolean(KEY_DARK_MODE, enabled).apply()
    }
    
    fun isDarkModeEnabled(): Boolean {
        if (!::sharedPreferences.isInitialized) {
            return false
        }
        return sharedPreferences.getBoolean(KEY_DARK_MODE, false)
    }
}