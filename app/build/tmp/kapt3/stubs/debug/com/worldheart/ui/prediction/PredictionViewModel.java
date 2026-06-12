package com.worldheart.ui.prediction;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001%B\'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\u0006\u0010\u0018\u001a\u00020\u000fJ\b\u0010\u0019\u001a\u00020\u001aH\u0014J\u000e\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001dJ\u0006\u0010\u001e\u001a\u00020\u001aJ\u0006\u0010\u001f\u001a\u00020\u001aJ\u0006\u0010 \u001a\u00020\u001aJ\u000e\u0010!\u001a\u00020\u001a2\u0006\u0010\"\u001a\u00020#J\u0010\u0010$\u001a\u00020\u000f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\r0\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015\u00a8\u0006&"}, d2 = {"Lcom/worldheart/ui/prediction/PredictionViewModel;", "Landroidx/lifecycle/ViewModel;", "diabetesPredictor", "Lcom/worldheart/ml/DiabetesPredictor;", "featureProcessor", "Lcom/worldheart/ml/FeatureProcessor;", "healthRepository", "Lcom/worldheart/data/repository/HealthRepository;", "predictionRepository", "Lcom/worldheart/data/repository/PredictionRepository;", "(Lcom/worldheart/ml/DiabetesPredictor;Lcom/worldheart/ml/FeatureProcessor;Lcom/worldheart/data/repository/HealthRepository;Lcom/worldheart/data/repository/PredictionRepository;)V", "_predictionState", "Landroidx/lifecycle/MutableLiveData;", "Lcom/worldheart/ui/prediction/PredictionViewModel$PredictionState;", "_voiceAnnouncementEnabled", "", "currentPrediction", "Lcom/worldheart/data/model/PredictionResponse;", "predictionState", "Landroidx/lifecycle/LiveData;", "getPredictionState", "()Landroidx/lifecycle/LiveData;", "voiceAnnouncementEnabled", "getVoiceAnnouncementEnabled", "isVoiceAnnouncementEnabled", "onCleared", "", "predictDiabetes", "healthData", "Lcom/worldheart/data/model/HealthData;", "resetPredictionState", "savePredictionResult", "toggleVoiceAnnouncement", "updateGender", "gender", "", "validateHealthData", "PredictionState", "app_debug"})
@dagger.hilt.android.lifecycle.HiltViewModel
public final class PredictionViewModel extends androidx.lifecycle.ViewModel {
    @org.jetbrains.annotations.NotNull
    private final com.worldheart.ml.DiabetesPredictor diabetesPredictor = null;
    @org.jetbrains.annotations.NotNull
    private final com.worldheart.ml.FeatureProcessor featureProcessor = null;
    @org.jetbrains.annotations.NotNull
    private final com.worldheart.data.repository.HealthRepository healthRepository = null;
    @org.jetbrains.annotations.NotNull
    private final com.worldheart.data.repository.PredictionRepository predictionRepository = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.MutableLiveData<com.worldheart.ui.prediction.PredictionViewModel.PredictionState> _predictionState = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.LiveData<com.worldheart.ui.prediction.PredictionViewModel.PredictionState> predictionState = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.MutableLiveData<java.lang.Boolean> _voiceAnnouncementEnabled = null;
    @org.jetbrains.annotations.NotNull
    private final androidx.lifecycle.LiveData<java.lang.Boolean> voiceAnnouncementEnabled = null;
    @org.jetbrains.annotations.Nullable
    private com.worldheart.data.model.PredictionResponse currentPrediction;
    
    @javax.inject.Inject
    public PredictionViewModel(@org.jetbrains.annotations.NotNull
    com.worldheart.ml.DiabetesPredictor diabetesPredictor, @org.jetbrains.annotations.NotNull
    com.worldheart.ml.FeatureProcessor featureProcessor, @org.jetbrains.annotations.NotNull
    com.worldheart.data.repository.HealthRepository healthRepository, @org.jetbrains.annotations.NotNull
    com.worldheart.data.repository.PredictionRepository predictionRepository) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull
    public final androidx.lifecycle.LiveData<com.worldheart.ui.prediction.PredictionViewModel.PredictionState> getPredictionState() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull
    public final androidx.lifecycle.LiveData<java.lang.Boolean> getVoiceAnnouncementEnabled() {
        return null;
    }
    
    public final void predictDiabetes(@org.jetbrains.annotations.NotNull
    com.worldheart.data.model.HealthData healthData) {
    }
    
    public final void toggleVoiceAnnouncement() {
    }
    
