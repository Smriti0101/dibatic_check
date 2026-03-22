package com.worldheart

import android.app.Application
import android.content.Context
import androidx.hilt.work.HiltWorkerFactory
import androidx.work.Configuration
import com.worldheart.utils.PreferenceManager
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber
import javax.inject.Inject

@HiltAndroidApp
class WorldHeartApplication : Application(), Configuration.Provider {

    @Inject
    lateinit var workerFactory: HiltWorkerFactory

    override val workManagerConfiguration: Configuration
        get() = Configuration.Builder()
            .setWorkerFactory(workerFactory)
            .build()

    override fun onCreate() {
        super.onCreate()
        
        appContext = applicationContext
        
        // Initialize Timber for logging
        if (BuildConfig.DEBUG) {
            Timber.plant(Timber.DebugTree())
        }
        
        // Initialize preferences
        PreferenceManager.initialize(this)
        
        // Initialize theme manager
        com.worldheart.utils.ThemeManager.initialize(this)
        
        // Initialize crash reporting
        com.worldheart.utils.CrashReportingHelper.initialize(this)
        
        // Initialize notification channel
        com.worldheart.utils.NotificationHelper.createNotificationChannel(this)
        
        Timber.d("WorldHeart Application initialized")
    }

    companion object {
        lateinit var appContext: Context
            private set
    }
}