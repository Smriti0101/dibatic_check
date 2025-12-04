package com.worldheart.data.model;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0007\u0012\u0006\u0010\u0013\u001a\u00020\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0007\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u001eJ\t\u0010;\u001a\u00020\u0003H\u00c6\u0003J\t\u0010<\u001a\u00020\u0007H\u00c6\u0003J\t\u0010=\u001a\u00020\u000fH\u00c6\u0003J\t\u0010>\u001a\u00020\u0015H\u00c6\u0003J\t\u0010?\u001a\u00020\u0017H\u00c6\u0003J\t\u0010@\u001a\u00020\u0007H\u00c6\u0003J\t\u0010A\u001a\u00020\u001aH\u00c6\u0003J\t\u0010B\u001a\u00020\u001cH\u00c6\u0003J\t\u0010C\u001a\u00020\u000fH\u00c6\u0003J\t\u0010D\u001a\u00020\u0005H\u00c6\u0003J\t\u0010E\u001a\u00020\u0007H\u00c6\u0003J\t\u0010F\u001a\u00020\tH\u00c6\u0003J\t\u0010G\u001a\u00020\u000bH\u00c6\u0003J\t\u0010H\u001a\u00020\u0007H\u00c6\u0003J\t\u0010I\u001a\u00020\u0007H\u00c6\u0003J\t\u0010J\u001a\u00020\u000fH\u00c6\u0003J\t\u0010K\u001a\u00020\u0011H\u00c6\u0003J\u00b3\u0001\u0010L\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00072\b\b\u0002\u0010\u0013\u001a\u00020\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00072\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\u000fH\u00c6\u0001J\t\u0010M\u001a\u00020\u0007H\u00d6\u0001J\u0013\u0010N\u001a\u00020\u000f2\b\u0010O\u001a\u0004\u0018\u00010PH\u00d6\u0003J\t\u0010Q\u001a\u00020\u0007H\u00d6\u0001J\t\u0010R\u001a\u00020\u0005H\u00d6\u0001J\u0019\u0010S\u001a\u00020T2\u0006\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020\u0007H\u00d6\u0001R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0016\u0010\u0018\u001a\u00020\u00078\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010 R\u0016\u0010\n\u001a\u00020\u000b8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0016\u0010\r\u001a\u00020\u00078\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010 R\u0016\u0010\u001b\u001a\u00020\u001c8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0016\u0010\u0013\u001a\u00020\u000f8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\'\u0010(R\u0016\u0010\u000e\u001a\u00020\u000f8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010(R\u0016\u0010\b\u001a\u00020\t8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0016\u0010\u0012\u001a\u00020\u00078\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010 R\u0016\u0010\u0014\u001a\u00020\u00158\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0016\u0010\f\u001a\u00020\u00078\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010 R\u0016\u0010\u0010\u001a\u00020\u00118\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0016\u0010\u0016\u001a\u00020\u00178\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u00105R\u0016\u0010\u001d\u001a\u00020\u000f8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u0010(R\u0016\u0010\u0019\u001a\u00020\u001a8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u0010:\u00a8\u0006X"}, d2 = {"Lcom/worldheart/data/model/HealthData;", "Landroid/os/Parcelable;", "id", "", "userId", "", "age", "", "gender", "Lcom/worldheart/data/model/Gender;", "chestPainType", "Lcom/worldheart/data/model/ChestPainType;", "restingBloodPressure", "cholesterol", "fastingBloodSugar", "", "restingEcg", "Lcom/worldheart/data/model/RestingEcg;", "maxHeartRate", "exerciseInducedAngina", "oldpeak", "", "slope", "Lcom/worldheart/data/model/Slope;", "ca", "thal", "Lcom/worldheart/data/model/Thalassemia;", "createdAt", "Ljava/util/Date;", "synced", "(JLjava/lang/String;ILcom/worldheart/data/model/Gender;Lcom/worldheart/data/model/ChestPainType;IIZLcom/worldheart/data/model/RestingEcg;IZDLcom/worldheart/data/model/Slope;ILcom/worldheart/data/model/Thalassemia;Ljava/util/Date;Z)V", "getAge", "()I", "getCa", "getChestPainType", "()Lcom/worldheart/data/model/ChestPainType;", "getCholesterol", "getCreatedAt", "()Ljava/util/Date;", "getExerciseInducedAngina", "()Z", "getFastingBloodSugar", "getGender", "()Lcom/worldheart/data/model/Gender;", "getId", "()J", "getMaxHeartRate", "getOldpeak", "()D", "getRestingBloodPressure", "getRestingEcg", "()Lcom/worldheart/data/model/RestingEcg;", "getSlope", "()Lcom/worldheart/data/model/Slope;", "getSynced", "getThal", "()Lcom/worldheart/data/model/Thalassemia;", "getUserId", "()Ljava/lang/String;", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "app_debug"})
@kotlinx.parcelize.Parcelize
@androidx.room.Entity(tableName = "health_data")
public final class HealthData implements android.os.Parcelable {
    @androidx.room.PrimaryKey(autoGenerate = true)
    private final long id = 0L;
    @com.google.gson.annotations.SerializedName(value = "userId")
    @org.jetbrains.annotations.NotNull
    private final java.lang.String userId = null;
    @com.google.gson.annotations.SerializedName(value = "age")
    private final int age = 0;
    @com.google.gson.annotations.SerializedName(value = "gender")
    @org.jetbrains.annotations.NotNull
    private final com.worldheart.data.model.Gender gender = null;
    @com.google.gson.annotations.SerializedName(value = "chestPainType")
    @org.jetbrains.annotations.NotNull
    private final com.worldheart.data.model.ChestPainType chestPainType = null;
    @com.google.gson.annotations.SerializedName(value = "restingBloodPressure")
    private final int restingBloodPressure = 0;
    @com.google.gson.annotations.SerializedName(value = "cholesterol")
    private final int cholesterol = 0;
    @com.google.gson.annotations.SerializedName(value = "fastingBloodSugar")
    private final boolean fastingBloodSugar = false;
    @com.google.gson.annotations.SerializedName(value = "restingEcg")
    @org.jetbrains.annotations.NotNull
    private final com.worldheart.data.model.RestingEcg restingEcg = null;
    @com.google.gson.annotations.SerializedName(value = "maxHeartRate")
    private final int maxHeartRate = 0;
    @com.google.gson.annotations.SerializedName(value = "exerciseInducedAngina")
    private final boolean exerciseInducedAngina = false;
    @com.google.gson.annotations.SerializedName(value = "oldpeak")
    private final double oldpeak = 0.0;
    @com.google.gson.annotations.SerializedName(value = "slope")
    @org.jetbrains.annotations.NotNull
    private final com.worldheart.data.model.Slope slope = null;
    @com.google.gson.annotations.SerializedName(value = "ca")
    private final int ca = 0;
    @com.google.gson.annotations.SerializedName(value = "thal")
    @org.jetbrains.annotations.NotNull
    private final com.worldheart.data.model.Thalassemia thal = null;
    @com.google.gson.annotations.SerializedName(value = "createdAt")
    @org.jetbrains.annotations.NotNull
    private final java.util.Date createdAt = null;
    @com.google.gson.annotations.SerializedName(value = "synced")
    private final boolean synced = false;
    
