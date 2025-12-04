package com.worldheart.data.model;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/worldheart/data/model/Gender;", "", "(Ljava/lang/String;I)V", "MALE", "FEMALE", "OTHER", "app_debug"})
public enum Gender {
    @com.google.gson.annotations.SerializedName(value = "male")
    /*public static final*/ MALE /* = new MALE() */,
    @com.google.gson.annotations.SerializedName(value = "female")
    /*public static final*/ FEMALE /* = new FEMALE() */,
    @com.google.gson.annotations.SerializedName(value = "other")
    /*public static final*/ OTHER /* = new OTHER() */;
    
    Gender() {
    }
    
    @org.jetbrains.annotations.NotNull
    public static kotlin.enums.EnumEntries<com.worldheart.data.model.Gender> getEntries() {
        return null;
    }
}