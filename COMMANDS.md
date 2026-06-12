# Commands to Build and Run the App

## Quick Commands

### 1. Build the App
```bash
cd "/home/aj/test/dibatic/v3_HeartCheck/dibatic_check"
./gradlew assembleDebug
```

### 2. Install on Connected Device
```bash
./gradlew installDebug
```

### 3. Build and Install in One Command
```bash
./gradlew installDebug
```

### 4. Launch the App
```bash
adb shell am start -n com.worldheart/.ui.splash.SplashActivity
```

### 5. Build, Install, and Launch (All in One)
```bash
./gradlew installDebug && adb shell am start -n com.worldheart/.ui.splash.SplashActivity
```

---

## Device Management Commands

### Check Connected Devices
```bash
adb devices
```

### Restart ADB Server (if device not detected)
```bash
adb kill-server && adb start-server
adb devices
```

### Force Stop the App
```bash
adb shell am force-stop com.worldheart
```

### Clear App Data
```bash
adb shell pm clear com.worldheart
```

### Uninstall the App
```bash
adb uninstall com.worldheart
```

---

## Build Commands

### Clean Build
```bash
./gradlew clean
./gradlew assembleDebug
```

### Build Release Version
```bash
./gradlew assembleRelease
```

### Check Build Status
```bash
./gradlew tasks
```

---

## Logging Commands

### View App Logs
```bash
adb logcat | grep -i worldheart
```

### View Errors Only
```bash
adb logcat -d | grep -i "error\|exception" | tail -20
```

### Clear Logs and View Fresh
```bash
adb logcat -c
adb logcat
```

---

## Most Common Workflow

```bash
# 1. Navigate to project
cd "/home/aj/test/dibatic/v3_HeartCheck/dibatic_check"

# 2. Check device is connected
adb devices

# 3. Build and install
./gradlew installDebug

# 4. Launch app
adb shell am start -n com.worldheart/.ui.splash.SplashActivity
```

---

## Quick Reference

| Task | Command |
|------|---------|
| Build APK | `./gradlew assembleDebug` |
| Install on device | `./gradlew installDebug` |
| Launch app | `adb shell am start -n com.worldheart/.ui.splash.SplashActivity` |
| Check devices | `adb devices` |
| View logs | `adb logcat \| grep worldheart` |
| Force stop | `adb shell am force-stop com.worldheart` |

---

## Troubleshooting

### If build fails:
```bash
./gradlew clean
./gradlew assembleDebug
```

### If device not detected:
```bash
adb kill-server
adb start-server
adb devices
```

### If app crashes:
```bash
adb logcat -d | grep AndroidRuntime
```
