package com.worldheart.data.model;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/worldheart/data/model/ChestPainType;", "", "(Ljava/lang/String;I)V", "TYPICAL_ANGINA", "ATYPICAL_ANGINA", "NON_ANGINAL_PAIN", "ASYMPTOMATIC", "app_debug"})
public enum ChestPainType {
    @com.google.gson.annotations.SerializedName(value = "typical_angina")
    /*public static final*/ TYPICAL_ANGINA /* = new TYPICAL_ANGINA() */,
    @com.google.gson.annotations.SerializedName(value = "atypical_angina")
    /*public static final*/ ATYPICAL_ANGINA /* = new ATYPICAL_ANGINA() */,
    @com.google.gson.annotations.SerializedName(value = "non_anginal_pain")
    /*public static final*/ NON_ANGINAL_PAIN /* = new NON_ANGINAL_PAIN() */,
    @com.google.gson.annotations.SerializedName(value = "asymptomatic")
    /*public static final*/ ASYMPTOMATIC /* = new ASYMPTOMATIC() */;
    
    ChestPainType() {
    }
    
    @org.jetbrains.annotations.NotNull
    public static kotlin.enums.EnumEntries<com.worldheart.data.model.ChestPainType> getEntries() {
        return null;
    }
}