# Run/Debug Configuration Values

## For Android Studio Run Configuration:

### Configuration Name:
```
app
```
(or any name you prefer like "DiaCheck App")

### Module:
```
app
```
(Select from dropdown - should show "app" module)

### Launch Options:
- **Launch:** `Default Activity`
  - OR if that doesn't work: `Specified Activity`
  - **Activity:** `com.worldheart.ui.splash.SplashActivity`

### Target Device:
- **Target:** `USB Device` or `Open Select Deployment Target Dialog`
- Your device should appear in the connected list.

### Package Name (Application ID):
```
com.worldheart
```

### Main Activity (if using Specified Activity):
```
com.worldheart.ui.splash.SplashActivity
```

---

## Alternative: Using Gradle Tasks Directly

If you want to use Gradle panel instead:

### Task Name:
```
installDebug
```

### Full Path in Gradle Panel:
```
app → Tasks → install → installDebug
```

### Command Line Equivalent:
```bash
./gradlew installDebug
```

---

## What Each Field Does:

- **Name:** Just a label for the configuration
- **Module:** The Android module to build (always "app" for this project)
- **Launch:** How to start the app (Default Activity uses the MAIN/LAUNCHER activity from AndroidManifest)
- **Target:** Where to deploy (USB Device = your connected phone)
- **Package Name:** The application ID (com.worldheart)

---

## Quick Setup:

1. **Name:** `app`
2. **Module:** `app` (from dropdown)
3. **Launch:** `Default Activity`
4. **Target:** `USB Device`
5. Click **OK**

That's it! The green Run button should work now.
