# Setup & Build Guide

## Prerequisites

### Required Software
1. **Android Studio** Hedgehog (2023.1.1) or later
2. **JDK 17** or later
3. **Android SDK 34**
4. **Gradle 8.2** (included via wrapper)

### Installation Steps

#### 1. Install Java 17
```bash
# macOS (using Homebrew)
brew install openjdk@17

# Set JAVA_HOME
export JAVA_HOME=/Library/Java/JavaVirtualMachines/openjdk-17.jdk/Contents/Home

# Add to ~/.zshrc or ~/.bash_profile for persistence
echo 'export JAVA_HOME=/Library/Java/JavaVirtualMachines/openjdk-17.jdk/Contents/Home' >> ~/.zshrc
```

#### 2. Verify Java Version
```bash
java -version
# Should show: openjdk version "17.x.x"
```

#### 3. Open Project in Android Studio
1. Launch Android Studio
2. Select "Open" from the welcome screen
3. Navigate to `/Users/vijendrasetty/Android`
4. Click "Open"
5. Wait for Gradle sync to complete

#### 4. Configure Android SDK
1. Go to **Preferences** → **Appearance & Behavior** → **System Settings** → **Android SDK**
2. Ensure Android 14.0 (API 34) is installed
3. Install any missing SDK components

## Building the App

### Using Android Studio

#### Debug Build
1. Select device/emulator from dropdown
2. Click Run button (green play icon)
3. Or use `Run` → `Run 'app'`

#### Release Build
1. `Build` → `Generate Signed Bundle / APK`
2. Choose APK or Bundle
3. Follow wizard to sign with keystore

### Using Command Line

#### Debug Build
```bash
cd /Users/vijendrasetty/Android

# Make gradlew executable
chmod +x gradlew

# Build debug APK
./gradlew assembleDebug

# Output: app/build/outputs/apk/debug/app-debug.apk
```

#### Install on Device
```bash
# Install debug APK
./gradlew installDebug

# Or use adb directly
adb install app/build/outputs/apk/debug/app-debug.apk
```

#### Clean Build
```bash
./gradlew clean
./gradlew build
```

## Running on Emulator

### Create Emulator
1. Open **Device Manager** in Android Studio
2. Click **Create Device**
3. Choose device (e.g., Pixel 6)
4. Select system image: **Android 14.0 (API 34)**
5. Name it and finish

### Configure Biometric
For testing biometric authentication on emulator:
1. Start emulator
2. Go to **Settings** → **Security** → **Fingerprint**
3. Follow setup wizard
4. Use emulator's fingerprint button during auth

## Troubleshooting

### Java Version Issues
**Problem**: "Android Gradle plugin requires Java 17"

**Solution**:
```bash
# Check current Java
java -version

# Install Java 17
brew install openjdk@17

# Update JAVA_HOME in gradle.properties
echo "org.gradle.java.home=/Library/Java/JavaVirtualMachines/openjdk-17.jdk/Contents/Home" >> gradle.properties
```

### Gradle Sync Failed
**Problem**: Dependency resolution errors

**Solution**:
```bash
# Invalidate caches and restart
# In Android Studio: File → Invalidate Caches → Invalidate and Restart

# Or manually:
./gradlew clean --refresh-dependencies
rm -rf ~/.gradle/caches/
```

### Build Errors
**Problem**: Compilation errors after sync

**Solution**:
1. Check errors in Build panel
2. Ensure all imports are correct
3. Rebuild project: `Build` → `Rebuild Project`
4. Check Kotlin version compatibility

### Biometric Not Working
**Problem**: Biometric authentication unavailable

**Solution**:
- **Physical Device**: Ensure fingerprint/face unlock is set up in Settings
- **Emulator**: Configure fingerprint in emulator settings
- **Fallback**: App should show error message if biometric unavailable

### Database Issues
**Problem**: App crashes on startup with database errors

**Solution**:
```bash
# Clear app data (loses all stored cards)
adb shell pm clear com.securevault

# Or from device:
# Settings → Apps → Secure Vault → Storage → Clear Data
```

### SQLCipher Issues
**Problem**: Native library not found

**Solution**:
- Ensure correct SQLCipher dependency version
- Clean and rebuild
- Check for conflicts in dependencies

