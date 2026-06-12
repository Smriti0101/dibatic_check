# DiaCheck Android Development Setup on Arch Linux

This comprehensive guide will walk you through setting up your Arch Linux machine for Android development with the DiaCheck project.

## Prerequisites

Before starting, ensure you have:
- Arch Linux installed and updated
- Stable internet connection
- At least 20GB of free disk space
- Sudo privileges

## Step 1: System Update and Essential Packages

### Update System
```bash
sudo pacman -Syu
```

### Install Base Development Tools
```bash
sudo pacman -S base-devel git wget curl unzip
```

### Install Yay (AUR Helper)
```bash
git clone https://aur.archlinux.org/yay.git
cd yay
makepkg -si
cd ..
rm -rf yay
```

## Step 2: Java Development Kit (JDK) Installation

### Install OpenJDK 17 (Recommended for Android Studio)
```bash
sudo pacman -S jdk17-openjdk
```

### Verify Java Installation
```bash
java -version
javac -version
```

### Set Default Java Version
```bash
# List available Java versions
archlinux-java status

# Set Java 17 as default
sudo archlinux-java set java-17-openjdk

# Verify current Java version
java -version
```

### Configure JAVA_HOME
Add to your `~/.bashrc` or `~/.zshrc`:
```bash
echo 'export JAVA_HOME=/usr/lib/jvm/java-17-openjdk' >> ~/.bashrc
echo 'export PATH=$PATH:$JAVA_HOME/bin' >> ~/.bashrc
source ~/.bashrc
```

## Step 3: Android Studio Installation

### Option 1: Install via AUR (Recommended)
```bash
yay -S android-studio
```

### Option 2: Install via Snap
```bash
# Install snapd if not already installed
sudo pacman -S snapd
sudo systemctl enable --now snapd.socket
sudo ln -s /var/lib/snapd/snap /snap

# Install Android Studio
sudo snap install android-studio --classic
```

### Option 3: Manual Installation
```bash
# Download Android Studio
wget https://dl.google.com/dl/android/studio/ide-zips/2023.1.1.28/android-studio-2023.1.1.28-linux.tar.gz

# Extract to /opt
sudo tar -xzf android-studio-2023.1.1.28-linux.tar.gz -C /opt/
sudo mv /opt/android-studio-* /opt/android-studio

# Create desktop entry
sudo ln -s /opt/android-studio/bin/studio.sh /usr/local/bin/android-studio
```

### Configure Android Studio Desktop Entry
```bash
# Create desktop entry
sudo tee /usr/share/applications/android-studio.desktop > /dev/null <<EOF
[Desktop Entry]
Version=1.0
Type=Application
Name=Android Studio
Comment=The official Android IDE
Exec=/opt/android-studio/bin/studio.sh
Icon=/opt/android-studio/bin/studio.png
Categories=Development;IDE;
Terminal=false
StartupNotify=true
StartupWMClass=jetbrains-studio
EOF
```

## Step 4: Android SDK Setup

### Install SDK Packages via AUR
```bash
# Install essential SDK packages
yay -S android-sdk android-sdk-platform-tools android-sdk-build-tools

# Install additional SDK components
yay -S android-sdk-cmdline-tools-latest android-platform
```

### Configure Android SDK Environment
Add to your `~/.bashrc` or `~/.zshrc`:
```bash
echo 'export ANDROID_HOME=$HOME/Android/Sdk' >> ~/.bashrc
echo 'export ANDROID_SDK_ROOT=$ANDROID_HOME' >> ~/.bashrc
echo 'export PATH=$PATH:$ANDROID_HOME/tools:$ANDROID_HOME/platform-tools' >> ~/.bashrc
echo 'export PATH=$PATH:$ANDROID_HOME/cmdline-tools/latest/bin' >> ~/.bashrc
source ~/.bashrc
```

### Create SDK Directory Structure
```bash
# Create SDK directory
mkdir -p ~/Android/Sdk

# Set permissions
sudo chown -R $USER:$USER /opt/android-sdk
```

### Install SDK Components
```bash
# Accept licenses
yes | sdkmanager --licenses

# Install essential packages
sdkmanager "platform-tools" "platforms;android-34" "build-tools;34.0.0"

# Install system images for emulator
sdkmanager "system-images;android-34;google_apis;x86_64"
```

## Step 5: Additional Development Tools

### Install Git (if not already installed)
```bash
sudo pacman -S git
```

### Install Python (for build scripts)
```bash
sudo pacman -S python python-pip
```

## Step 6: Project Setup

### Clone the Project
```bash
# Create development directory
mkdir -p ~/Development
cd ~/Development

# Clone the repository
git clone https://github.com/your-username/dibatic_check.git
cd dibatic_check
```

### Configure Project
```bash
# Create local.properties file
echo 'API_BASE_URL="https://api.diacheck.com/"' > local.properties
echo 'ML_MODEL_PATH="src/main/assets/models/diabetes_model.tflite"' >> local.properties
```

