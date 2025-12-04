package com.worldheart.data.repository;

@javax.inject.Singleton
@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0019\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0007H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000bJ\u001f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0010J\u001b\u0010\u0011\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u0007H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000bJ\u0019\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005H\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0014R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019\u00a8\u0006\u0015"}, d2 = {"Lcom/worldheart/data/repository/HealthRepository;", "", "()V", "healthDataList", "", "Lcom/worldheart/data/model/HealthData;", "nextId", "", "deleteHealthData", "", "id", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllHealthData", "", "userId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHealthDataById", "saveHealthData", "healthData", "(Lcom/worldheart/data/model/HealthData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "app_debug"})
public final class HealthRepository {
    @org.jetbrains.annotations.NotNull
    private final java.util.List<com.worldheart.data.model.HealthData> healthDataList = null;
    private long nextId = 1L;
    
    @javax.inject.Inject
    public HealthRepository() {
        super();
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object saveHealthData(@org.jetbrains.annotations.NotNull
    com.worldheart.data.model.HealthData healthData, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super com.worldheart.data.model.HealthData> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object getHealthDataById(long id, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super com.worldheart.data.model.HealthData> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object getAllHealthData(@org.jetbrains.annotations.NotNull
    java.lang.String userId, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super java.util.List<com.worldheart.data.model.HealthData>> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable
    public final java.lang.Object deleteHealthData(long id, @org.jetbrains.annotations.NotNull
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}