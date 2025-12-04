# WorldHeart Android App - Quick Reference

## Project Structure
```
WorldHeart-Android/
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
adb shell am start -n com.worldheart/.ui.auth.LoginActivity

# View logs
adb logcat -t WorldHeart

# Clear app data
adb shell pm clear com.worldheart
```

## Architecture Components

### MVVM Pattern
- **Model**: Data classes and repositories
- **View**: Activities and Fragments
- **ViewModel**: Business logic and state management

### Dependency Injection
- **Hilt**: For dependency injection
- **Modules**: NetworkModule, DatabaseModule, AppModule
- **Scopes**: @Singleton, @ActivityScoped, @FragmentScoped

### Navigation
- **Navigation Component**: Single Activity Architecture
- **NavController**: Navigation between destinations
- **Safe Args**: Type-safe navigation arguments

## Key Classes

### Main Components
```kotlin
// Application class
@HiltAndroidApp
class WorldHeartApplication : Application()

// Main prediction class
@Singleton
class HeartDiseasePredictor @Inject constructor(
    private val context: Context
)

// Feature processing
@Singleton
class FeatureProcessor @Inject constructor()
```

### ViewModels
```kotlin
// Authentication
@HiltViewModel
class AuthViewModel @Inject constructor(
    private val authRepository: AuthRepository
) : ViewModel()

// Prediction
@HiltViewModel
class PredictionViewModel @Inject constructor(
    private val heartDiseasePredictor: HeartDiseasePredictor,
    private val healthRepository: HealthRepository,
    private val predictionRepository: PredictionRepository
) : ViewModel()
```

## Data Models

### Health Data
```kotlin
data class HealthData(
    val userId: String,
    val age: Int,
    val gender: Gender,
    val chestPainType: ChestPainType,
    val restingBloodPressure: Int,
    val cholesterol: Int,
    val fastingBloodSugar: Boolean,
    val restingEcg: RestingEcg,
    val maxHeartRate: Int,
    val exerciseInducedAngina: Boolean,
    val oldpeak: Double,
    val slope: Slope,
    val ca: Int,
    val thal: Thalassemia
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

### Input Features (13 total)
1. Age (18-120)
2. Gender (0=Female, 1=Male)
3. Chest Pain Type (0-3)
4. Resting Blood Pressure (70-250)
5. Cholesterol (100-600)
6. Fasting Blood Sugar (0/1)
7. Resting ECG (0-2)
8. Max Heart Rate (60-220)
9. Exercise Induced Angina (0/1)
10. Oldpeak (0.0-10.0)
11. Slope (0-2)
12. CA - Major Vessels (0-4)
13. Thalassemia (0-2)

### Output Classes
- **0**: No Heart Disease
- **1**: Heart Disease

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
5. **PredictionActivity**: Heart disease prediction
6. **ProfileActivity**: User profile management

### Key UI Elements
- **Medical Dashboard**: Role-based interface
- **Prediction Forms**: 13-parameter input
- **Results Display**: Risk level and recommendations
- **Charts**: Health metrics visualization
- **Navigation Drawer**: Role-based menu

## Configuration

### Local Properties
```properties
# API Configuration
API_BASE_URL="https://api.worldheart.com/"
ML_MODEL_PATH="src/main/assets/models/heart_disease_model.tflite"
```

### Build Variants
- **Debug**: Development build with logging
- **Release**: Production build with optimization
- **Staging**: Testing build with staging API

### Dependencies
```kotlin
// Core dependencies
implementation("androidx.core:core-ktx:1.12.0")
implementation("androidx.appcompat:appcompat:1.6.1")
implementation("com.google.android.material:material:1.11.0")

// Architecture Components
implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0")
implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.7.0")
implementation("androidx.navigation:navigation-fragment-ktx:2.7.7")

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
fun `predict heart disease with valid data returns success`() {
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
- Clear ML model resources in `onCleared()`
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
- Implement certificate pinning
- Validate all user inputs

### Code Security
- Enable ProGuard/R8 obfuscation
- Remove debug code in release builds
- Use `@Keep` annotation for required classes
- Implement root detection

### Authentication
- Store tokens securely in SharedPreferences
- Implement automatic token refresh
- Use biometric authentication
- Implement proper session management

## Debugging

### Common Issues
1. **ML Model not found**: Check assets folder and path
2. **API connection failed**: Verify network and certificates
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
private const val TAG = "HeartDiseasePredictor"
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

# Upload to Google Play
# Use Google Play Console or API
```

### Google Play Store
1. Create release in Play Console
2. Upload AAB file
3. Fill store listing
4. Set pricing and distribution
5. Publish to production

### Enterprise Distribution
1. Build signed APK
2. Host on internal server
3. Distribute via MDM
4. Install on devices

## Support

### Documentation
- [Android Developer Guide](https://developer.android.com/guide)
- [Kotlin Documentation](https://kotlinlang.org/docs/)
- [TensorFlow Lite](https://www.tensorflow.org/lite)
- [Material Design](https://material.io/design/)

### Community
- Stack Overflow: android, kotlin, tensorflow-lite tags
- Reddit: r/androiddev
- GitHub: Issues and discussions
- Kotlin Slack: #android channel

### Issue Reporting
1. Check existing issues
2. Provide detailed description
3. Include steps to reproduce
4. Add relevant logs
5. Specify environment details

---

For more detailed information, refer to the full documentation and setup guide.