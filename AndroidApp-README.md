# DiaCheck Android App

## Overview

The DiaCheck Android App is a comprehensive diabetes risk assessment platform that brings the power of machine learning to mobile devices. Built with modern Android development practices, it provides users with instant diabetes risk assessment using advanced AI algorithms.

## Features

### Core Functionality
- **Diabetes Risk Assessment**: ML-powered risk assessment using TensorFlow Lite
- **User Authentication**: Secure login/signup with JWT token-based authentication
- **Dual Panel System**: Separate interfaces for Patients and Healthcare Employees
- **Real-time Data Visualization**: Interactive charts showing health metrics (glucose, BMI, etc.)
- **Voice Announcements**: Audio feedback using Android's Text-To-Speech API
- **Risk Classification**: Low/Medium/High/Critical risk categories with detailed explanations

### Technical Features
- **Modern Architecture**: MVVM pattern with Android Architecture Components
- **Machine Learning**: TensorFlow Lite integration for on-device predictions
- **Security**: Encrypted data storage and secure API communications
- **Offline Support**: Local data caching and synchronization
- **Responsive Design**: Optimized for various screen sizes and orientations

## Technology Stack

### Frontend
- **Language**: Kotlin 1.9.0
- **Framework**: Android SDK 34
- **Architecture**: MVVM with Android Architecture Components
- **UI**: Material Design 3 with custom healthcare theme
- **Navigation**: Navigation Component
- **Data Binding**: View Binding

### Backend Integration
- **API**: RESTful services with Retrofit
- **Authentication**: JWT tokens with refresh mechanism
- **Data**: Room Database for local storage
- **ML Models**: TensorFlow Lite for on-device inference

### Machine Learning
- **Algorithms**: Artificial Neural Network / Classifier
- **Framework**: TensorFlow Lite
- **Preprocessing**: Feature scaling and normalization
- **Accuracy**: High prediction accuracy on standard benchmark datasets

## Project Structure

```
dibatic_check/
├── app/
│   ├── src/main/java/com/worldheart/
│   │   ├── ui/
│   │   │   ├── auth/
│   │   │   │   ├── LoginActivity.kt
│   │   │   │   ├── SignupActivity.kt
│   │   │   │   └── AuthViewModel.kt
│   │   │   ├── dashboard/
│   │   │   │   ├── DashboardActivity.kt
│   │   │   │   └── DashboardViewModel.kt
│   │   │   ├── prediction/
│   │   │   │   ├── PredictionActivity.kt
│   │   │   │   └── PredictionViewModel.kt
│   │   │   ├── profile/
│   │   │   │   └── ProfileActivity.kt
│   │   │   └── history/
│   │   │       ├── HealthHistoryActivity.kt
│   │   │       ├── HealthHistoryAdapter.kt
│   │   │       └── HealthHistoryViewModel.kt
│   │   ├── data/
│   │   │   ├── model/
│   │   │   │   ├── User.kt
│   │   │   │   ├── HealthData.kt (HealthMetrics)
│   │   │   │   └── PredictionResult.kt (PredictionResponse)
│   │   │   ├── repository/
│   │   │   │   ├── AuthRepository.kt
│   │   │   │   ├── HealthRepository.kt
│   │   │   │   ├── HealthInsightsRepository.kt
│   │   │   │   └── PredictionRepository.kt
│   │   │   └── local/
│   │   │       ├── HeartDatabase.kt
│   │   │       ├── dao/
│   │   │       │   ├── HealthDataDao.kt
│   │   │       │   ├── PredictionResultDao.kt
│   │   │       │   └── UserDao.kt
│   │   │       └── Converters.kt
│   │   ├── ml/
│   │   │   ├── DiabetesPredictor.kt
│   │   │   ├── FeatureProcessor.kt
│   │   │   └── model/
│   │   │       └── diabetes_model.tflite
│   │   ├── utils/
│   │   │   ├── Extensions.kt
│   │   │   ├── PreferenceManager.kt
│   │   │   ├── AnalyticsHelper.kt
│   │   │   ├── BiometricHelper.kt
│   │   │   ├── CrashReportingHelper.kt
│   │   │   ├── ErrorHandler.kt
│   │   │   ├── NotificationHelper.kt
│   │   │   ├── PDFReportGenerator.kt
│   │   │   ├── SecurityHelper.kt
│   │   │   └── ThemeManager.kt
│   │   └── WorldHeartApplication.kt
│   │   
│   ├── src/main/res/
│   │   ├── layout/
│   │   ├── drawable/
│   │   ├── values/
│   │   └── navigation/
│   │   
│   └── build.gradle.kts
├── build.gradle.kts
├── gradle.properties
└── settings.gradle.kts
```

