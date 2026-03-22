package com.worldheart.utils

import android.content.Context
import timber.log.Timber

object AnalyticsHelper {
    
    fun logEvent(eventName: String, parameters: Map<String, Any> = emptyMap()) {
        // In production, integrate with Firebase Analytics or similar
        Timber.d("Analytics Event: $eventName with params: $parameters")
    }
    
    fun logScreenView(screenName: String) {
        logEvent("screen_view", mapOf("screen_name" to screenName))
    }
    
    fun logPrediction(prediction: String, riskLevel: String, probability: Double) {
        logEvent("prediction_made", mapOf(
            "prediction" to prediction,
            "risk_level" to riskLevel,
            "probability" to probability
        ))
    }
    
    fun logUserAction(action: String, details: Map<String, Any> = emptyMap()) {
        logEvent("user_action", mapOf("action" to action) + details)
    }
    
    fun setUserProperty(property: String, value: String) {
        Timber.d("User Property: $property = $value")
    }
}

