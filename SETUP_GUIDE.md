# WorldHeart Android App Setup Guide

## Prerequisites

### Development Environment
- **Android Studio**: Arctic Fox (2020.3.1) or later
- **Android SDK**: API level 34
- **Java**: JDK 11 or later
- **Kotlin**: 1.9.0
- **Gradle**: 8.0

### System Requirements
- **Operating System**: Windows 10/11, macOS 10.14+, or Linux
- **RAM**: Minimum 8GB (16GB recommended)
- **Storage**: At least 10GB free space
- **Internet**: Required for dependency downloads

## Installation Steps

### 1. Clone the Repository
```bash
git clone https://github.com/your-username/WorldHeart-Android.git
cd WorldHeart-Android
```

### 2. Open in Android Studio
1. Launch Android Studio
2. Select "Open an Existing Project"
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
API_BASE_URL="https://api.worldheart.com/"
ML_MODEL_PATH="src/main/assets/models/heart_disease_model.tflite"

# Optional: Custom keystore for release builds
# KEYSTORE_PATH="/path/to/keystore.jks"
# KEYSTORE_PASSWORD="your_keystore_password"
# KEY_ALIAS="your_key_alias"
# KEY_PASSWORD="your_key_password"
```

### 5. Download ML Model
1. Download the TensorFlow Lite model file `heart_disease_model.tflite`
2. Create directory: `app/src/main/assets/models/`
3. Place the model file in the created directory

### 6. Build the Project
1. Click "Build" in the menu
2. Select "Make Project" or press `Ctrl+F9`
3. Wait for the build to complete successfully

## Configuration

### API Configuration
Update the API base URL in `local.properties`:
```properties
# For development
API_BASE_URL="https://dev-api.worldheart.com/"

# For production
API_BASE_URL="https://api.worldheart.com/"
```

### ML Model Configuration
The ML model configuration is handled automatically, but you can customize:
- Model path in `local.properties`
- Model parameters in `HeartDiseasePredictor.kt`

### Security Configuration
1. **Certificate Pinning**: Update certificates in `NetworkModule.kt`
2. **API Keys**: Add to `local.properties` for sensitive data
3. **ProGuard**: Configure in `proguard-rules.pro`

## Running the App

### 1. Create Virtual Device (Emulator)
1. Open AVD Manager in Android Studio
2. Click "Create Virtual Device"
3. Select a device (e.g., Pixel 6)
4. Download Android 13 (API 33) system image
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
./gradlew test --tests "com.worldheart.ExampleUnitTest"
```

### Instrumentation Tests
```bash
# Run all instrumentation tests
./gradlew connectedAndroidTest

# Run on specific device
./gradlew connectedAndroidTest -Pandroid.testInstrumentationRunnerArguments.class=com.worldheart.ExampleInstrumentedTest
```

### Code Coverage
```bash
# Generate coverage report
./gradlew jacocoTestReport

# View report at: app/build/reports/jacoco/test/html/index.html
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

### Custom Build Variants
```groovy
// In app/build.gradle.kts
buildTypes {
    create("staging") {
        initWith(getByName("debug"))
        applicationIdSuffix = ".staging"
        isDebuggable = true
    }
}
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

#### 4. API Connection Failed
- Check internet connection
- Verify API base URL
- Check SSL certificate

#### 5. Emulator Issues
```bash
# Reset emulator
adb emu kill
# Restart AVD Manager
```

### Performance Optimization

#### 1. Build Speed
```properties
# In gradle.properties
org.gradle.parallel=true
org.gradle.configureondemand=true
org.gradle.daemon=true
android.enableBuildCache=true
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

#### 3. Memory Usage
```groovy
// In gradle.properties
org.gradle.jvmargs=-Xmx4096m -XX:MaxPermSize=512m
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
- Material Design
- Git Integration

### Code Analysis
- Lint: Built-in Android Lint
- Detekt: Kotlin static analysis
- Ktlint: Kotlin code style

### Debugging
- Use Android Studio debugger
- Logcat for runtime logs
- Network profiler for API calls
- Memory profiler for memory usage

## Support

### Documentation
- [Android Developer Guide](https://developer.android.com/guide)
- [Kotlin Documentation](https://kotlinlang.org/docs/)
- [Material Design Guidelines](https://material.io/design/)

### Community
- Stack Overflow: android, kotlin tags
- Reddit: r/androiddev
- Kotlin Slack: #android channel

### Issue Reporting
1. Check existing issues
2. Provide detailed description
3. Include steps to reproduce
4. Add relevant logs
5. Specify environment details

## Security Considerations

### 1. API Security
- Use HTTPS for all API calls
- Implement certificate pinning
- Secure API keys in `local.properties`
- Use JWT tokens for authentication

### 2. Data Protection
- Encrypt sensitive data at rest
- Use Android Keystore for keys
- Implement secure storage
- Follow OWASP guidelines

### 3. Code Security
- Enable ProGuard/R8 obfuscation
- Remove debug code in release
- Validate all inputs
- Use parameterized queries

## Monitoring

### 1. Crash Reporting
- Configure Crashlytics
- Monitor crash rates
- Analyze crash patterns
- Fix critical issues

### 2. Performance Monitoring
- Track app startup time
- Monitor memory usage
- Analyze network performance
- Optimize battery usage

### 3. Analytics
- Track user engagement
- Monitor feature usage
- Analyze prediction accuracy
- Measure health outcomes

---

For additional support, please refer to the project documentation or contact the development team.