    public HealthData(long id, @org.jetbrains.annotations.NotNull
    java.lang.String userId, int age, @org.jetbrains.annotations.NotNull
    com.worldheart.data.model.Gender gender, @org.jetbrains.annotations.NotNull
    com.worldheart.data.model.ChestPainType chestPainType, int restingBloodPressure, int cholesterol, boolean fastingBloodSugar, @org.jetbrains.annotations.NotNull
    com.worldheart.data.model.RestingEcg restingEcg, int maxHeartRate, boolean exerciseInducedAngina, double oldpeak, @org.jetbrains.annotations.NotNull
    com.worldheart.data.model.Slope slope, int ca, @org.jetbrains.annotations.NotNull
    com.worldheart.data.model.Thalassemia thal, @org.jetbrains.annotations.NotNull
    java.util.Date createdAt, boolean synced) {
        super();
    }
    
    public final long getId() {
        return 0L;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String getUserId() {
        return null;
    }
    
    public final int getAge() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.worldheart.data.model.Gender getGender() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.worldheart.data.model.ChestPainType getChestPainType() {
        return null;
    }
    
    public final int getRestingBloodPressure() {
        return 0;
    }
    
    public final int getCholesterol() {
        return 0;
    }
    
    public final boolean getFastingBloodSugar() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.worldheart.data.model.RestingEcg getRestingEcg() {
        return null;
    }
    
    public final int getMaxHeartRate() {
        return 0;
    }
    
    public final boolean getExerciseInducedAngina() {
        return false;
    }
    
    public final double getOldpeak() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.worldheart.data.model.Slope getSlope() {
        return null;
    }
    
    public final int getCa() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.worldheart.data.model.Thalassemia getThal() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.util.Date getCreatedAt() {
        return null;
    }
    
    public final boolean getSynced() {
        return false;
    }
    
    public final long component1() {
        return 0L;
    }
    
    public final int component10() {
        return 0;
    }
    
    public final boolean component11() {
        return false;
    }
    
    public final double component12() {
        return 0.0;
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.worldheart.data.model.Slope component13() {
        return null;
    }
    
    public final int component14() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.worldheart.data.model.Thalassemia component15() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.util.Date component16() {
        return null;
    }
    
    public final boolean component17() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull
    public final java.lang.String component2() {
        return null;
    }
    
    public final int component3() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.worldheart.data.model.Gender component4() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.worldheart.data.model.ChestPainType component5() {
        return null;
    }
    
    public final int component6() {
        return 0;
    }
    
    public final int component7() {
        return 0;
    }
    
    public final boolean component8() {
        return false;
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.worldheart.data.model.RestingEcg component9() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.worldheart.data.model.HealthData copy(long id, @org.jetbrains.annotations.NotNull
    java.lang.String userId, int age, @org.jetbrains.annotations.NotNull
    com.worldheart.data.model.Gender gender, @org.jetbrains.annotations.NotNull
    com.worldheart.data.model.ChestPainType chestPainType, int restingBloodPressure, int cholesterol, boolean fastingBloodSugar, @org.jetbrains.annotations.NotNull
    com.worldheart.data.model.RestingEcg restingEcg, int maxHeartRate, boolean exerciseInducedAngina, double oldpeak, @org.jetbrains.annotations.NotNull
    com.worldheart.data.model.Slope slope, int ca, @org.jetbrains.annotations.NotNull
    com.worldheart.data.model.Thalassemia thal, @org.jetbrains.annotations.NotNull
    java.util.Date createdAt, boolean synced) {
        return null;
    }
    
    @java.lang.Override
    public int describeContents() {
        return 0;
    }
    
    @java.lang.Override
    public boolean equals(@org.jetbrains.annotations.Nullable
    java.lang.Object other) {
        return false;
    }
    
    @java.lang.Override
    public int hashCode() {
        return 0;
    }
    
    @java.lang.Override
    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        return null;
    }
    
    @java.lang.Override
    public void writeToParcel(@org.jetbrains.annotations.NotNull
    android.os.Parcel parcel, int flags) {
    }
}