# Secure Vault - Android Application

A secure Android application for storing sensitive payment and personal information with industry-standard encryption and biometric authentication.

## 🔐 Security Features

- **AES-256 Encryption**: All sensitive data is encrypted using Android Keystore
- **SQLCipher Database**: Encrypted database storage for maximum security
- **Biometric Authentication**: Fingerprint/Face recognition to unlock the app
- **No Data Logging**: Zero analytics or telemetry - your data stays private
- **Secure Key Management**: Android Keystore system for cryptographic keys
- **Auto-lock**: App automatically locks when sent to background

## 🎨 Features

- Store credit/debit cards securely with category support
- Store personal information (logins, bank accounts, secure notes)
- **Favorites system** - Mark important cards for quick access
- **Smart filters** - Filter by card type, category, favorites, or expiring cards
- **Expiry warnings** - Visual indicators for expired or expiring cards
- Search and organize cards
- Masked card numbers by default
- Show/hide sensitive information on demand
- **Quick copy** - Copy card numbers and CVV with auto-clear after 30 seconds
- **Screenshot prevention** - Automatic security on sensitive screens
- **Password generator** - Generate strong passwords with customizable options
- Material Design 3 UI with dynamic theming
- Dark mode support

## 🛠 Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM with Clean Architecture
- **Database**: Room with SQLCipher
- **Dependency Injection**: Hilt
- **Security**: Android Keystore, Biometric API
- **Minimum SDK**: 26 (Android 8.0)
- **Target SDK**: 34 (Android 14)

## 📋 Prerequisites

- Android Studio Hedgehog or later
- JDK 17 or later
- Android SDK 34
- Device with biometric authentication (recommended)

## 🚀 Getting Started

### 1. Clone the Repository

```bash
cd Android
```

### 2. Open in Android Studio

1. Open Android Studio
2. Select "Open an Existing Project"
3. Navigate to the `Android` directory
4. Wait for Gradle sync to complete

### 3. Build and Run

```bash
# From terminal
./gradlew build
./gradlew installDebug

# Or use Android Studio's Run button
```

## 📱 Usage

1. **First Launch**: The app will prompt for biometric authentication
2. **Add a Card**: Tap the + button on the home screen
3. **Choose Category**: Select Credit or Debit card type
4. **View Details**: Tap any card to view full details
5. **Show Sensitive Data**: Tap the eye icon to reveal card numbers/CVV
6. **Quick Copy**: Tap copy icon to copy card details (auto-clears after 30s)
7. **Mark Favorites**: Tap the star icon to favorite important cards
8. **Filter Cards**: Use filter chips to view specific categories or favorites
9. **Expiry Alerts**: Cards expiring within 3 months show warning indicators
10. **Search**: Use the search bar to find specific cards
11. **Delete**: Open card details and tap the delete icon

## 🏗 Project Structure

```
app/
├── data/
│   ├── local/           # Room database entities and DAOs
│   └── repository/      # Data repository implementation
├── domain/
│   ├── model/          # Domain models (CreditCard, PersonalInfo)
│   └── usecase/        # Business logic use cases
├── presentation/
│   ├── screens/        # Compose UI screens
│   ├── viewmodel/      # ViewModels
│   ├── navigation/     # Navigation graph
│   ├── components/     # Reusable UI components
│   └── theme/          # Material Design theme
├── util/
│   ├── CryptoManager.kt    # Encryption utilities
│   └── BiometricHelper.kt  # Biometric authentication
└── di/                 # Hilt dependency injection modules
```

## 🔒 Security Implementation

### Encryption Flow

1. User data is encrypted using AES-256-GCM
2. Encryption keys are stored in Android Keystore
3. Each field is individually encrypted before database storage
4. Decryption only happens when displaying to authenticated users

### Database Security

- SQLCipher encrypts the entire database file
- Passphrase derived from device-specific identifiers
- No plain text data ever written to disk

