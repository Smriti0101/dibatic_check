# DiaCheck Android on Arch Linux - Quick Setup

## 🚀 Quick Start (15 minutes)

### 1. Install Dependencies
```bash
# Update system
sudo pacman -Syu

# Install base tools
sudo pacman -S base-devel git wget curl unzip

# Install yay (AUR helper)
git clone https://aur.archlinux.org/yay.git && cd yay && makepkg -si && cd .. && rm -rf yay
```

### 2. Install Java
```bash
# Install JDK 17
sudo pacman -S jdk17-openjdk

# Set as default
sudo archlinux-java set java-17-openjdk

# Configure JAVA_HOME
echo 'export JAVA_HOME=/usr/lib/jvm/java-17-openjdk' >> ~/.bashrc
echo 'export PATH=$PATH:$JAVA_HOME/bin' >> ~/.bashrc
source ~/.bashrc
```

### 3. Install Android Studio
```bash
# Install Android Studio via AUR
yay -S android-studio

# Or install via Snap
sudo pacman -S snapd
sudo systemctl enable --now snapd.socket
sudo ln -s /var/lib/snapd/snap /snap
sudo snap install android-studio --classic
```

### 4. Install Android SDK
```bash
# Install SDK packages
yay -S android-sdk android-sdk-platform-tools android-sdk-build-tools android-sdk-cmdline-tools-latest android-platform

# Configure environment
echo 'export ANDROID_HOME=$HOME/Android/Sdk' >> ~/.bashrc
echo 'export PATH=$PATH:$ANDROID_HOME/tools:$ANDROID_HOME/platform-tools' >> ~/.bashrc
echo 'export PATH=$PATH:$ANDROID_HOME/cmdline-tools/latest/bin' >> ~/.bashrc
source ~/.bashrc
```

### 5. Accept SDK Licenses
```bash
# Accept all licenses
yes | sdkmanager --licenses

# Install essential packages
sdkmanager "platform-tools" "platforms;android-34" "build-tools;34.0.0"
```

### 6. Setup Project
```bash
# Clone project
mkdir -p ~/Development && cd ~/Development
git clone https://github.com/your-username/dibatic_check.git
cd dibatic_check

# Configure project
echo 'API_BASE_URL="https://api.diacheck.com/"' > local.properties
echo 'ML_MODEL_PATH="src/main/assets/models/diabetes_model.tflite"' >> local.properties

# Make gradlew executable
chmod +x gradlew
```

### 7. Build & Run
```bash
# Build debug version
./gradlew assembleDebug

# Install on device/emulator
./gradlew installDebug

# Or run tests
./gradlew test
```

## 📋 Verification Checklist

- [ ] Java installed: `java -version`
- [ ] Android Studio installed: `which android-studio`
- [ ] SDK configured: `echo $ANDROID_HOME`
- [ ] Project builds: `./gradlew build`
- [ ] App installs: `./gradlew installDebug`

## 🛠️ Troubleshooting

### Android Studio won't start
```bash
export _JAVA_AWT_WM_NONREPARENTING=1
android-studio
```

### Permission issues
```bash
sudo chown -R $USER:$USER /opt/android-sdk
sudo chown -R $USER:$USER ~/Android
```

### Emulator slow
```bash
# Install KVM
sudo pacman -S qemu
sudo usermod -a -G kvm $USER
```

### Build fails
```bash
# Clean and rebuild
./gradlew clean build

# Clear cache
rm -rf ~/.gradle/caches/
```

## 📚 Essential Commands

```bash
# Start Android Studio
android-studio

# List devices
adb devices

# View logs
adb logcat | grep -i worldheart

# Start emulator
emulator -avd Pixel_6_API_34

# Build release
./gradlew assembleRelease
```

## 🎉 Success!

You should now be able to:
1. Open Android Studio
2. Import the DiaCheck project (`dibatic_check` folder)
3. Build and run the app
4. Start developing!

Need help? Check the full setup guide or ask in the project issues.