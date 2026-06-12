# DiaCheck Android App - Quick Reference

## Project Structure
```
dibatic_check/
├── app/src/main/java/com/worldheart/
│   ├── ui/                    # Activities and Fragments
│   ├── data/                  # Models and Repositories
│   ├── ml/                    # Machine Learning components
│   └── utils/                 # Utility classes
├── app/src/main/res/          # Resources (layouts, drawables, etc.)
├── app/src/main/assets/       # ML model and static files
└── build.gradle.kts          # Build configuration
```

## Key Commands

### Build Commands
```bash
# Build debug version
./gradlew assembleDebug

# Build release version
./gradlew assembleRelease

# Build Android App Bundle
./gradlew bundleRelease

# Clean build
./gradlew clean build

# Run tests
./gradlew test

# Run instrumentation tests
./gradlew connectedAndroidTest
```

### Development Commands
```bash
# Install debug APK on device
./gradlew installDebug

# Run app on connected device
adb shell am start -n com.worldheart/.ui.splash.SplashActivity

# View logs
adb logcat | grep -i worldheart

# Clear app data
adb shell pm clear com.worldheart
```

## Architecture Components

### MVVM Pattern
- **Model**: Data classes (`HealthData`, `PredictionResponse`) and repositories (`HealthRepository`, `PredictionRepository`)
- **View**: Activities (`PredictionActivity`, `DashboardActivity`) and layout files
- **ViewModel**: State management (`PredictionViewModel`)

### Dependency Injection
- **Hilt**: For dependency injection
- **Modules**: NetworkModule, DatabaseModule, AppModule
- **Scopes**: @Singleton, @ActivityScoped, @FragmentScoped

### Navigation
- **Navigation Component**: Single Activity Architecture / Activities navigation
- **Intent**: Navigation between activities

## Key Classes

### Main Components
```kotlin
// Application class
@HiltAndroidApp
class WorldHeartApplication : Application()

// Main prediction class
@Singleton
class DiabetesPredictor @Inject constructor(
    private val context: Context
)

// Feature processing
@Singleton
class FeatureProcessor @Inject constructor()
```

### ViewViewModels
```kotlin
// Authentication
@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel()

// Prediction
@HiltViewModel
class PredictionViewModel @Inject constructor(
    private val diabetesPredictor: DiabetesPredictor,
    private val featureProcessor: FeatureProcessor,
    private val healthRepository: HealthRepository,
    private val predictionRepository: PredictionRepository
) : ViewModel()
```

## Data Models

### Health Data
```kotlin
data class HealthData(
    val id: Long = 0,
    val userId: String,
    val age: Int,
    val gender: Gender,
    val pregnancies: Int,
    val glucose: Int,
    val bloodPressure: Int,
    val skinThickness: Int,
    val insulin: Int,
    val bmi: Double,
    val diabetesPedigreeFunction: Double,
    val createdAt: Date = Date(),
    val synced: Boolean = false
)
```

### Prediction Response
```kotlin
data class PredictionResponse(
    val prediction: Prediction,
    val probability: Double,
    val riskLevel: RiskLevel,
    val confidence: Double,
    val recommendations: List<String>,
    val featureImportance: Map<String, Double>,
    val modelVersion: String,
    val processingTime: Long
)
```

## ML Model Features

### Input Features (8 total)
1. Pregnancies
2. Glucose
3. Blood Pressure
4. Skin Thickness
5. Insulin
6. BMI
7. Diabetes Pedigree Function
8. Age

### Output Classes
- **0**: Low risk / No Diabetes
- **1**: Diabetes / Elevated risk

### Risk Levels
- **Low**: < 40% probability
- **Medium**: 40-60% probability
- **High**: 60-80% probability
- **Critical**: > 80% probability

## UI Components

### Screens
1. **SplashActivity**: Initial loading screen
2. **LoginActivity**: User authentication
3. **SignupActivity**: New user registration
4. **DashboardActivity**: Main dashboard
5. **PredictionActivity**: Diabetes risk assessment
6. **ProfileActivity**: User profile management