    public final boolean isVoiceAnnouncementEnabled() {
        return false;
    }
    
    public final void savePredictionResult() {
    }
    
    private final boolean validateHealthData(com.worldheart.data.model.HealthData healthData) {
        return false;
    }
    
    public final void updateGender(@org.jetbrains.annotations.NotNull
    java.lang.String gender) {
    }
    
    public final void resetPredictionState() {
    }
    
    @java.lang.Override
    protected void onCleared() {
    }
    
    @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0004\u0003\u0004\u0005\u0006B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0004\u0007\b\t\n\u00a8\u0006\u000b"}, d2 = {"Lcom/worldheart/ui/prediction/PredictionViewModel$PredictionState;", "", "()V", "Error", "Idle", "Loading", "Success", "Lcom/worldheart/ui/prediction/PredictionViewModel$PredictionState$Error;", "Lcom/worldheart/ui/prediction/PredictionViewModel$PredictionState$Idle;", "Lcom/worldheart/ui/prediction/PredictionViewModel$PredictionState$Loading;", "Lcom/worldheart/ui/prediction/PredictionViewModel$PredictionState$Success;", "app_debug"})
    public static abstract class PredictionState {
        
        private PredictionState() {
            super();
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2 = {"Lcom/worldheart/ui/prediction/PredictionViewModel$PredictionState$Error;", "Lcom/worldheart/ui/prediction/PredictionViewModel$PredictionState;", "message", "", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_debug"})
        public static final class Error extends com.worldheart.ui.prediction.PredictionViewModel.PredictionState {
            @org.jetbrains.annotations.NotNull
            private final java.lang.String message = null;
            
            public Error(@org.jetbrains.annotations.NotNull
            java.lang.String message) {
            }
            
            @org.jetbrains.annotations.NotNull
            public final java.lang.String getMessage() {
                return null;
            }
            
            @org.jetbrains.annotations.NotNull
            public final java.lang.String component1() {
                return null;
            }
            
            @org.jetbrains.annotations.NotNull
            public final com.worldheart.ui.prediction.PredictionViewModel.PredictionState.Error copy(@org.jetbrains.annotations.NotNull
            java.lang.String message) {
                return null;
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
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/worldheart/ui/prediction/PredictionViewModel$PredictionState$Idle;", "Lcom/worldheart/ui/prediction/PredictionViewModel$PredictionState;", "()V", "app_debug"})
        public static final class Idle extends com.worldheart.ui.prediction.PredictionViewModel.PredictionState {
            @org.jetbrains.annotations.NotNull
            public static final com.worldheart.ui.prediction.PredictionViewModel.PredictionState.Idle INSTANCE = null;
            
            private Idle() {
            }
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/worldheart/ui/prediction/PredictionViewModel$PredictionState$Loading;", "Lcom/worldheart/ui/prediction/PredictionViewModel$PredictionState;", "()V", "app_debug"})
        public static final class Loading extends com.worldheart.ui.prediction.PredictionViewModel.PredictionState {
            @org.jetbrains.annotations.NotNull
            public static final com.worldheart.ui.prediction.PredictionViewModel.PredictionState.Loading INSTANCE = null;
            
            private Loading() {
            }
        }
        
        @kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0011"}, d2 = {"Lcom/worldheart/ui/prediction/PredictionViewModel$PredictionState$Success;", "Lcom/worldheart/ui/prediction/PredictionViewModel$PredictionState;", "response", "Lcom/worldheart/data/model/PredictionResponse;", "(Lcom/worldheart/data/model/PredictionResponse;)V", "getResponse", "()Lcom/worldheart/data/model/PredictionResponse;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "app_debug"})
        public static final class Success extends com.worldheart.ui.prediction.PredictionViewModel.PredictionState {
            @org.jetbrains.annotations.NotNull
            private final com.worldheart.data.model.PredictionResponse response = null;
            
            public Success(@org.jetbrains.annotations.NotNull
            com.worldheart.data.model.PredictionResponse response) {
            }
            
            @org.jetbrains.annotations.NotNull
            public final com.worldheart.data.model.PredictionResponse getResponse() {
                return null;
            }
            
            @org.jetbrains.annotations.NotNull
            public final com.worldheart.data.model.PredictionResponse component1() {
                return null;
            }
            
            @org.jetbrains.annotations.NotNull
            public final com.worldheart.ui.prediction.PredictionViewModel.PredictionState.Success copy(@org.jetbrains.annotations.NotNull
            com.worldheart.data.model.PredictionResponse response) {
                return null;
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
        }
    }
}