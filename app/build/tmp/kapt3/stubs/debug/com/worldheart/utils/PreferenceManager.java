package com.worldheart.utils;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u000f\u001a\u00020\u0010J\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004J\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004J\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014J\u000e\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0019J\u0006\u0010\u001a\u001a\u00020\u0019J\u0006\u0010\u001b\u001a\u00020\u0019J\u0006\u0010\u001c\u001a\u00020\u0019J\u000e\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u0004J\u000e\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u0004J\u000e\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u0014J\u000e\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u0019J\u000e\u0010$\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u0019J\u000e\u0010%\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u0019R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.\u00a2\u0006\u0002\n\u0000\u00a8\u0006&"}, d2 = {"Lcom/worldheart/utils/PreferenceManager;", "", "()V", "KEY_AUTH_TOKEN", "", "KEY_DARK_MODE", "KEY_FIRST_LAUNCH", "KEY_REFRESH_TOKEN", "KEY_USER", "KEY_VOICE_ANNOUNCEMENT", "PREF_NAME", "gson", "Lcom/google/gson/Gson;", "sharedPreferences", "Landroid/content/SharedPreferences;", "clearUserData", "", "getAuthToken", "getRefreshToken", "getUser", "Lcom/worldheart/data/model/User;", "initialize", "context", "Landroid/content/Context;", "isDarkModeEnabled", "", "isFirstLaunch", "isLoggedIn", "isVoiceAnnouncementEnabled", "saveAuthToken", "token", "saveRefreshToken", "saveUser", "user", "setDarkModeEnabled", "enabled", "setFirstLaunch", "setVoiceAnnouncementEnabled", "app_debug"})
public final class PreferenceManager {
    @org.jetbrains.annotations.NotNull
    private static final java.lang.String PREF_NAME = "WorldHeartPrefs";
    @org.jetbrains.annotations.NotNull
    private static final java.lang.String KEY_USER = "user";
    @org.jetbrains.annotations.NotNull
    private static final java.lang.String KEY_AUTH_TOKEN = "auth_token";
    @org.jetbrains.annotations.NotNull
    private static final java.lang.String KEY_REFRESH_TOKEN = "refresh_token";
    @org.jetbrains.annotations.NotNull
    private static final java.lang.String KEY_FIRST_LAUNCH = "first_launch";
    @org.jetbrains.annotations.NotNull
    private static final java.lang.String KEY_VOICE_ANNOUNCEMENT = "voice_announcement";
    @org.jetbrains.annotations.NotNull
    private static final java.lang.String KEY_DARK_MODE = "dark_mode";
    private static android.content.SharedPreferences sharedPreferences;
    @org.jetbrains.annotations.NotNull
    private static final com.google.gson.Gson gson = null;
    @org.jetbrains.annotations.NotNull
    public static final com.worldheart.utils.PreferenceManager INSTANCE = null;
    
    private PreferenceManager() {
        super();
    }
    
    public final void initialize(@org.jetbrains.annotations.NotNull
    android.content.Context context) {
    }
    
    public final void saveUser(@org.jetbrains.annotations.NotNull
    com.worldheart.data.model.User user) {
    }
    
    @org.jetbrains.annotations.Nullable
    public final com.worldheart.data.model.User getUser() {
        return null;
    }
    
    public final void saveAuthToken(@org.jetbrains.annotations.NotNull
    java.lang.String token) {
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.String getAuthToken() {
        return null;
    }
    
    public final void saveRefreshToken(@org.jetbrains.annotations.NotNull
    java.lang.String token) {
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.String getRefreshToken() {
        return null;
    }
    
    public final boolean isLoggedIn() {
        return false;
    }
    
    public final void clearUserData() {
    }
    
    public final void setFirstLaunch(boolean isFirstLaunch) {
    }
    
    public final boolean isFirstLaunch() {
        return false;
    }
    
    public final void setVoiceAnnouncementEnabled(boolean enabled) {
    }
    
    public final boolean isVoiceAnnouncementEnabled() {
        return false;
    }
    
    public final void setDarkModeEnabled(boolean enabled) {
    }
    
    public final boolean isDarkModeEnabled() {
        return false;
    }
}