# DiaCheck Android App Setup Guide

## Prerequisites

### Development Environment
- **Android Studio**: Hedgehog or later
- **Android SDK**: API level 34
- **Java**: JDK 17
- **Kotlin**: 1.9.0
- **Gradle**: 8.0+

### System Requirements
- **Operating System**: Windows 10/11, macOS 10.14+, or Linux (Arch Linux, Ubuntu, etc.)
- **RAM**: Minimum 8GB (16GB recommended)
- **Storage**: At least 10GB free space
- **Internet**: Required for dependency downloads

## Installation Steps

### 1. Clone the Repository
```bash
git clone https://github.com/your-username/dibatic_check.git
cd dibatic_check
```

### 2. Open in Android Studio
1. Launch Android Studio
2. Select "Open"
3. Navigate to the cloned repository
4. Click "OK" to open the project

### 3. Sync Project with Gradle
1. Android Studio will automatically start syncing
2. If not, click "Sync Now" in the notification bar
3. Wait for all dependencies to download

### 4. Configure Local Properties
Create `local.properties` file in the project root:
```properties
# API Configuration
API_BASE_URL="https://api.diacheck.com/"
ML_MODEL_PATH="src/main/assets/models/diabetes_model.tflite"

# Optional: Custom keystore for release builds
# KEYSTORE_PATH="/path/to/keystore.jks"
# KEYSTORE_PASSWORD="your_keystore_password"
# KEY_ALIAS="your_key_alias"
# KEY_PASSWORD="your_key_password"
```

### 5. Configure ML Model
1. Place your TensorFlow Lite model file `diabetes_model.tflite` in `app/src/main/assets/models/`
2. If the model is not found, the app automatically falls back to a built-in heuristic prediction model.

### 6. Build the Project
1. Click "Build" in the menu
2. Select "Make Project" or press `Ctrl+F9`
3. Wait for the build to complete successfully

## Configuration

### API Configuration
Update the API base URL in `local.properties`:
```properties
# For development
API_BASE_URL="https://dev-api.diacheck.com/"

# For production
API_BASE_URL="https://api.diacheck.com/"
```

### ML Model Configuration
The ML model configuration is handled automatically, but you can customize:
- Model path in `local.properties`
- Model features and heuristics in `DiabetesPredictor.kt`

### Security Configuration
1. **Certificate Pinning**: Update certificates in `NetworkModule.kt`
2. **API Keys**: Add to `local.properties` for sensitive data
3. **ProGuard**: Configure in `proguard-rules.pro`

## Running the App

### 1. Create Virtual Device (Emulator)
1. Open Device Manager in Android Studio
2. Click "Create Virtual Device"
3. Select a device (e.g., Pixel 6)
4. Download Android 14 (API 34) system image
5. Complete the setup

### 2. Run on Emulator
1. Select the virtual device from the device dropdown
2. Click "Run" button or press `Shift+F10`
3. Wait for the app to install and launch

### 3. Run on Physical Device
1. Enable Developer Options on your device
2. Enable USB Debugging
3. Connect device via USB
4. Select device from the device dropdown
5. Click "Run" button

## Development Setup

### Code Style Configuration
1. Import code style: `File → Settings → Editor → Code Style → Kotlin`
2. Set tab size to 4 spaces
3. Enable auto-formatting on save

### Git Configuration
```bash
git config user.name "Your Name"
git config user.email "your.email@example.com"
```

### Branch Strategy
- `main`: Production-ready code
- `develop`: Integration branch
- `feature/*`: New features
- `bugfix/*`: Bug fixes

## Testing

### Unit Tests
```bash
# Run all unit tests
./gradlew test

# Run specific test class
./gradlew test --tests "com.worldheart.data.repository.HealthRepositoryTest"
```

### Instrumentation Tests
```bash
# Run all instrumentation tests
./gradlew connectedAndroidTest
```

## Build Variants

### Debug Build
```bash
# Build debug APK
./gradlew assembleDebug

# Install debug APK
./gradlew installDebug
```

### Release Build
```bash
# Build release APK
./gradlew assembleRelease

# Build release AAB (Android App Bundle)
./gradlew bundleRelease
```

## Deployment

### Google Play Store
1. Build release AAB: `./gradlew bundleRelease`
2. Sign the AAB with your keystore
3. Upload to Google Play Console
4. Configure store listing and pricing
5. Publish to production

### Enterprise Distribution
1. Build signed APK: `./gradlew assembleRelease`
2. Distribute through MDM solution
3. Or host on internal server

## Troubleshooting

### Common Issues

#### 1. Gradle Sync Failed
```bash
# Clear Gradle cache
./gradlew cleanBuildCache

# Sync again
./gradlew sync
```

#### 2. Build Failed
```bash
# Clean and rebuild
./gradlew clean
./gradlew build
```

#### 3. ML Model Not Found
- Verify model file exists in `assets/models/`
- Check file permissions
- Verify path in `local.properties`
- Note: It will fall back to local heuristics if not present.

#### 4. API Connection Failed
- Check internet connection
- Verify API base URL

#### 5. Emulator Issues
```bash
# Reset emulator
adb emu kill
```

### Performance Optimization

#### 1. Build Speed
```properties
# In gradle.properties
org.gradle.parallel=true
org.gradle.configureondemand=true
org.gradle.daemon=true
```

#### 2. App Size
```groovy
// In app/build.gradle.kts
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

## Development Workflow

### 1. Feature Development
1. Create feature branch: `git checkout -b feature/new-feature`
2. Implement feature
3. Write tests
4. Run code analysis
5. Create pull request

### 2. Code Review Process
1. All code must be reviewed
2. Follow coding standards
3. Ensure tests pass
4. Update documentation

### 3. Release Process
1. Update version numbers
2. Create release branch
3. Test thoroughly
4. Merge to main
5. Tag release
6. Deploy to production

## IDE Configuration

### Android Studio Plugins
- Kotlin
- Hilt
- Navigation Component
- Git Integration

### Code Analysis
- Lint: Built-in Android Lint
- Detekt: Kotlin static analysis

### Debugging
- Use Android Studio debugger
- Logcat for runtime logs
- Network profiler for API calls
- Memory profiler for memory usage

## Support
- [Android Developer Guide](https://developer.android.com/guide)
- [Kotlin Documentation](https://kotlinlang.org/docs/)
- [TensorFlow Lite](https://www.tensorflow.org/lite)

---

For additional support, please refer to the project documentation or contact the development team.