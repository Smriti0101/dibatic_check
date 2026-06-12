#!/bin/bash

# DiaCheck Android Development Setup Script for Arch Linux
# This script automates the setup process for Android development on Arch Linux

set -e  # Exit on error

# Colors for output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
BLUE='\033[0;34m'
NC='\033[0m' # No Color

# Function to print colored output
print_status() {
    echo -e "${BLUE}[INFO]${NC} $1"
}

print_success() {
    echo -e "${GREEN}[SUCCESS]${NC} $1"
}

print_warning() {
    echo -e "${YELLOW}[WARNING]${NC} $1"
}

print_error() {
    echo -e "${RED}[ERROR]${NC} $1"
}

# Function to check if command exists
command_exists() {
    command -v "$1" >/dev/null 2>&1
}

# Function to install AUR package
install_aur_package() {
    local package=$1
    if ! yay -Q "$package" >/dev/null 2>&1; then
        print_status "Installing $package from AUR..."
        yay -S --noconfirm "$package"
        print_success "$package installed successfully"
    else
        print_status "$package is already installed"
    fi
}

# Function to add to shell configuration
add_to_shell_config() {
    local config_file="$1"
    local line="$2"
    
    if ! grep -q "$line" "$config_file"; then
        echo "$line" >> "$config_file"
        print_success "Added to $config_file"
    else
        print_status "Line already exists in $config_file"
    fi
}

# Main setup function
main() {
    print_status "Starting DiaCheck Android Development Setup on Arch Linux"
    
    # Check if running on Arch Linux
    if [[ ! -f /etc/arch-release ]]; then
        print_error "This script is designed for Arch Linux only"
        exit 1
    fi
    
    # Check for sudo privileges
    if ! sudo -v; then
        print_error "This script requires sudo privileges"
        exit 1
    fi
    
    # Step 1: System Update
    print_status "Updating system packages..."
    sudo pacman -Syu --noconfirm
    print_success "System updated"
    
    # Step 2: Install Base Development Tools
    print_status "Installing base development tools..."
    sudo pacman -S --noconfirm base-devel git wget curl unzip
    print_success "Base tools installed"
    
    # Step 3: Install Yay (AUR Helper)
    if ! command_exists yay; then
        print_status "Installing Yay (AUR Helper)..."
        git clone https://aur.archlinux.org/yay.git /tmp/yay
        cd /tmp/yay
        makepkg -si --noconfirm
        cd /
        rm -rf /tmp/yay
        print_success "Yay installed"
    else
        print_status "Yay is already installed"
    fi
    
    # Step 4: Install Java Development Kit
    print_status "Installing OpenJDK 17..."
    sudo pacman -S --noconfirm jdk17-openjdk
    print_success "OpenJDK 17 installed"
    
    # Set Java as default
    print_status "Setting Java 17 as default..."
    sudo archlinux-java set java-17-openjdk
    print_success "Java 17 set as default"
    
    # Configure JAVA_HOME
    print_status "Configuring JAVA_HOME..."
    SHELL_CONFIG="$HOME/.bashrc"
    if [[ -n "$ZSH_VERSION" ]]; then
        SHELL_CONFIG="$HOME/.zshrc"
    fi
    
    add_to_shell_config "$SHELL_CONFIG" "export JAVA_HOME=/usr/lib/jvm/java-17-openjdk"
    add_to_shell_config "$SHELL_CONFIG" "export PATH=\$PATH:\$JAVA_HOME/bin"
    
    # Source the shell config
    source "$SHELL_CONFIG"
    print_success "JAVA_HOME configured"
    
    # Step 5: Install Android Studio
    print_status "Installing Android Studio..."
    install_aur_package "android-studio"
    
    # Step 6: Install Android SDK Packages
    print_status "Installing Android SDK packages..."
    install_aur_package "android-sdk"
    install_aur_package "android-sdk-platform-tools"
    install_aur_package "android-sdk-build-tools"
    install_aur_package "android-sdk-cmdline-tools-latest"
    install_aur_package "android-platform"
    print_success "Android SDK packages installed"
    
    # Step 7: Configure Android SDK Environment
    print_status "Configuring Android SDK environment..."
    add_to_shell_config "$SHELL_CONFIG" "export ANDROID_HOME=\$HOME/Android/Sdk"
    add_to_shell_config "$SHELL_CONFIG" "export ANDROID_SDK_ROOT=\$ANDROID_HOME"
    add_to_shell_config "$SHELL_CONFIG" "export PATH=\$PATH:\$ANDROID_HOME/tools:\$ANDROID_HOME/platform-tools"
    add_to_shell_config "$SHELL_CONFIG" "export PATH=\$PATH:\$ANDROID_HOME/cmdline-tools/latest/bin"
    
    # Source the shell config again
    source "$SHELL_CONFIG"
    print_success "Android SDK environment configured"
    
    # Step 8: Accept SDK Licenses
    print_status "Accepting Android SDK licenses..."
    if [[ -d "$ANDROID_HOME" ]]; then
        yes | sdkmanager --licenses || print_warning "Some licenses may need manual acceptance"
    else
        print_warning "ANDROID_HOME not set, skipping license acceptance"
    fi
    
    # Step 9: Install essential SDK packages
    print_status "Installing essential SDK packages..."
    if command_exists sdkmanager; then
        sdkmanager "platform-tools" "platforms;android-34" "build-tools;34.0.0" || print_warning "SDK packages installation may have failed"
        print_success "Essential SDK packages installed"
    else
        print_warning "sdkmanager not found, skipping package installation"
    fi
    
    # Step 10: Install additional useful tools
    print_status "Installing additional development tools..."
    sudo pacman -S --noconfirm git nodejs npm python python-pip
    print_success "Additional tools installed"
    
    # Step 11: Performance Optimization
    print_status "Configuring system for better performance..."
    
    # Increase file watchers
    echo 'fs.inotify.max_user_watches=524288' | sudo tee /etc/sysctl.d/99-android.conf
    sudo sysctl --system
    
    # Configure permissions for Android SDK
    if [[ -d "/opt/android-sdk" ]]; then
        sudo chown -R $USER:$USER /opt/android-sdk
        print_success "Android SDK permissions configured"
    fi
    
    # Step 12: Create development directory
    print_status "Creating development directory..."
    mkdir -p ~/Development
    print_success "Development directory created"
    
    # Final verification
    print_status "Verifying installation..."
    
    # Check Java
    if java -version >/dev/null 2>&1; then
        print_success "Java is properly installed"
    else
        print_error "Java installation verification failed"
    fi
    
    # Check Android SDK
    if [[ -n "$ANDROID_HOME" ]]; then
        print_success "Android SDK environment configured"
    else
        print_warning "ANDROID_HOME not set"
    fi
    
    # Summary
    print_success "Setup completed successfully!"
    echo ""
    echo "🎉 Your Arch Linux machine is now ready for Android development!"
    echo ""
    echo "Next steps:"
    echo "1. Restart your terminal or run: source $SHELL_CONFIG"
    echo "2. Start Android Studio: android-studio"
    echo "3. Clone the DiaCheck project (dibatic_check)"
    echo "4. Start developing!"
    echo ""
    echo "For troubleshooting, check the setup guide documentation."
}

# Run the main function
main "$@"