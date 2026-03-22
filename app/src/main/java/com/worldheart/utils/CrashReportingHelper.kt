package com.worldheart.utils

import android.content.Context
import timber.log.Timber

object CrashReportingHelper {
    
    fun initialize(context: Context) {
        // In production, initialize Firebase Crashlytics or similar
        Timber.d("Crash reporting initialized")
    }
    
    fun logException(throwable: Throwable, message: String? = null) {
        // In production, log to crash reporting service
        Timber.e(throwable, message ?: "Exception occurred")
    }
    
    fun setUserId(userId: String) {
        Timber.d("Crash reporting user ID set: $userId")
    }
    
    fun setCustomKey(key: String, value: String) {
        Timber.d("Crash reporting custom key: $key = $value")
    }
}

