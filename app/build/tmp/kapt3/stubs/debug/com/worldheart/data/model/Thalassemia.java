package com.worldheart.data.model;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/worldheart/data/model/Thalassemia;", "", "(Ljava/lang/String;I)V", "NORMAL", "FIXED_DEFECT", "REVERSABLE_DEFECT", "app_debug"})
public enum Thalassemia {
    @com.google.gson.annotations.SerializedName(value = "normal")
    /*public static final*/ NORMAL /* = new NORMAL() */,
    @com.google.gson.annotations.SerializedName(value = "fixed_defect")
    /*public static final*/ FIXED_DEFECT /* = new FIXED_DEFECT() */,
    @com.google.gson.annotations.SerializedName(value = "reversable_defect")
    /*public static final*/ REVERSABLE_DEFECT /* = new REVERSABLE_DEFECT() */;
    
    Thalassemia() {
    }
    
    @org.jetbrains.annotations.NotNull
    public static kotlin.enums.EnumEntries<com.worldheart.data.model.Thalassemia> getEntries() {
        return null;
    }
}