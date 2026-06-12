package com.worldheart.data.local

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import android.content.Context
import com.worldheart.data.local.dao.HealthDataDao
import com.worldheart.data.local.dao.PredictionResultDao
import com.worldheart.data.local.dao.UserDao
import com.worldheart.data.model.HealthData
import com.worldheart.data.model.PredictionResult
import com.worldheart.data.model.User

@Database(
    entities = [User::class, HealthData::class, PredictionResult::class],
    version = 2,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class HeartDatabase : RoomDatabase() {
    
    abstract fun userDao(): UserDao
    abstract fun healthDataDao(): HealthDataDao
    abstract fun predictionResultDao(): PredictionResultDao
    
    companion object {
        @Volatile
        private var INSTANCE: HeartDatabase? = null
        
        private const val DATABASE_NAME = "health_database"
        
        fun getDatabase(context: Context): HeartDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    HeartDatabase::class.java,
                    DATABASE_NAME
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}

