package com.worldheart.data.local

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.worldheart.data.model.*
import java.util.Date

class Converters {
    
    private val gson = Gson()
    
    @TypeConverter
    fun fromGender(value: Gender): String {
        return value.name
    }
    
    @TypeConverter
    fun toGender(value: String): Gender {
        return Gender.valueOf(value)
    }
    
    @TypeConverter
    fun fromChestPainType(value: ChestPainType): String {
        return value.name
    }
    
    @TypeConverter
    fun toChestPainType(value: String): ChestPainType {
        return ChestPainType.valueOf(value)
    }
    
    @TypeConverter
    fun fromRestingEcg(value: RestingEcg): String {
        return value.name
    }
    
    @TypeConverter
    fun toRestingEcg(value: String): RestingEcg {
        return RestingEcg.valueOf(value)
    }
    
    @TypeConverter
    fun fromSlope(value: Slope): String {
        return value.name
    }
    
    @TypeConverter
    fun toSlope(value: String): Slope {
        return Slope.valueOf(value)
    }
    
    @TypeConverter
    fun fromThalassemia(value: Thalassemia): String {
        return value.name
    }
    
    @TypeConverter
    fun toThalassemia(value: String): Thalassemia {
        return Thalassemia.valueOf(value)
    }
    
    @TypeConverter
    fun fromPrediction(value: Prediction): String {
        return value.name
    }
    
    @TypeConverter
    fun toPrediction(value: String): Prediction {
        return Prediction.valueOf(value)
    }
    
    @TypeConverter
    fun fromRiskLevel(value: RiskLevel): String {
        return value.name
    }
    
    @TypeConverter
    fun toRiskLevel(value: String): RiskLevel {
        return RiskLevel.valueOf(value)
    }
    
    @TypeConverter
    fun fromUserRole(value: UserRole): String {
        return value.name
    }
    
    @TypeConverter
    fun toUserRole(value: String): UserRole {
        return UserRole.valueOf(value)
    }
    
    @TypeConverter
    fun fromDate(value: Date?): Long? {
        return value?.time
    }
    
    @TypeConverter
    fun toDate(value: Long?): Date? {
        return value?.let { Date(it) }
    }
    
    @TypeConverter
    fun fromStringList(value: List<String>): String {
        return gson.toJson(value)
    }
    
    @TypeConverter
    fun toStringList(value: String): List<String> {
        val listType = object : TypeToken<List<String>>() {}.type
        return gson.fromJson(value, listType)
    }
    
    @TypeConverter
    fun fromStringMap(value: Map<String, Double>): String {
        return gson.toJson(value)
    }
    
    @TypeConverter
    fun toStringMap(value: String): Map<String, Double> {
        val mapType = object : TypeToken<Map<String, Double>>() {}.type
        return gson.fromJson(value, mapType) ?: emptyMap()
    }
}

