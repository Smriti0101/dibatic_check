package com.worldheart.utils;

@kotlin.Metadata(mv = {1, 9, 0}, k = 2, xi = 48, d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u001a&\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007\u001a\u0012\u0010\b\u001a\u00020\t*\u00020\n2\u0006\u0010\u000b\u001a\u00020\t\u001a\n\u0010\f\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\r\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u000e\u001a\u00020\u000f*\u00020\n\u001a\n\u0010\u0010\u001a\u00020\u000f*\u00020\u0011\u001a\n\u0010\u0012\u001a\u00020\u000f*\u00020\u0011\u001a\n\u0010\u0013\u001a\u00020\u0001*\u00020\u0002\u001a:\u0010\u0014\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00112\b\b\u0002\u0010\u0003\u001a\u00020\t2\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007\u001a\u001c\u0010\u0018\u001a\u00020\u0001*\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00112\b\b\u0002\u0010\u0003\u001a\u00020\t\u001a\u001c\u0010\u0018\u001a\u00020\u0001*\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u00112\b\b\u0002\u0010\u0003\u001a\u00020\t\u001a\n\u0010\u001a\u001a\u00020\u000f*\u00020\t\u001a\n\u0010\u001b\u001a\u00020\u0011*\u00020\u001c\u001a\n\u0010\u001d\u001a\u00020\t*\u00020\u000f\u00a8\u0006\u001e"}, d2 = {"fadeIn", "", "Landroid/view/View;", "duration", "", "fadeOut", "onComplete", "Lkotlin/Function0;", "getColorCompat", "", "Landroid/content/Context;", "colorRes", "hide", "invisible", "isNetworkAvailable", "", "isValidEmail", "", "isValidPassword", "show", "showSnackbar", "message", "action", "actionListener", "showToast", "Landroidx/fragment/app/Fragment;", "toBoolean", "toFormattedString", "Ljava/util/Date;", "toInt", "app_debug"})
public final class ExtensionsKt {
    
    public static final void showToast(@org.jetbrains.annotations.NotNull
    android.content.Context $this$showToast, @org.jetbrains.annotations.NotNull
    java.lang.String message, int duration) {
    }
    
    public static final void showToast(@org.jetbrains.annotations.NotNull
    androidx.fragment.app.Fragment $this$showToast, @org.jetbrains.annotations.NotNull
    java.lang.String message, int duration) {
    }
    
    public static final void showSnackbar(@org.jetbrains.annotations.NotNull
    android.view.View $this$showSnackbar, @org.jetbrains.annotations.NotNull
    java.lang.String message, int duration, @org.jetbrains.annotations.Nullable
    java.lang.String action, @org.jetbrains.annotations.Nullable
    kotlin.jvm.functions.Function0<kotlin.Unit> actionListener) {
    }
    
    public static final void show(@org.jetbrains.annotations.NotNull
    android.view.View $this$show) {
    }
    
    public static final void hide(@org.jetbrains.annotations.NotNull
    android.view.View $this$hide) {
    }
    
    public static final void invisible(@org.jetbrains.annotations.NotNull
    android.view.View $this$invisible) {
    }
    
    public static final boolean isValidEmail(@org.jetbrains.annotations.NotNull
    java.lang.String $this$isValidEmail) {
        return false;
    }
    
    public static final boolean isValidPassword(@org.jetbrains.annotations.NotNull
    java.lang.String $this$isValidPassword) {
        return false;
    }
    
    public static final boolean toBoolean(int $this$toBoolean) {
        return false;
    }
    
    public static final int toInt(boolean $this$toInt) {
        return 0;
    }
    
    @org.jetbrains.annotations.NotNull
    public static final java.lang.String toFormattedString(@org.jetbrains.annotations.NotNull
    java.util.Date $this$toFormattedString) {
        return null;
    }
    
    public static final boolean isNetworkAvailable(@org.jetbrains.annotations.NotNull
    android.content.Context $this$isNetworkAvailable) {
        return false;
    }
    
    public static final int getColorCompat(@org.jetbrains.annotations.NotNull
    android.content.Context $this$getColorCompat, int colorRes) {
        return 0;
    }
    
    public static final void fadeIn(@org.jetbrains.annotations.NotNull
    android.view.View $this$fadeIn, long duration) {
    }
    
    public static final void fadeOut(@org.jetbrains.annotations.NotNull
    android.view.View $this$fadeOut, long duration, @org.jetbrains.annotations.Nullable
    kotlin.jvm.functions.Function0<kotlin.Unit> onComplete) {
    }
}