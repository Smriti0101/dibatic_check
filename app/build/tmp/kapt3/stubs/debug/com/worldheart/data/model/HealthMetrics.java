package com.worldheart.data.model;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0006\n\u0002\b#\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0011J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\rH\u00c6\u0003J\t\u0010#\u001a\u00020\u0003H\u00c6\u0003J\t\u0010$\u001a\u00020\u0003H\u00c6\u0003J\t\u0010%\u001a\u00020\u0003H\u00c6\u0003J\t\u0010&\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\'\u001a\u00020\u0003H\u00c6\u0003J\t\u0010(\u001a\u00020\u0003H\u00c6\u0003J\t\u0010)\u001a\u00020\u0003H\u00c6\u0003J\t\u0010*\u001a\u00020\u0003H\u00c6\u0003J\t\u0010+\u001a\u00020\u0003H\u00c6\u0003J\t\u0010,\u001a\u00020\u0003H\u00c6\u0003J\t\u0010-\u001a\u00020\u0003H\u00c6\u0003J\u008b\u0001\u0010.\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u0003H\u00c6\u0001J\t\u0010/\u001a\u00020\u0003H\u00d6\u0001J\u0013\u00100\u001a\u0002012\b\u00102\u001a\u0004\u0018\u000103H\u00d6\u0003J\t\u00104\u001a\u00020\u0003H\u00d6\u0001J\t\u00105\u001a\u000206H\u00d6\u0001J\u0019\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020\u0003H\u00d6\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\u000f\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0016\u0010\u000b\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0016\u0010\f\u001a\u00020\r8\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0016\u0010\u000e\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013R\u0016\u0010\u0010\u001a\u00020\u00038\u0006X\u0087\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0013\u00a8\u0006<"}, d2 = {"Lcom/worldheart/data/model/HealthMetrics;", "Landroid/os/Parcelable;", "age", "", "gender", "chestPainType", "restingBloodPressure", "cholesterol", "fastingBloodSugar", "restingEcg", "maxHeartRate", "exerciseInducedAngina", "oldpeak", "", "slope", "ca", "thal", "(IIIIIIIIIDIII)V", "getAge", "()I", "getCa", "getChestPainType", "getCholesterol", "getExerciseInducedAngina", "getFastingBloodSugar", "getGender", "getMaxHeartRate", "getOldpeak", "()D", "getRestingBloodPressure", "getRestingEcg", "getSlope", "getThal", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "parcel", "Landroid/os/Parcel;", "flags", "app_debug"})
@kotlinx.parcelize.Parcelize
public final class HealthMetrics implements android.os.Parcelable {
    @com.google.gson.annotations.SerializedName(value = "age")
    private final int age = 0;
    @com.google.gson.annotations.SerializedName(value = "gender")
    private final int gender = 0;
    @com.google.gson.annotations.SerializedName(value = "chestPainType")
    private final int chestPainType = 0;
    @com.google.gson.annotations.SerializedName(value = "restingBloodPressure")
    private final int restingBloodPressure = 0;
    @com.google.gson.annotations.SerializedName(value = "cholesterol")
    private final int cholesterol = 0;
    @com.google.gson.annotations.SerializedName(value = "fastingBloodSugar")
    private final int fastingBloodSugar = 0;
    @com.google.gson.annotations.SerializedName(value = "restingEcg")
    private final int restingEcg = 0;
    @com.google.gson.annotations.SerializedName(value = "maxHeartRate")
    private final int maxHeartRate = 0;
    @com.google.gson.annotations.SerializedName(value = "exerciseInducedAngina")
    private final int exerciseInducedAngina = 0;
    @com.google.gson.annotations.SerializedName(value = "oldpeak")
    private final double oldpeak = 0.0;
    @com.google.gson.annotations.SerializedName(value = "slope")
    private final int slope = 0;
    @com.google.gson.annotations.SerializedName(value = "ca")
    private final int ca = 0;
    @com.google.gson.annotations.SerializedName(value = "thal")
    private final int thal = 0;
    
    public HealthMetrics(int age, int gender, int chestPainType, int restingBloodPressure, int cholesterol, int fastingBloodSugar, int restingEcg, int maxHeartRate, int exerciseInducedAngina, double oldpeak, int slope, int ca, int thal) {
        super();
    }
    
    public final int getAge() {
        return 0;
    }
    
    public final int getGender() {
        return 0;
    }
    
    public final int getChestPainType() {
        return 0;
    }
    
    public final int getRestingBloodPressure() {
        return 0;
    }
    
    public final int getCholesterol() {
        return 0;
    }
    
    public final int getFastingBloodSugar() {
        return 0;
    }
    
    public final int getRestingEcg() {
        return 0;
    }
    
    public final int getMaxHeartRate() {
        return 0;
    }
    
    public final int getExerciseInducedAngina() {
        return 0;
    }
    
    public final double getOldpeak() {
        return 0.0;
    }
    
    public final int getSlope() {
        return 0;
    }
    
    public final int getCa() {
        return 0;
    }
    
    public final int getThal() {
        return 0;
    }
    
    public final int component1() {
        return 0;
    }
    
    public final double component10() {
        return 0.0;
    }
    
    public final int component11() {
        return 0;
    }
    
    public final int component12() {
        return 0;
    }
    
    public final int component13() {
        return 0;
    }
    
    public final int component2() {
        return 0;
    }
    
    public final int component3() {
        return 0;
    }
    
    public final int component4() {
        return 0;
    }
    
    public final int component5() {
        return 0;
    }
    
    public final int component6() {
        return 0;
    }
    
    public final int component7() {
        return 0;
    }
    
    public final int component8() {
        return 0;
    }
    
    public final int component9() {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull
    public final com.worldheart.data.model.HealthMetrics copy(int age, int gender, int chestPainType, int restingBloodPressure, int cholesterol, int fastingBloodSugar, int restingEcg, int maxHeartRate, int exerciseInducedAngina, double oldpeak, int slope, int ca, int thal) {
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