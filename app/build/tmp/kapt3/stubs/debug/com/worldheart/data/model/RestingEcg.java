package com.worldheart.data.model;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/worldheart/data/model/RestingEcg;", "", "(Ljava/lang/String;I)V", "NORMAL", "ST_T_ABNORMALITY", "LEFT_VENTRICULAR_HYPERTROPHY", "app_debug"})
public enum RestingEcg {
    @com.google.gson.annotations.SerializedName(value = "normal")
    /*public static final*/ NORMAL /* = new NORMAL() */,
    @com.google.gson.annotations.SerializedName(value = "st_t_abnormality")
    /*public static final*/ ST_T_ABNORMALITY /* = new ST_T_ABNORMALITY() */,
    @com.google.gson.annotations.SerializedName(value = "left_ventricular_hypertrophy")
    /*public static final*/ LEFT_VENTRICULAR_HYPERTROPHY /* = new LEFT_VENTRICULAR_HYPERTROPHY() */;
    
    RestingEcg() {
    }
    
    @org.jetbrains.annotations.NotNull
    public static kotlin.enums.EnumEntries<com.worldheart.data.model.RestingEcg> getEntries() {
        return null;
    }
}