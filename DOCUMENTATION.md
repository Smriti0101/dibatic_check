# DiaCheck Android App Documentation

## Table of Contents
1. [Introduction](#introduction)
2. [Architecture Overview](#architecture-overview)
3. [Core Features](#core-features)
4. [Technical Implementation](#technical-implementation)
5. [Machine Learning Integration](#machine-learning-integration)
6. [Security Implementation](#security-implementation)
7. [UI/UX Design](#uiux-design)
8. [Testing Strategy](#testing-strategy)
9. [Performance Optimization](#performance-optimization)
10. [Deployment Guide](#deployment-guide)
11. [Maintenance](#maintenance)
12. [Future Enhancements](#future-enhancements)

## Introduction

DiaCheck is a comprehensive Android application that leverages machine learning to provide diabetes risk prediction. The app combines modern Android development practices with advanced AI algorithms to deliver accurate, real-time health assessments.

### Key Objectives
- Provide accessible diabetes risk assessment
- Enable early detection of elevated diabetes risk
- Support both patients and healthcare professionals
- Ensure data privacy and security
- Deliver exceptional user experience

### Target Audience
- **Patients**: Individuals seeking health monitoring and risk insights
- **Healthcare Employees**: Medical professionals using the platform to view patient trends
- **Administrators**: System administrators managing the platform

## Architecture Overview

### MVVM Architecture Pattern
The app follows the Model-View-ViewModel (MVVM) architecture pattern, ensuring:
- **Separation of Concerns**: Clear separation between UI and business logic
- **Testability**: Easy unit testing of ViewModels
- **Maintainability**: Modular and scalable codebase
- **Data Binding**: Automatic UI updates based on data changes

### Layer Structure
```
Presentation Layer (UI)
├── Activities
├── Fragments
├── ViewModels
├── Adapters
└── Custom Views

Domain Layer (Business Logic)
├── Use Cases
├── Models
├── Repositories
└── Services

Data Layer
├── Local Database (Room)
├── Remote API (Retrofit)
├── ML Models (TensorFlow Lite)
└── Shared Preferences
```

### Dependency Injection
Using Hilt for dependency injection provides:
- **Automatic Dependency Management**: Reduced boilerplate code
- **Scoping**: Proper lifecycle management
- **Testing**: Easy mocking and testing
- **Modularity**: Decoupled components

## Core Features

### 1. User Authentication
- **Secure Login**: JWT-based authentication
- **Role Management**: Patient, Employee, Admin roles
- **Session Management**: Automatic token refresh
- **Biometric Support**: Fingerprint/Face unlock

### 2. Diabetes Risk Prediction
- **ML-Powered Analysis**: On-device inference
- **Real-time Processing**: Fast local prediction using TensorFlow Lite
- **Risk Classification**: Low, Medium, High, Critical
- **Personalized Recommendations**: Based on input risk factors

### 3. Health Data Management
- **Comprehensive Forms**: 8 key health measurements
- **Data Validation**: Client-side input validation and sanitization
- **Historical Records**: Past predictions and trend analytics
- **Data Export**: PDF reports for healthcare providers

### 4. Dashboard Interface
- **Role-Based Views**: Tailored dashboards for patients and staff
- **Interactive Charts**: Trend visualization using MPAndroidChart
- **Quick Actions**: Easy access to prediction tests and records
- **Voice Announcements**: Audio feedback for accessibility

### 5. Advanced Features
- **Offline Support**: Room database persistence and synchronization
- **Push Notifications**: Health reminders and alerts
- **Dark Mode**: System-aware theme switching
- **Multi-language Support**: Internationalization ready

## Technical Implementation

### Technology Stack

#### Frontend
- **Language**: Kotlin 1.9.0
- **Framework**: Android SDK 34
- **Architecture**: MVVM with Android Architecture Components
- **UI**: Material Design 3 with custom medical theme

#### Backend Integration
- **API**: RESTful services with Retrofit
- **Authentication**: JWT tokens with refresh mechanism
- **Data**: Room Database for local storage
- **Sync**: WorkManager for background sync

#### Machine Learning
- **Framework**: TensorFlow Lite 2.14.0
- **Model**: Custom diabetes prediction model based on the Pima Indians dataset
- **Optimization**: GPU acceleration and quantization
- **Accuracy**: High prediction accuracy on benchmark test sets

### Key Components

#### 1. DiabetesPredictor
```kotlin
@Singleton
class DiabetesPredictor @Inject constructor(
    private val context: Context
) {
    fun predict(healthMetrics: HealthMetrics): PredictionResponse
    fun close()
}
```

#### 2. FeatureProcessor
```kotlin
@Singleton
class FeatureProcessor @Inject constructor() {
    fun processHealthData(healthData: HealthData): HealthMetrics
    fun validateInputs(healthData: HealthData): ValidationResult
    fun normalizeFeatures(metrics: HealthMetrics): FloatArray
}
```

#### 3. PredictionViewModel
```kotlin
@HiltViewModel
class PredictionViewModel @Inject constructor(
    private val diabetesPredictor: DiabetesPredictor,
    private val featureProcessor: FeatureProcessor,
    private val healthRepository: HealthRepository,
    private val predictionRepository: PredictionRepository
) : ViewModel() {
    fun predictDiabetes(healthData: HealthData)
    fun toggleVoiceAnnouncement()
    fun savePredictionResult()
}
```

## Machine Learning Integration

### Model Architecture
- **Input Layer**: 8 features (health parameters)
- **Hidden Layers**: Fully connected layers with ReLU activation
- **Output Layer**: 2 classes (Diabetes/No Diabetes)
- **Activation**: Softmax/Sigmoid for probability distribution

### Feature Engineering
1. **Pregnancies**: Scaled relative to maximum normal range (0-20)
2. **Glucose**: Scaled relative to plasma glucose concentration (0-250 mg/dL)
3. **Blood Pressure**: Diastolic blood pressure scaled (0-200 mm Hg)
4. **Skin Thickness**: Triceps skin fold thickness normalized (0-120 mm)
5. **Insulin**: 2-Hour serum insulin normalized (0-900 μU/mL)
6. **BMI**: Body mass index scaled (10.0-70.0)
7. **Diabetes Pedigree Function**: Risk score based on family history (0.0-3.0)
8. **Age**: User age scaled relative to maximum range (18-120 years)

### Model Optimization
- **Quantization**: INT8 quantization for reduced binary size
- **GPU Acceleration**: TensorFlow Lite GPU delegate support
- **Fallback Heuristics**: Automatic local fallback if the model is missing

### Prediction Pipeline
1. **Data Collection**: User input through validation-protected forms
2. **Preprocessing**: Feature scaling and normalization in `FeatureProcessor`
3. **Inference**: TensorFlow Lite model prediction in `DiabetesPredictor`
4. **Post-processing**: Risk level classification based on output probabilities
5. **Recommendations**: Generate personalized medical suggestions

## Security Implementation

### Data Protection
- **Encryption at Rest**: AES-256 encryption using AndroidX Security Crypto
- **Encryption in Transit**: TLS 1.3 for API network calls
- **Secure Storage**: EncryptedSharedPreferences for tokens and user sessions
- **Data Anonymization**: Removal of PII from analytics logs

### Authentication & Authorization
- **JWT Tokens**: Stateless authentication with automatic refresh
- **Role-Based Access**: Specialized capabilities for Patients vs Employees
- **Biometric Authentication**: BiometricPrompt API integration for secure unlocking

### Network Security
- **Secure API Communication**: Trust manager validation
- **Input Validation**: Strict client-side sanitization

### Code Security
- **ProGuard/R8**: Obfuscation and code minification enabled for release builds
- **Secure Coding**: Prevention of SQL injection via Room compiled queries

## UI/UX Design

### Design Principles
- **Medical Aesthetic**: Professional healthcare design
- **Accessibility First**: WCAG 2.1 AA compliance (voice assistance, contrast)
- **Mobile-First**: Optimized for various screen sizes
- **Dark Mode Support**: System-aware theme switching

### Color Palette
- **Primary**: Deep teal and wellness greens - representing health and trust
- **Background**: Soft clean whites and light washes
- **Text**: High contrast charcoal and grays for readability

### Typography
- Modern typography using system fonts optimized for readability and clean data presentation.

### Layout Principles
- **Grid System**: 8dp grid for consistent spacing
- **Card-Based Design**: Group related metrics together
- **Progressive Disclosure**: Show advanced stats only when requested

### Navigation
- **Bottom Navigation**: Fast access to Dashboard, Predictions, and History
- **Consistent Back Navigation**: Standard back stack handling

## Testing Strategy

### Unit Testing
- **ViewModel Testing**: State validation and flow tests
- **Repository Testing**: Mock repositories (e.g. `HealthRepositoryTest`) using Mockito
- **Utility Testing**: Validation rules and math helpers

### Integration Testing
- **Database Testing**: Room memory database operations
- **ML Model Testing**: Prediction accuracy and fallback checks
- **Navigation Testing**: UI controller stack checks

### UI Testing
- **Espresso Testing**: Component rendering and form input tests
- **Accessibility Testing**: TalkBack readability checks

### Test Automation
- **CI/CD Readiness**: Code quality checks (`./gradlew lint test`)
- **Coverage**: Focus on model fallback and data layers

## Performance Optimization

### App Startup Optimization
- **Lazy Initialization**: Load components only when requested
- **Room Flow**: Asynchronous query rendering
- **Splash Screen**: Brand splash during Hilt dependency setup

### Memory Optimization
- **Image Optimization**: Glide implementation for efficient rendering
- **Resource Releasing**: Release model interpreter resources in `onCleared()`

### Network Optimization
- **Offline Caching**: Room DB serves as single source of truth (Offline-First)
- **Background Syncing**: WorkManager handles batch uploads of pending local entries

## Deployment Guide

### Pre-Deployment Checklist
- [ ] All unit and integration tests passing
- [ ] Code quality check completed
- [ ] Security configurations verified
- [ ] TFLite fallback test verified
- [ ] Documentation updated

### Build Configuration
```kotlin
buildTypes {
    release {
        isMinifyEnabled = true
        isShrinkResources = true
        proguardFiles(
            getDefaultProguardFile("proguard-android-optimize.txt"),
            "proguard-rules.pro"
        )
    }
}
```

### Configuration
`local.properties` needs:
```properties
API_BASE_URL="https://api.diacheck.com/"
ML_MODEL_PATH="src/main/assets/models/diabetes_model.tflite"
```

## Maintenance

### Regular Tasks
- **Dependency Updates**: Keep libraries current
- **Model Re-training**: Update the TFLite model when new data is available
- **Performance monitoring**: Track local inference latency

### Monitoring
- **Crash Reporting**: Custom CrashReportingHelper logs key errors
- **Analytics**: Custom AnalyticsHelper logs screen views and interaction events

## Future Enhancements
- **Wear OS Companion**: Real-time glucose trend tracking
- **Google Health Connect**: Sync stats automatically
- **AI Health Assistant**: Natural language chatbot for lifestyle tips

## Conclusion

DiaCheck represents a significant advancement in mobile health technology, combining cutting-edge machine learning with intuitive user experience design. The comprehensive architecture ensures scalability, security, and maintainability while delivering accurate diabetes risk predictions.

The modular design allows for easy extension and customization, making it suitable for various healthcare scenarios. With proper implementation and maintenance, DiaCheck can significantly impact diabetes risk prevention and early detection.

---

For technical support or questions, please refer to the project documentation or contact the development team.