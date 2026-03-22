package com.worldheart.di

import android.content.Context
import com.worldheart.data.local.HeartDatabase
import com.worldheart.data.local.dao.HealthDataDao
import com.worldheart.data.local.dao.PredictionResultDao
import com.worldheart.data.local.dao.UserDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    
    @Provides
    @Singleton
    fun provideContext(@ApplicationContext context: Context): Context {
        return context
    }
    
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): HeartDatabase {
        return HeartDatabase.getDatabase(context)
    }
    
    @Provides
    @Singleton
    fun provideUserDao(database: HeartDatabase): UserDao {
        return database.userDao()
    }
    
    @Provides
    @Singleton
    fun provideHealthDataDao(database: HeartDatabase): HealthDataDao {
        return database.healthDataDao()
    }
    
    @Provides
    @Singleton
    fun providePredictionResultDao(database: HeartDatabase): PredictionResultDao {
        return database.predictionResultDao()
    }
}