### Key UI Elements
- **Medical Dashboard**: Role-based interface
- **Prediction Forms**: 8-parameter input
- **Results Display**: Risk level and recommendations
- **Charts**: Health metrics visualization
- **Navigation Drawer**: Role-based menu

## Configuration

### Local Properties
```properties
# API Configuration
API_BASE_URL="https://api.diacheck.com/"
ML_MODEL_PATH="src/main/assets/models/diabetes_model.tflite"
```

### Build Variants
- **Debug**: Development build with logging
- **Release**: Production build with optimization

### Dependencies
```kotlin
// Core dependencies
implementation("androidx.core:core-ktx:1.12.0")
implementation("androidx.appcompat:appcompat:1.6.1")
implementation("com.google.android.material:material:1.11.0")

// Architecture Components
implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0")
implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.7.0")

// ML and Data
implementation("org.tensorflow:tensorflow-lite:2.14.0")
implementation("com.github.PhilJay:MPAndroidChart:v3.1.0")

// Dependency Injection
implementation("com.google.dagger:hilt-android:2.48")
kapt("com.google.dagger:hilt-compiler:2.48")
```

## Testing

### Unit Tests
```kotlin
// ViewModel testing
@Test
fun `predict diabetes with valid data returns success`() {
    // Test implementation
}

// Repository testing
@Test
fun `save health data stores in database`() {
    // Test implementation
}
```

### UI Tests
```kotlin
// Espresso testing
@Test
fun `login with valid credentials navigates to dashboard`() {
    onView(withId(R.id.etEmail)).perform(typeText("test@example.com"))
    onView(withId(R.id.etPassword)).perform(typeText("password"))
    onView(withId(R.id.btnLogin)).perform(click())
    intended(hasComponent(DashboardActivity::class.java.name))
}
```

## Performance Tips

### Memory Management
- Use `ViewBinding` to avoid memory leaks
- Clear ML model resources in `onCleared()` (call `DiabetesPredictor.close()`)
- Use `Glide` for image loading with caching
- Implement proper lifecycle management

### Network Optimization
- Cache API responses with Retrofit
- Use `OkHttp` interceptors for logging
- Implement offline support with Room
- Use `WorkManager` for background sync

### UI Performance
- Use `RecyclerView` for large lists
- Implement `ViewHolder` pattern
- Use `ConstraintLayout` for complex layouts
- Enable hardware acceleration

## Security Best Practices

### Data Protection
- Encrypt sensitive data with Android Keystore
- Use HTTPS for all network requests
- Validate all user inputs
- Store tokens securely in EncryptedSharedPreferences

### Code Security
- Enable ProGuard/R8 obfuscation
- Remove debug code in release builds
- Use `@Keep` annotation for required classes

### Authentication
- Store tokens securely
- Implement automatic token refresh
- Use biometric authentication
- Implement proper session management

## Debugging

### Common Issues
1. **ML Model not found**: Check assets folder and path
2. **API connection failed**: Verify network and server status
3. **Build errors**: Check Gradle dependencies and versions
4. **Runtime crashes**: Check Logcat for stack traces

### Debugging Tools
- **Android Studio Debugger**: Set breakpoints and inspect variables
- **Logcat**: View application logs
- **Profiler**: Analyze memory and CPU usage
- **Network Profiler**: Monitor API calls

### Log Tags
```kotlin
// Use consistent log tags
private const val TAG = "DiabetesPredictor"
private const val TAG = "AuthViewModel"
private const val TAG = "PredictionActivity"
```

## Deployment

### Release Build
```bash
# Generate signed APK
./gradlew assembleRelease

# Generate Android App Bundle
./gradlew bundleRelease
```

### Google Play Store
1. Create release in Play Console
2. Upload AAB file
3. Fill store listing
4. Set pricing and distribution
5. Publish to production

### Support
- [Android Developer Guide](https://developer.android.com/guide)
- [Kotlin Documentation](https://kotlinlang.org/docs/)
- [TensorFlow Lite](https://www.tensorflow.org/lite)

---

For more detailed information, refer to the full documentation and setup guide.