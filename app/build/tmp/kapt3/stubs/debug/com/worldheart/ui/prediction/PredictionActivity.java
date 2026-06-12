package com.worldheart.ui.prediction;

@dagger.hilt.android.AndroidEntryPoint
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0005\u00a2\u0006\u0002\u0010\u0003J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0015\u001a\u00020\u000fH\u0002J\u0012\u0010\u0016\u001a\u00020\u000f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0014J\b\u0010\u0019\u001a\u00020\u000fH\u0014J\u0010\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u000fH\u0002J\b\u0010 \u001a\u00020\u000fH\u0002J\b\u0010!\u001a\u00020\u000fH\u0002J\u0010\u0010\"\u001a\u00020\u000f2\u0006\u0010#\u001a\u00020$H\u0002J\u0010\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020\u001eH\u0002J\b\u0010\'\u001a\u00020\u001eH\u0002J4\u0010(\u001a\u00020\u001e2\u0006\u0010)\u001a\u00020$2\u0006\u0010*\u001a\u00020+2\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001e0-2\u0006\u0010.\u001a\u00020\u001cH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b\u00a8\u0006/"}, d2 = {"Lcom/worldheart/ui/prediction/PredictionActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "Landroid/speech/tts/TextToSpeech$OnInitListener;", "()V", "binding", "Lcom/worldheart/databinding/ActivityPredictionBinding;", "textToSpeech", "Landroid/speech/tts/TextToSpeech;", "viewModel", "Lcom/worldheart/ui/prediction/PredictionViewModel;", "getViewModel", "()Lcom/worldheart/ui/prediction/PredictionViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "announceResult", "", "response", "Lcom/worldheart/data/model/PredictionResponse;", "collectHealthData", "Lcom/worldheart/data/model/HealthData;", "displayPredictionResult", "initializeTextToSpeech", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onInit", "status", "", "onSupportNavigateUp", "", "performPrediction", "setupUI", "setupViewModel", "showError", "message", "", "showLoading", "show", "validateInputs", "validateIntField", "text", "layout", "Lcom/google/android/material/textfield/TextInputLayout;", "validator", "Lkotlin/Function1;", "errorRes", "app_debug"})
public final class PredictionActivity extends androidx.appcompat.app.AppCompatActivity implements android.speech.tts.TextToSpeech.OnInitListener {
    private com.worldheart.databinding.ActivityPredictionBinding binding;
    @org.jetbrains.annotations.NotNull
    private final kotlin.Lazy viewModel$delegate = null;
    @org.jetbrains.annotations.Nullable
    private android.speech.tts.TextToSpeech textToSpeech;
    
    public PredictionActivity() {
        super();
    }
    
    private final com.worldheart.ui.prediction.PredictionViewModel getViewModel() {
        return null;
    }
    
    @java.lang.Override
    protected void onCreate(@org.jetbrains.annotations.Nullable
    android.os.Bundle savedInstanceState) {
    }
    
    private final void setupUI() {
    }
    
    private final void setupViewModel() {
    }
    
    private final void performPrediction() {
    }
    
    private final boolean validateIntField(java.lang.String text, com.google.android.material.textfield.TextInputLayout layout, kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.Boolean> validator, int errorRes) {
        return false;
    }
    
    private final boolean validateInputs() {
        return false;
    }
    
    private final com.worldheart.data.model.HealthData collectHealthData() {
        return null;
    }
    
    private final void displayPredictionResult(com.worldheart.data.model.PredictionResponse response) {
    }
    
    private final void initializeTextToSpeech() {
    }
    
    @java.lang.Override
    public void onInit(int status) {
    }
    
    private final void announceResult(com.worldheart.data.model.PredictionResponse response) {
    }
    
    private final void showLoading(boolean show) {
    }
    
    private final void showError(java.lang.String message) {
    }
    
    @java.lang.Override
    protected void onDestroy() {
    }
    
    @java.lang.Override
    public boolean onSupportNavigateUp() {
        return false;
    }
}