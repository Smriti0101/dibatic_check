# How to Run the WorldHeart Android App

## Prerequisites
1. **Android phone connected via USB debugging** ✓ (You mentioned this is already done)
2. **Android Studio** OR **Gradle installed**

## Method 1: Using Android Studio (Easiest)

### Step 1: Open Project in Android Studio
```bash
# Open Android Studio
# File → Open → Select the project folder:
# "/home/aj/test/OKComputer_Android App Development"
```

### Step 2: Wait for Gradle Sync
- Android Studio will automatically download Gradle and sync the project
- Wait for the sync to complete (check bottom status bar)

### Step 3: Connect Your Phone
1. Enable **USB Debugging** on your phone:
   - Settings → About Phone → Tap "Build Number" 7 times
   - Settings → Developer Options → Enable "USB Debugging"
2. Connect phone via USB
3. Accept the USB debugging prompt on your phone

### Step 4: Run the App
1. Click the **Run** button (green play icon) or press `Shift + F10`
2. Select your connected device from the device list
3. Click **OK**
4. The app will build and install automatically!

### Step 5: Verify Installation
- The app should launch automatically on your phone
- You should see the **SplashActivity** first, then **LoginActivity**

---

## Method 2: Using Command Line (If you have Gradle)

### Step 1: Install Gradle (if not installed)
```bash
# On Arch Linux:
sudo pacman -S gradle

# Or install via SDKMAN:
curl -s "https://get.sdkman.io" | bash
source "$HOME/.sdkman/bin/sdkman-init.sh"
sdk install gradle 8.0
```

### Step 2: Create Gradle Wrapper
```bash
cd "/home/aj/test/OKComputer_Android App Development"
gradle wrapper --gradle-version 8.0
```

### Step 3: Check Connected Device
```bash
adb devices
# Should show your device listed
```

### Step 4: Build and Install
```bash
# Build the debug APK
./gradlew assembleDebug

# Install on connected device
./gradlew installDebug

# Or do both in one command:
./gradlew installDebug
```

### Step 5: Launch the App
```bash
# Launch the app
adb shell am start -n com.worldheart/.ui.splash.SplashActivity
```

---

## Troubleshooting

### No Device Detected
```bash
# Check if device is connected
adb devices

# If empty, try:
# 1. Unplug and replug USB cable
# 2. Check USB debugging is enabled
# 3. Try different USB cable/port
# 4. Restart adb server:
adb kill-server
adb start-server
adb devices
```

### Build Errors
```bash
# Clean and rebuild
./gradlew clean
./gradlew assembleDebug

# If using Android Studio:
# Build → Clean Project
# Build → Rebuild Project
```

### Permission Issues
```bash
# Make gradlew executable
chmod +x gradlew
```

### Missing SDK Components
```bash
# Install required SDK components
sdkmanager "platform-tools" "platforms;android-34" "build-tools;34.0.0"
```

---

## Quick Start (Android Studio)

1. **Open Android Studio**
2. **File → Open** → Select project folder
3. **Wait for Gradle sync** (first time may take a few minutes)
4. **Connect phone** via USB with USB debugging enabled
5. **Click Run** (green play button)
6. **Select your device** from the list
7. **Done!** App will build, install, and launch automatically

---

## What to Expect

When the app runs:
1. **Splash Screen** (2 seconds) - Shows WorldHeart logo
2. **Login Screen** - Email and password fields
3. **Sign Up** - Tap "Sign Up" to create account
4. **Dashboard** - After login, you'll see the main dashboard
5. **Prediction** - Navigate to make heart disease predictions

**Note:** The app uses mock data for now, so:
- Login with any email/password will work
- Predictions use mock algorithm (ML model file not required)
- Data is stored in memory (will reset on app restart)

---

## Need Help?

If you encounter issues:
1. Check Android Studio's **Build** tab for errors
2. Check **Logcat** for runtime errors
3. Verify your phone's Android version is 7.0+ (API 24+)
4. Make sure USB debugging is enabled and authorized