## Installation & Setup

### Prerequisites
- Android Studio Hedgehog or later
- Android SDK 34
- Kotlin 1.9.0
- Gradle 8.0+

### Setup Steps
- Clone the repository
- Open in Android Studio
- Sync project with Gradle files
- Configure local.properties for API keys
- Build and run on emulator or device

### Configuration
Add the following to your `local.properties`:
```properties
API_BASE_URL="https://api.diacheck.com/"
ML_MODEL_PATH="src/main/assets/models/diabetes_model.tflite"
```

## Key Components

### Prediction System
The app uses a sophisticated ML pipeline:
1. **Data Input**: User enters 8 health metrics (glucose, blood pressure, BMI, age, pregnancies, skin thickness, insulin, pedigree function) through intuitive forms
2. **Feature Processing**: Automatic scaling and normalization
3. **Model Inference**: TensorFlow Lite model running on-device (`DiabetesPredictor`)
4. **Result Interpretation**: Multi-level risk classification (Low, Medium, High, Critical) with recommendations

### Security Features
- **Data Encryption**: AES-256 encryption for sensitive health data
- **Secure Storage**: EncryptedSharedPreferences for tokens and user credentials
- **Network Security**: Secure communication protocols
- **Authentication**: Secure login/signup and optional Biometric Authentication (fingerprint/face unlock)

### UI/UX Design
- **Medical Theme**: Professional healthcare aesthetic with DiaCheck visual identity
- **Accessibility**: Support for screen readers and voice announcements
- **Responsive Layout**: Adaptive design for phones and tablets
- **Dark Mode**: System-aware theme switching

## Development Guidelines

### Code Quality
- Follow Kotlin coding conventions
- Use descriptive variable and function names
- Implement proper error handling via the global `ErrorHandler`
- Write unit tests for repositories and logic
- Document complex algorithms

### Performance
- Optimize ML model for mobile inference
- Implement lazy loading for data via Room database and Flow
- Use coroutines for asynchronous operations
- Minimize memory footprint
- Profile app performance regularly

### Security
- Never hardcode sensitive data
- Validate all user inputs
- Use ProGuard for code obfuscation
- Implement secure communication
- Regular security audits

## Testing

### Unit Tests
- ViewModel logic testing
- Repository layer testing (e.g. `HealthRepositoryTest`)
- ML model validation
- Utility function testing

### Integration Tests
- API integration testing
- Database operations testing
- Authentication flow testing
- ML pipeline testing

### UI Tests
- Critical user journeys
- Accessibility testing
- Performance testing
- Cross-device compatibility

## Deployment

### Release Build
1. Update version codes
2. Run ProGuard/R8 optimization
3. Sign APK/AAB with release key
4. Upload to Google Play Console

### Distribution
- Google Play Store (production)
- Internal testing tracks
- Beta testing programs
- Enterprise distribution

## Future Enhancements

### Planned Features
- Wear OS companion app
- Health kit integration (Google Health Connect)
- Telemedicine capabilities
- Advanced analytics dashboard
- Multi-language support

### Technical Improvements
- Edge AI optimization
- Federated learning implementation
- Real-time health monitoring
- Predictive health insights

## Contributing

Please read our contributing guidelines before submitting pull requests. This project follows a structured development process with code reviews and testing requirements.

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Support

For technical support or questions:
- Create an issue in the repository
- Contact the development team
- Review documentation and FAQs

---

Built with ❤️ for better diabetes monitoring and health insights.