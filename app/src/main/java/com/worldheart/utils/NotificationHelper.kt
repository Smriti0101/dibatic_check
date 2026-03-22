package com.worldheart.utils

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.worldheart.R
import com.worldheart.ui.dashboard.DashboardActivity
import timber.log.Timber

object NotificationHelper {
    private const val CHANNEL_ID = "heart_check_channel"
    private const val CHANNEL_NAME = "Heart Check Notifications"
    private const val CHANNEL_DESCRIPTION = "Notifications for health reminders and alerts"
    
    fun createNotificationChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                CHANNEL_ID,
                CHANNEL_NAME,
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = CHANNEL_DESCRIPTION
                enableVibration(true)
                enableLights(true)
            }
            
            val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            notificationManager.createNotificationChannel(channel)
        }
    }
    
    fun showHealthReminder(context: Context, title: String, message: String, notificationId: Int = 1) {
        createNotificationChannel(context)
        
        val intent = Intent(context, DashboardActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        
        val pendingIntent = PendingIntent.getActivity(
            context,
            0,
            intent,
            PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
        )
        
        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_heart_pulse)
            .setContentTitle(title)
            .setContentText(message)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build()
        
        try {
            NotificationManagerCompat.from(context).notify(notificationId, notification)
        } catch (e: Exception) {
            Timber.e(e, "Error showing notification")
        }
    }
    
    fun showHighRiskAlert(context: Context, riskLevel: String, notificationId: Int = 2) {
        showHealthReminder(
            context,
            "High Risk Alert",
            "Your recent prediction shows a $riskLevel risk level. Please consult with a healthcare provider.",
            notificationId
        )
    }
}

