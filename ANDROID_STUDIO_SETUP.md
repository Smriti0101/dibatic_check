# Android Studio Run Configuration Setup

## Quick Setup Steps

### 1. Open Run/Debug Configurations
- Click the dropdown next to the green Run button (top toolbar)
- Select **"Edit Configurations..."**
- OR: Go to **Run → Edit Configurations...**

### 2. Add New Configuration
- Click the **+** button (top left)
- Select **"Android App"**

### 3. Configure Settings
Fill in these values:

**Basic Tab:**
- **Name:** `app` (or `WorldHeart App`)
- **Module:** Select `app` from dropdown
- **Launch:** Select **"Default Activity"** (this will use SplashActivity automatically)
- **Target:** Select **"USB Device"** or **"Open Select Deployment Target Dialog"**

**General Tab:**
- **Deployment Target Options:** 
  - Check "Use same device for future launches"
  - Or select "Open Select Deployment Target Dialog" to choose each time

### 4. Save
- Click **"OK"** to save the configuration

### 5. Run
- The green Run button should now work!
- Click it or press `Shift + F10`
- Select your device (`3085946709000GU`) when prompted

---

## Troubleshooting

### If "Module" dropdown is empty:
1. **File → Sync Project with Gradle Files**
2. Wait for sync to complete
3. Try again

### If "Default Activity" doesn't work:
- Change **Launch** to **"Specified Activity"**
- Enter: `com.worldheart.ui.splash.SplashActivity`

### If you see "No module selected":
1. Make sure you're in the **Android** view (not Project view)
2. Right-click on `app` folder → **Mark Directory as → Sources Root**
3. **File → Invalidate Caches / Restart**

### If Gradle sync fails:
1. **File → Sync Project with Gradle Files**
2. Check **Build** tab for errors
3. Make sure internet connection is working (Gradle downloads dependencies)

---

## Verify Your Setup

After creating the configuration:
1. The dropdown next to Run button should show your configuration name
2. Your device (`3085946709000GU`) should appear in the device dropdown
3. Green Run button should be clickable

---

## What Happens When You Run

1. Android Studio builds the APK
2. Installs it on your connected device
3. Launches the app automatically
4. You should see the **SplashActivity** first, then **LoginActivity**

---

## Alternative: Use Gradle Tasks

If Run configuration still doesn't work, you can use Gradle directly:

1. Open **View → Tool Windows → Gradle**
2. Navigate to: **app → Tasks → install**
3. Double-click **installDebug**
4. This will build and install the app on your device

