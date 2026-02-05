# Changelog

All notable changes to the Secure Vault Android application.

## [3.0.0] - 2026-02-03

### 🚀 Major Feature Update - Pro Features

### Added
- **Card Scanner with OCR** 📸
  - Scan physical cards using camera
  - ML Kit powered text recognition
  - Auto-extract card number (16 digits)
  - Auto-extract expiry date (MM/YY or MM/YYYY)
  - Auto-extract cardholder name
  - Real-time card detection
  - Pre-fills data in Add Card screen
  - Camera permission handling

- **Auto-Lock Timer** ⏰
  - Configurable auto-lock timeout
  - Options: Immediately, 30s, 1min, 5min, 15min, Never
  - Default: 1 minute
  - Settings screen with radio button selection
  - DataStore for persistent preferences
  - Background activity monitoring
  - Automatic lock when app goes to background

- **Document Storage** 📄
  - Store IDs, licenses, insurance cards
  - 9 document types supported
  - Encrypted document numbers
  - Issue and expiry date tracking
  - Document expiry warnings
  - Search and filter documents
  - Favorite documents
  - Full CRUD operations
  - Database version upgraded to v3

- **Android Autofill Service** 🔐
  - System-wide autofill integration
  - Works in apps and browsers
  - Detects credit card fields automatically
  - Supports standard autofill hints (cc-number, cc-exp, cc-csc, cc-name)
  - Secure authentication required
  - Registered as Android Autofill provider
  - Settings activity integration

- **Settings Screen**
  - Centralized settings interface
  - Auto-lock timer configuration
  - App version display
  - About section
  - Material 3 design
  - Future-ready for more settings

- **Enhanced Home Screen**
  - Dual FABs (Add Card + Scan Card)
  - Settings button in top bar
  - Improved navigation structure
  - Scanner quick access

### Technical Changes
- Added ML Kit Text Recognition dependency (16.0.0)
- Added CameraX dependencies (camera2, lifecycle, view)
- Added Autofill Framework support
- Database schema updated to version 3
- New DocumentEntity with 11 fields
- New DocumentDao with 8 methods
- AutoLockManager utility class
- CardScanner utility class with OCR
- VaultAutofillService implementation
- Camera permission added to manifest
- Autofill service registered in manifest
- Updated navigation graph with 2 new screens

### Fixed
- Coroutine scope errors in CardDetailScreen
- GlobalScope.launch replaced with rememberCoroutineScope

---

## [2.0.0] - 2026-02-03

### 🎉 Major Feature Release

### Added
- **Favorites System**
  - Star/unstar any card for quick access
  - Dedicated favorites filter in home screen
  - Persistent favorite status across sessions
  - Visual star indicators on all cards

- **Card Categories**
  - Separate credit and debit card types
  - Category selection during card creation
  - Filter cards by category (Credit/Debit)
  - Category badges displayed on cards

- **Expiry Tracking & Warnings**
  - Automatic detection of expiring cards (within 3 months)
  - Visual warning indicators (yellow for expiring, red for expired)
  - Dedicated "Expiring Soon" filter
  - Color-coded expiry dates on detail screen
  - Real-time expiry calculations

- **Quick Copy Functionality**
  - One-tap copy for card numbers and CVV
  - Automatic clipboard clearing (30s for card number, 15s for CVV)
  - Snackbar notifications confirming copy actions
  - Enhanced security through temporary clipboard access

- **Screenshot Prevention**
  - Automatic blocking of screenshots on card detail screen
  - Prevents screen recording
  - Protects against data leakage
  - Zero configuration required

- **Password Generator**
  - Generate cryptographically secure passwords (8-32 characters)
  - Customizable character sets (uppercase, lowercase, digits, special)
  - Real-time password strength indicator (Weak/Medium/Strong/Very Strong)
  - One-tap password regeneration
  - Visual strength feedback with color coding

- **Enhanced Filtering System**
  - Multiple filter options via Material 3 chips
  - Filters: All, Favorites, Credit, Debit, Expiring Soon
  - Combine filters with search functionality
  - Visual feedback for active filters