### Additional Security Measures

- **Screenshot Prevention**: Automatically enabled on sensitive screens
- **Clipboard Auto-Clear**: Copied data is cleared after 30 seconds
- **Session Management**: App locks when sent to background
- **Biometric Required**: All access requires biometric authentication

## 📦 Dependencies

Key dependencies used in this project:

```kotlin
// Jetpack Compose
androidx.compose.ui:ui
androidx.compose.material3:material3

// Room with SQLCipher
androidx.room:room-ktx
net.zetetic:android-database-sqlcipher

// Hilt
com.google.dagger:hilt-android

// Biometric
androidx.biometric:biometric

// Security Crypto
androidx.security:security-crypto
```

## 🤝 Contributing

This is a personal secure storage app. Feel free to fork and customize for your needs.

## ⚠️ Important Security Notes

1. **Backup**: This app does NOT sync data to cloud for security reasons
2. **Data Loss**: If you uninstall the app, all data is permanently lost
3. **Device Security**: App security depends on your device's lock screen security
4. **Root Access**: Rooted devices may compromise the security model

## 📄 License

This project is for educational and personal use.

## 🆘 Troubleshooting

### Build Errors

```bash
# Clean and rebuild
./gradlew clean
./gradlew build
```

### Biometric Issues

- Ensure device has fingerprint/face unlock enabled
- Check Settings > Security > Biometric authentication

### Database Issues

- Clear app data from device settings if experiencing corruption
- Note: This will delete all stored information

## 🎯 Recent Enhancements

### ✅ Implemented Features

1. **Favorites System**
   - Star/unstar cards for quick access
   - Dedicated favorites filter
   - Persisted across sessions

2. **Card Categories**
   - Separate credit and debit card types
   - Filter by category
   - Visual category indicators

3. **Expiry Tracking**
   - Automatic expiry detection
   - Warning indicators for cards expiring within 3 months
   - Visual alerts for expired cards
   - Filter to show only expiring cards

4. **Quick Copy**
   - Copy card numbers and CVV with one tap
   - Auto-clear clipboard after 30 seconds for security
   - Toast notifications for user feedback

5. **Screenshot Prevention**
   - Automatically blocks screenshots on card detail screen
   - Prevents data leakage through screen captures

6. **Password Generator**
   - Generate strong passwords (8-32 characters)
   - Customizable character sets (uppercase, lowercase, digits, special)
   - Real-time password strength indicator
   - One-tap regeneration

### 🔮 Future Enhancements

Suggestions for additional features:

1. **Secure Backup**: Encrypted cloud backup option
2. **Password Generator**: Built-in strong password generator ✅ IMPLEMENTED
3. **Auto-fill Integration**: Android Autofill Service integration
4. **Categories**: Organize items into custom categories ✅ IMPLEMENTED
5. **Secure Sharing**: Encrypted sharing with other users
6. **Audit Log**: Track when items were accessed
7. **Export/Import**: Encrypted export for device migration
8. **Debit Cards**: Separate section for debit cards ✅ IMPLEMENTED
9. **Bank Accounts**: Store account numbers securely
10. **Secure Notes**: Store any sensitive text information
11. **OTP Support**: Time-based one-time password support
12. **Multiple Vaults**: Separate vaults with different passwords
13. **Panic Mode**: Hidden/decoy vault feature
14. **Screen Security**: Block screenshots in sensitive screens ✅ IMPLEMENTED
15. **Card Scanner**: OCR for automatic card data entry
16. **Favorites**: Quick access to frequently used cards ✅ IMPLEMENTED
17. **Expiry Alerts**: Notifications for expiring cards ✅ IMPLEMENTED

## 📞 Support

For issues or questions, please check the troubleshooting section or review the code documentation.

---

**Remember**: This app provides security for your sensitive data. Always maintain a secure backup separately and never share your device unlock credentials.
