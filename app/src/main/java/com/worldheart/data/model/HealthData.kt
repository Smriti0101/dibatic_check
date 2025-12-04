package com.worldheart.data.model

import android.os.Parcelable
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.google.gson.annotations.SerializedName
import kotlinx.parcelize.Parcelize
import java.util.Date

@Parcelize
@Entity(tableName = "health_data")
data class HealthData(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    
    @SerializedName("userId")
    val userId: String,
    
    @SerializedName("age")
    val age: Int,
    
    @SerializedName("gender")
    val gender: Gender,
    
    @SerializedName("chestPainType")
    val chestPainType: ChestPainType,
    
    @SerializedName("restingBloodPressure")
    val restingBloodPressure: Int,
    
    @SerializedName("cholesterol")
    val cholesterol: Int,
    
    @SerializedName("fastingBloodSugar")
    val fastingBloodSugar: Boolean,
    
    @SerializedName("restingEcg")
    val restingEcg: RestingEcg,
    
    @SerializedName("maxHeartRate")
    val maxHeartRate: Int,
    
    @SerializedName("exerciseInducedAngina")
    val exerciseInducedAngina: Boolean,
    
    @SerializedName("oldpeak")
    val oldpeak: Double,
    
    @SerializedName("slope")
    val slope: Slope,
    
    @SerializedName("ca")
    val ca: Int,
    
    @SerializedName("thal")
    val thal: Thalassemia,
    
    @SerializedName("createdAt")
    val createdAt: Date = Date(),
    
    @SerializedName("synced")
    val synced: Boolean = false
) : Parcelable

enum class Gender {
    @SerializedName("male")
    MALE,
    
    @SerializedName("female")
    FEMALE,
    
    @SerializedName("other")
    OTHER
}

enum class ChestPainType {
    @SerializedName("typical_angina")
    TYPICAL_ANGINA,
    
    @SerializedName("atypical_angina")
    ATYPICAL_ANGINA,
    
    @SerializedName("non_anginal_pain")
    NON_ANGINAL_PAIN,
    
    @SerializedName("asymptomatic")
    ASYMPTOMATIC
}

enum class RestingEcg {
    @SerializedName("normal")
    NORMAL,
    
    @SerializedName("st_t_abnormality")
    ST_T_ABNORMALITY,
    
    @SerializedName("left_ventricular_hypertrophy")
    LEFT_VENTRICULAR_HYPERTROPHY
}

enum class Slope {
    @SerializedName("upsloping")
    UPSLOPING,
    
    @SerializedName("flat")
    FLAT,
    
    @SerializedName("downsloping")
    DOWNSLOPING
}

enum class Thalassemia {
    @SerializedName("normal")
    NORMAL,
    
    @SerializedName("fixed_defect")
    FIXED_DEFECT,
    
    @SerializedName("reversable_defect")
    REVERSABLE_DEFECT
}

@Parcelize
data class HealthMetrics(
    @SerializedName("age")
    val age: Int,
    
    @SerializedName("gender")
    val gender: Int, // 0 = female, 1 = male
    
    @SerializedName("chestPainType")
    val chestPainType: Int, // 0-3
    
    @SerializedName("restingBloodPressure")
    val restingBloodPressure: Int,
    
    @SerializedName("cholesterol")
    val cholesterol: Int,
    
    @SerializedName("fastingBloodSugar")
    val fastingBloodSugar: Int, // 0 = false, 1 = true
    
    @SerializedName("restingEcg")
    val restingEcg: Int, // 0-2
    
    @SerializedName("maxHeartRate")
    val maxHeartRate: Int,
    
    @SerializedName("exerciseInducedAngina")
    val exerciseInducedAngina: Int, // 0 = false, 1 = true
    
    @SerializedName("oldpeak")
    val oldpeak: Double,
    
    @SerializedName("slope")
    val slope: Int, // 0-2
    
    @SerializedName("ca")
    val ca: Int, // 0-4
    
    @SerializedName("thal")
    val thal: Int // 0-2
) : Parcelable