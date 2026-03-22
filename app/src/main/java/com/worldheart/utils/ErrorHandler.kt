package com.worldheart.utils

import android.content.Context
import com.worldheart.R
import com.worldheart.utils.CrashReportingHelper.logException
import timber.log.Timber

object ErrorHandler {
    
    fun handleError(context: Context, throwable: Throwable): String {
        logException(throwable)
        
        return when (throwable) {
            is java.net.UnknownHostException -> {
                context.getString(R.string.error_network)
            }
            is java.net.SocketTimeoutException -> {
                context.getString(R.string.error_network)
            }
            is java.io.IOException -> {
                context.getString(R.string.error_network)
            }
            else -> {
                Timber.e(throwable, "Unhandled error")
                context.getString(R.string.error_unknown)
            }
        }
    }
    
    fun handleError(context: Context, errorMessage: String): String {
        Timber.e("Error: $errorMessage")
        return errorMessage
    }
}

