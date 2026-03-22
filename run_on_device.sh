#!/usr/bin/env bash
# Build, install on a USB-connected phone, and launch WorldHeart (debug).
# Prerequisites: USB debugging enabled; adb in PATH; Android Gradle project synced.

set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
cd "$ROOT"

PKG="com.worldheart"
MAIN_ACTIVITY="${PKG}/.ui.splash.SplashActivity"

die() {
  echo "Error: $*" >&2
  exit 1
}

command -v adb >/dev/null 2>&1 || die "adb not found. Install Android platform-tools and add to PATH."

# At least one device in state "device" (authorized; not unauthorized/offline)
if ! adb devices | awk 'NR>1 && $2=="device" { f=1 } END { exit f ? 0 : 1 }'; then
  echo "No authorized device. Connect your phone, enable USB debugging, accept the prompt, then:"
  echo "  adb kill-server && adb start-server && adb devices"
  exit 1
fi

echo "Building and installing debug APK..."
./gradlew installDebug

echo "Launching app..."
adb shell am start -n "$MAIN_ACTIVITY" >/dev/null

echo "Done. App should open on your phone."
