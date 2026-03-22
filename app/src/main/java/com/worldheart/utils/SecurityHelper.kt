package com.worldheart.utils

import android.content.Context
import android.content.SharedPreferences
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import timber.log.Timber

object SecurityHelper {
    
    private const val PREFS_NAME = "secure_prefs"
    
    fun getEncryptedPreferences(context: Context): SharedPreferences {
        return try {
            val masterKey = MasterKey.Builder(context)
                .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
                .build()
            
            EncryptedSharedPreferences.create(
                context,
                PREFS_NAME,
                masterKey,
                EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
            )
        } catch (e: Exception) {
            Timber.e(e, "Error creating encrypted preferences, falling back to regular preferences")
            context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        }
    }
    
    fun encryptString(context: Context, value: String): String {
        // In production, use proper encryption
        // For now, return base64 encoded (not secure, but better than plain text)
        return android.util.Base64.encodeToString(value.toByteArray(), android.util.Base64.DEFAULT)
    }
    
    fun decryptString(context: Context, encryptedValue: String): String {
        return try {
            String(android.util.Base64.decode(encryptedValue, android.util.Base64.DEFAULT))
        } catch (e: Exception) {
            Timber.e(e, "Error decrypting string")
            ""
        }
    }
}