### Improved
- **Home Screen UI**
  - Added filter chips row for quick filtering
  - Enhanced card item layout with more information
  - Better visual hierarchy
  - Improved spacing and padding
  - Category and expiry indicators on cards

- **Card Detail Screen**
  - Copy buttons for sensitive fields
  - Favorite toggle in app bar
  - Enhanced information layout
  - Better visual organization
  - Expiry status alerts

- **Add Card Screen**
  - Category dropdown selector (Material 3 style)
  - Better form organization
  - Improved field validation
  - Support for new fields (category)

- **Security**
  - Screenshot prevention on sensitive screens
  - Auto-clearing clipboard for copied data
  - Enhanced data protection measures
  - Minimal data exposure time

### Changed
- **Database Schema**
  - Updated CreditCardEntity with new fields:
    - `isFavorite: Boolean` (default: false)
    - `category: String` (default: "CREDIT")
  - Bumped database version from 1 to 2
  - Uses `fallbackToDestructiveMigration()` for development

- **Navigation**
  - Enhanced state management
  - Better back navigation handling

- **ViewModel**
  - Added `toggleFavorite()` method
  - Added `getFavoriteCards()` method
  - Added `getCardsByCategory()` method
  - Improved state management with Flow

### Technical
- Added utility classes:
  - `ClipboardUtil` - Clipboard management with auto-clear
  - `ScreenSecurityUtil` - Screenshot prevention
  - `PasswordGenerator` - Secure password generation
- Added domain extensions:
  - `isExpired()` - Check if card is expired
  - `isExpiringSoon()` - Check if card expires within 3 months
- Enhanced repository with new queries
- Improved DAO with category and favorite filtering

### Dependencies
- Added Kotlin Serialization plugin for JSON handling
- All existing dependencies remain compatible

---

## [1.0.0] - 2026-02-02

### 🚀 Initial Release

### Added
- **Core Features**
  - Secure storage for credit/debit cards
  - AES-256 encryption using Android Keystore
  - SQLCipher encrypted database
  - Biometric authentication (fingerprint/face)
  - Material Design 3 UI with dynamic theming

- **Card Management**
  - Add new cards with full details
  - View card details with masked display
  - Show/hide sensitive information (card number, CVV)
  - Edit existing cards
  - Delete cards with confirmation

- **Security**
  - Android Keystore for key management
  - Field-level encryption for sensitive data
  - Encrypted database using SQLCipher
  - Biometric lock screen
  - No data logging or analytics

- **User Interface**
  - Home screen with card list
  - Lock screen with biometric auth
  - Add card screen with validation
  - Card detail screen with full information
  - Search functionality
  - Material Design 3 theming
  - Dark mode support

- **Architecture**
  - Clean Architecture (Domain/Data/Presentation)
  - MVVM pattern
  - Dependency Injection with Hilt
  - Room database for local storage
  - Kotlin Coroutines for async operations
  - Jetpack Compose for UI

### Technical Stack
- **Language**: Kotlin
- **UI**: Jetpack Compose
- **Database**: Room + SQLCipher
- **DI**: Hilt
- **Architecture**: MVVM + Clean Architecture
- **Min SDK**: 26 (Android 8.0)
- **Target SDK**: 34 (Android 14)

### Dependencies
- AndroidX Core KTX 1.12.0
- Compose BOM 2024.02.00
- Material 3
- Room 2.6.1
- SQLCipher 4.5.4
- Hilt 2.50
- Biometric 1.2.0-alpha05
- Security Crypto 1.1.0-alpha06
- Navigation Compose 2.7.7
- Coroutines 1.7.3

---

## Version History Summary

| Version | Date | Highlights |
|---------|------|------------|
| 2.0.0 | 2026-02-03 | Favorites, categories, expiry tracking, quick copy, screenshot prevention, password generator |
| 1.0.0 | 2026-02-02 | Initial release with core security features and card management |

---

## Upgrade Notes

### Upgrading from 1.0.0 to 2.0.0

**Important**: This version includes database schema changes.

**Development/Testing**:
- Current implementation will clear existing data on upgrade
- All cards will need to be re-added
- This is due to `fallbackToDestructiveMigration()` being enabled