## Development Workflow

### Making Changes

1. **Create Feature Branch**
```bash
git checkout -b feature/your-feature-name
```

2. **Make Changes**
- Edit code in Android Studio
- Follow existing code style
- Add comments for complex logic

3. **Test Changes**
```bash
# Build and install
./gradlew installDebug

# Run tests (when added)
./gradlew test
```

4. **Commit Changes**
```bash
git add .
git commit -m "feat: your feature description"
```

### Code Style
- Follow Kotlin coding conventions
- Use meaningful variable names
- Add KDoc comments for public APIs
- Keep functions small and focused
- Use Material Design 3 components

### Adding Dependencies
1. Add to `app/build.gradle.kts`
2. Sync Gradle
3. Verify no conflicts
4. Document in README if significant

## Deployment

### Generating Release APK

1. **Create Keystore** (first time only)
```bash
keytool -genkey -v -keystore secure-vault.keystore -alias secure_vault_key -keyalg RSA -keysize 2048 -validity 10000
```

2. **Configure Signing** in `app/build.gradle.kts`
```kotlin
android {
    signingConfigs {
        create("release") {
            storeFile = file("../secure-vault.keystore")
            storePassword = "your-password"
            keyAlias = "secure_vault_key"
            keyPassword = "your-password"
        }
    }
    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("release")
            // ...
        }
    }
}
```

3. **Build Release**
```bash
./gradlew assembleRelease

# Output: app/build/outputs/apk/release/app-release.apk
```

### Publishing to Play Store

1. Create app in Google Play Console
2. Generate signed bundle:
```bash
./gradlew bundleRelease
```
3. Upload `app/build/outputs/bundle/release/app-release.aab`
4. Complete store listing
5. Submit for review

## Testing

### Manual Testing Checklist
- [ ] Biometric authentication works
- [ ] Can add credit card
- [ ] Can add debit card
- [ ] Card number encryption verified
- [ ] CVV encryption verified
- [ ] Search functionality works
- [ ] Favorites toggle works
- [ ] All filters work correctly
- [ ] Expiry warnings display
- [ ] Quick copy works
- [ ] Clipboard auto-clears
- [ ] Screenshot prevention active
- [ ] Password generator works
- [ ] Can delete cards
- [ ] App locks on background
- [ ] Data persists after restart

### Testing on Physical Device

**Recommended**: Always test on physical device for:
- Biometric authentication
- Performance
- Real-world usage patterns
- Screenshot prevention
- Clipboard behavior

```bash
# Enable developer mode on device
# Settings → About Phone → Tap Build Number 7 times

# Enable USB debugging
# Settings → Developer Options → USB Debugging

# Connect device and verify
adb devices

# Install and test
./gradlew installDebug
```

## Performance Optimization

### Build Performance
```bash
# Enable parallel builds
echo "org.gradle.parallel=true" >> gradle.properties

# Increase Gradle memory
echo "org.gradle.jvmargs=-Xmx4096m -XX:MaxMetaspaceSize=1024m" >> gradle.properties

# Enable configuration cache
echo "org.gradle.configuration-cache=true" >> gradle.properties
```

### App Performance
- Use R8 minification in release builds
- Enable ProGuard rules
- Optimize images and resources
- Profile with Android Profiler
- Monitor memory usage
- Test on low-end devices

## Maintenance

### Regular Updates
- Update dependencies quarterly
- Test on new Android versions
- Review security advisories
- Update encryption methods if needed
- Monitor Play Store reviews

### Dependency Updates
```bash
# Check for updates
./gradlew dependencyUpdates

# Update versions in build.gradle.kts
# Test thoroughly after updates
```

## Support

### Getting Help
- Check [FEATURES.md](FEATURES.md) for feature documentation
- Review [README.md](README.md) for general information
- Search existing issues on GitHub
- Android documentation: https://developer.android.com
- Kotlin docs: https://kotlinlang.org/docs

### Reporting Issues
When reporting issues, include:
- Android version
- Device model
- Steps to reproduce
- Expected vs actual behavior
- Relevant logs from Logcat
- Screenshots if applicable

---

**Last Updated**: February 3, 2026  
**Minimum Requirements**: Android 8.0 (API 26), Java 17, Android Studio Hedgehog
