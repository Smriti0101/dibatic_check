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

    /** Number of pregnancies (use 0 if not applicable). */
    @SerializedName("pregnancies")
    val pregnancies: Int,

    @SerializedName("glucose")
    val glucose: Int,

    @SerializedName("bloodPressure")
    val bloodPressure: Int,

    @SerializedName("skinThickness")
    val skinThickness: Int,

    @SerializedName("insulin")
    val insulin: Int,

    @SerializedName("bmi")
    val bmi: Double,

    @SerializedName("diabetesPedigreeFunction")
    val diabetesPedigreeFunction: Double,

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

/**
 * Numeric feature vector for the on-device model (8 inputs, Pima Indians–style ordering).
 */
@Parcelize
data class HealthMetrics(
    @SerializedName("pregnancies")
    val pregnancies: Int,

    @SerializedName("glucose")
    val glucose: Int,

    @SerializedName("bloodPressure")
    val bloodPressure: Int,

    @SerializedName("skinThickness")
    val skinThickness: Int,

    @SerializedName("insulin")
    val insulin: Int,

    @SerializedName("bmi")
    val bmi: Double,

    @SerializedName("diabetesPedigreeFunction")
    val diabetesPedigreeFunction: Double,

    @SerializedName("age")
    val age: Int
) : Parcelable