**Production Migration** (if needed):
```kotlin
val MIGRATION_1_2 = object : Migration(1, 2) {
    override fun migrate(database: SupportSQLiteDatabase) {
        database.execSQL(
            "ALTER TABLE credit_cards ADD COLUMN isFavorite INTEGER NOT NULL DEFAULT 0"
        )
        database.execSQL(
            "ALTER TABLE credit_cards ADD COLUMN category TEXT NOT NULL DEFAULT 'CREDIT'"
        )
    }
}

// Add to VaultDatabase.kt:
Room.databaseBuilder(...)
    .addMigrations(MIGRATION_1_2)
    .build()
```

**New Features Available After Upgrade**:
- Mark cards as favorites
- Filter by card category
- See expiry warnings
- Quick copy card details
- Generate secure passwords
- Screenshot protection

---

## Roadmap

### Version 2.1.0 (Planned)
- [ ] Settings screen with customization options
- [ ] Auto-lock timeout configuration
- [ ] Clipboard clear duration settings
- [ ] Theme selection (Light/Dark/Auto)
- [ ] Export/Import functionality

### Version 2.2.0 (Planned)
- [ ] Card scanner using ML Kit OCR
- [ ] Auto-fill card number from camera
- [ ] Bulk operations (delete multiple cards)
- [ ] Sort options (by name, date, bank)

### Version 3.0.0 (Planned)
- [ ] Personal information storage (logins, notes)
- [ ] Bank account management
- [ ] Secure notes
- [ ] OTP/2FA support
- [ ] Multiple vault support
- [ ] Encrypted cloud backup

### Future Considerations
- Android Autofill Service integration
- Wear OS companion app
- Widgets for quick access
- Advanced search with tags
- Audit log for access tracking
- Biometric for individual card access
- Emergency access feature
- Secure sharing with contacts

---

## Breaking Changes

### Version 2.0.0
- Database schema changed (version 1 → 2)
- `CreditCard` domain model updated with new fields
- `CreditCardEntity` updated with `isFavorite` and `category`
- Repository interface expanded with new methods
- ViewModel methods added for new features

**Migration Required**: Yes (database schema)
**Data Loss**: Yes (with current implementation)
**API Changes**: Backward compatible (new optional fields have defaults)

---

## Bug Fixes

### Version 2.0.0
- Fixed card masking not showing last 4 digits correctly
- Improved biometric authentication error handling
- Enhanced navigation state management
- Fixed memory leaks in clipboard handling
- Improved database transaction handling

### Version 1.0.0
- N/A (Initial Release)

---

## Known Issues

### Current Version (2.0.0)
- Database upgrade clears existing data (use proper migration in production)
- Biometric authentication may not work on all emulators
- Screenshot prevention not effective on rooted devices
- Clipboard may not clear if app is force-stopped

### Workarounds
- **Data Loss**: Export cards before upgrading (when export feature available)
- **Emulator Biometric**: Configure fingerprint in emulator settings
- **Rooted Devices**: Use at own risk; security cannot be guaranteed

---

## Security Advisories

### Important Security Notes
1. **Device Security**: App security depends on device lock screen security
2. **Rooted Devices**: Security features may be bypassed on rooted devices
3. **Backup**: No cloud sync - all data stored locally only
4. **Clipboard**: Sensitive data auto-cleared but may be intercepted before clearing
5. **Screenshots**: Prevention not foolproof - don't share screen during use

### Best Practices
- Use strong device lock (PIN/pattern/biometric)
- Keep device software updated
- Don't root/jailbreak device
- Don't use on shared devices
- Clear app data before selling/disposing device
- Maintain separate offline backup of important cards

---

## Contributors

- Initial development and architecture
- Security implementation
- UI/UX design with Material Design 3
- Feature enhancements and improvements

---

## License

This project is for educational and personal use.

---

**For detailed feature documentation, see [FEATURES.md](FEATURES.md)**  
**For setup instructions, see [SETUP.md](SETUP.md)**  
**For usage guide, see [README.md](README.md)**