### Configure ML Model
```bash
# Create assets directory
mkdir -p app/src/main/assets/models

# Place the diabetes_model.tflite file in app/src/main/assets/models/
# The app will automatically fall back to heuristic predictions if the model is missing.
```

## Step 7: Build and Run

### Build the Project
```bash
# Make gradlew executable
chmod +x gradlew

# Clean build
./gradlew clean

# Build debug version
./gradlew assembleDebug
```

### Run Tests
```bash
# Run unit tests
./gradlew test

# Run instrumentation tests (requires emulator or device)
./gradlew connectedAndroidTest
```

### Install on Device
```bash
# Install debug APK
./gradlew installDebug

# Or use ADB directly
adb install app/build/outputs/apk/debug/app-debug.apk
```

## Step 8: Emulator Setup

### Create Android Virtual Device (AVD)
```bash
# List available system images
avdmanager list

# Create AVD
avdmanager create avd -n "Pixel_6_API_34" -k "system-images;android-34;google_apis;x86_64" -d "pixel_6"

# Start emulator
emulator -avd Pixel_6_API_34
```

### Configure Emulator for Better Performance
```bash
# Enable hardware acceleration (if supported)
sudo pacman -S qemu
sudo usermod -a -G kvm $USER
```

## Step 9: Development Environment Optimization

### Increase File Watchers
```bash
# For large projects
echo 'fs.inotify.max_user_watches=524288' | sudo tee /etc/sysctl.d/99-android.conf
sudo sysctl --system
```

### Configure Git
```bash
git config --global user.name "Your Name"
git config --global user.email "your.email@example.com"
```

## Step 10: Troubleshooting

### Common Issues and Solutions

#### 1. Android Studio Won't Start
```bash
# Check Java installation
java -version

# Try starting from terminal
/opt/android-studio/bin/studio.sh

# Check for error messages
export _JAVA_AWT_WM_NONREPARENTING=1
```

#### 2. SDK Manager Issues
```bash
# Use user-specific installation
sdkmanager --sdk_root=$HOME/Android/Sdk --list
```

#### 3. Emulator Performance Issues
```bash
# Check KVM support
kvm-ok

# Install necessary packages
sudo pacman -S qemu libvirt virt-manager
sudo systemctl enable --now libvirtd
```

#### 4. Gradle Build Issues
```bash
# Clear Gradle cache
rm -rf ~/.gradle/caches/

# Use Gradle wrapper
./gradlew clean build
```

#### 5. Permission Issues
```bash
# Fix Android SDK permissions
sudo chown -R $USER:$USER /opt/android-sdk
sudo chown -R $USER:$USER ~/Android
```

### Performance Optimization

#### Increase Memory for Android Studio
Edit `/opt/android-studio/bin/studio.vmoptions`:
```
-Xms1024m
-Xmx4096m
-XX:MaxPermSize=1024m
-XX:ReservedCodeCacheSize=512m
```

#### Enable Hardware Acceleration
```bash
# Check if virtualization is enabled
grep -E "vmx|svm" /proc/cpuinfo

# Install KVM
sudo pacman -S qemu-kvm
sudo usermod -a -G kvm $USER
```

## Step 11: Project Development Workflow

### Daily Development
```bash
# Update project
git pull origin main

# Clean and build
./gradlew clean build

# Run on device
./gradlew installDebug
```

### Code Quality Checks
```bash
# Run lint checks
./gradlew lint
```

### Testing
```bash
# Run all tests
./gradlew test

# Run specific test class
./gradlew test --tests "com.worldheart.data.repository.HealthRepositoryTest"
```

## Step 12: Deployment

### Build Release APK
```bash
# Build release version
./gradlew assembleRelease

# Build Android App Bundle
./gradlew bundleRelease
```

### Sign APK (if needed)
```bash
# Generate keystore (if not exists)
keytool -genkey -v -keystore my-release-key.jks -keyalg RSA -keysize 2048 -validity 10000 -alias my-key

# Sign APK
jarsigner -verbose -sigalg SHA1withRSA -digestalg SHA1 -keystore my-release-key.jks app-release-unsigned.apk my-key
```

## Additional Resources

### Official Documentation
- [Android Developer Guide](https://developer.android.com/guide)
- [Arch Linux Android Wiki](https://wiki.archlinux.org/title/Android)
- [Android Studio Documentation](https://developer.android.com/studio)

---

## Conclusion

You now have a fully configured Arch Linux development environment for the DiaCheck Android project. The setup includes:

- ✅ Latest JDK and Android Studio
- ✅ Android SDK with all necessary components
- ✅ Configured development environment
- ✅ Project-specific setup
- ✅ Troubleshooting guides

Next steps:
1. Open Android Studio
2. Import the `dibatic_check` project
3. Build and run the app
4. Start developing!