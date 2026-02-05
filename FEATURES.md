# Secure Vault - Feature Summary

## 🆕 Version 3.0 Features (February 2026)

### 1. Card Scanner with OCR 📸
**What it does:**
- Scan physical cards using your camera
- Automatic extraction of card number, expiry date, and cardholder name
- Powered by Google ML Kit Text Recognition
- Real-time card detection and parsing

**How to use:**
- Tap the camera FAB on Home screen
- Grant camera permission when prompted
- Position card within the frame overlay
- App automatically detects and extracts card data
- Data pre-fills in Add Card screen

**Technical Implementation:**
- CameraX for camera preview and capture
- ML Kit Text Recognition API
- Regex patterns for card number (16 digits), expiry (MM/YY), and name extraction
- Real-time image analysis with backpressure handling
- Automatic camera lifecycle management

---

### 2. Auto-Lock Timer ⏰
**What it does:**
- Automatically locks app after inactivity
- Configurable timeout options
- Protects data when app is in background
- DataStore for persistent settings

**How to use:**
- Go to Settings → Auto-Lock Timer
- Choose timeout: Immediately, 30s, 1min, 5min, 15min, or Never
- App locks automatically after selected time
- Must authenticate again to access

**Technical Implementation:**
- AutoLockManager using DataStore Preferences
- Background monitoring of last active time
- Lifecycle-aware tracking
- Options: 0s, 30s, 60s, 300s, 900s, -1 (never)
- Default: 1 minute

---

### 3. Document Storage 📄
**What it does:**
- Store IDs, licenses, insurance cards, and other documents
- 9 document types supported
- Encrypted document numbers and sensitive fields
- Expiry tracking for documents
- Favorites and search functionality

**How to use:**
- Add documents from Home screen
- Select document type (Driver's License, Passport, ID Card, etc.)
- Enter document number, issuer, issue/expiry dates
- View, edit, and search documents
- Favorite important documents

**Technical Implementation:**
- New DocumentEntity in Room database (v3)
- DocumentType enum with 9 types
- Encrypted document numbers using CryptoManager
- DocumentDao with full CRUD operations
- Expiry tracking with isExpired() and isExpiringSoon() extensions

**Supported Document Types:**
- Driver's License
- Passport
- ID Card
- Health Insurance
- Vehicle Insurance
- Social Security
- Membership Card
- Loyalty Card
- Other

---

### 4. Android Autofill Service 🔐
**What it does:**
- System-wide autofill for credit card fields
- Integrates with Android Autofill Framework
- Secure access requiring authentication
- Works in apps and browsers

**How to use:**
- Go to Android Settings → System → Languages & input → Autofill service
- Select "Secure Vault" as autofill provider
- When filling forms, tap autofill suggestion
- Authenticate with biometric
- Card data auto-fills securely

**Technical Implementation:**
- VaultAutofillService extending AutofillService
- Parses AssistStructure to detect card fields
- Supports autofill hints: cc-number, cc-exp, cc-csc, cc-name
- Security-first: requires authentication for sensitive data
- Registered in AndroidManifest with proper permissions

---

## 🌟 Version 2.0 Features (February 2026)

### 1. Favorites System ⭐
**What it does:**
- Mark any card as a favorite with a single tap
- Quick access filter for favorite cards only
- Visual star indicator on card items
- Persisted across app sessions

**How to use:**
- Tap the star icon on any card (Home screen or Detail screen)
- Use the "Favorites" filter chip to view only favorited cards
- Remove from favorites by tapping the star again

**Technical Implementation:**
- Added `isFavorite: Boolean` field to CreditCardEntity
- New database query `getFavoriteCards()`
- Toggle functionality in repository and ViewModel
- UI updates in real-time using Kotlin Flow

---

### 2. Card Categories 💳
**What it does:**
- Separate credit cards from debit cards
- Filter view by card type
- Visual category badges on cards
- Category selection during card creation

**How to use:**
- Select "CREDIT" or "DEBIT" when adding a new card
- Use filter chips to view only credit or debit cards
- Category displayed on card items and detail screen

**Technical Implementation:**
- New `CardCategory` enum (CREDIT, DEBIT)
- Added `category: String` field to database
- Category-based filtering in DAO queries
- Dropdown selector in Add Card screen

---

### 3. Expiry Tracking & Warnings ⚠️
**What it does:**
- Automatically detects card expiry dates
- Shows warning icon for cards expiring within 3 months
- Error indicator for expired cards
- Dedicated filter for expiring cards
- Color-coded expiry dates

**How to use:**
- Yellow warning icon = expiring within 3 months
- Red warning icon = already expired
- Tap "Expiring Soon" filter to see all cards needing renewal
- Expiry date highlighted in red on detail screen if expired

**Technical Implementation:**
- Extension functions: `isExpired()` and `isExpiringSoon()`
- Uses `java.time.temporal.ChronoUnit` for date calculations
- Visual indicators using Material Design icons
- Real-time validation on card display

---

### 4. Quick Copy with Auto-Clear 📋
**What it does:**
- One-tap copy for card numbers and CVV
- Automatic clipboard clearing after 30 seconds (card number) or 15 seconds (CVV)
- Toast notifications confirming copy action
- Enhanced security through temporary clipboard access

**How to use:**
- Open card details
- Tap the copy icon next to card number or CVV
- Data is copied to clipboard
- Paste within 30 seconds (automatically cleared after)
- Snackbar shows countdown

**Technical Implementation:**
- `ClipboardUtil` with auto-clear using Handler
- Configurable clear timeouts
- Snackbar feedback with SnackbarHostState
- Card number: 30s timeout
- CVV: 15s timeout (shorter for higher security)

---

### 5. Screenshot Prevention 🔒
**What it does:**
- Automatically blocks screenshots on sensitive screens
- Prevents screen recording
- Protects against data leakage
- No user action required

**How to use:**
- Protection is automatic on Card Detail screen
- No configuration needed
- Works on Android 5.0+

**Technical Implementation:**
- `PreventScreenshots()` Composable
- Sets `WindowManager.LayoutParams.FLAG_SECURE`
- Applied in CardDetailScreen
- Automatically removed when leaving screen
- Uses `DisposableEffect` for cleanup

---

### 6. Password Generator 🔐
**What it does:**
- Generate cryptographically secure passwords
- Customizable length (8-32 characters)
- Include/exclude character types (uppercase, lowercase, digits, special)
- Real-time strength indicator
- One-tap regeneration

**How to use:**
- Tap "Generate" when entering CVV or other password fields
- Adjust length slider
- Toggle character types
- See strength indicator (Weak/Medium/Strong/Very Strong)
- Tap "Regenerate" for new password
- Tap "Use Password" to apply

**Technical Implementation:**
- `PasswordGenerator` utility with `SecureRandom`
- Character pools for each type
- `calculateStrength()` algorithm based on:
  - Length (8+, 12+, 16+)
  - Character diversity
  - Mix of character types
- Visual strength indicator using `LinearProgressIndicator`
- Color-coded: Red (Weak) → Orange (Medium) → Blue (Strong/Very Strong)

---

### 7. Enhanced Filtering 🔍
**What it does:**
- Multiple filter options via chips
- Combine with search functionality
- Persistent filter selection
- Visual feedback for active filters

**Filter Options:**
- **All** - Show all cards
- **Favorites** - Only starred cards
- **Credit Cards** - Only credit cards
- **Debit Cards** - Only debit cards
- **Expiring Soon** - Cards expiring within 3 months or already expired

**Technical Implementation:**
- `LazyRow` with `FilterChip` components
- State management with `remember`
- Combined filtering logic in HomeScreen
- Works alongside search functionality

---

## 📊 Database Schema Updates

### CreditCardEntity Changes
```kotlin
@Entity(tableName = "credit_cards")
data class CreditCardEntity(
    // ... existing fields ...
    val isFavorite: Boolean = false,      // NEW
    val category: String = "CREDIT",       // NEW (CREDIT/DEBIT)
    // ... existing fields ...
)
```

**Migration Strategy:**
- Database version bumped from 1 to 2
- Uses `fallbackToDestructiveMigration()` for development
- Production apps should implement proper migrations

---

## 🎨 UI/UX Improvements

### Home Screen
- Filter chips row for quick filtering
- Star icons on card items
- Category badges on cards
- Expiry warning indicators
- Enhanced card item layout with more information

### Card Detail Screen
- Copy buttons for sensitive fields
- Favorite toggle in app bar
- Screenshot prevention indicator
- Category display
- Expiry status alerts
- Improved information layout

### Add Card Screen
- Category dropdown selector
- Better form organization
- Validation messages
- Support for all new fields

---

## 🔐 Security Enhancements

### Data Protection
1. **Screenshot Prevention**: FLAG_SECURE on sensitive screens
2. **Clipboard Auto-Clear**: Temporary clipboard access
3. **AES-256 Encryption**: All sensitive data encrypted
4. **SQLCipher**: Database-level encryption

### Best Practices Implemented
- Minimal data exposure time
- Explicit user actions for revealing data
- Visual feedback for security states
- Automatic security measures

---

## 📈 Performance Optimizations

- Flow-based reactive updates
- Efficient database queries with Room
- Lazy loading for card lists
- State hoisting for recomposition efficiency
- Memoization with `remember`

---

## 🧪 Testing Recommendations

### Manual Testing Checklist
- [ ] Add cards with different categories
- [ ] Toggle favorites on multiple cards
- [ ] Test all filter combinations
- [ ] Verify expiry warnings for cards expiring in 1, 2, 3 months
- [ ] Test expired card indicators
- [ ] Copy card number and verify auto-clear
- [ ] Copy CVV and verify faster auto-clear (15s)
- [ ] Try taking screenshot on detail screen (should fail)
- [ ] Test password generator with all character type combinations
- [ ] Verify password strength indicator accuracy
- [ ] Test search combined with filters

### Edge Cases
- [ ] Cards expiring this month
- [ ] Cards expiring next month
- [ ] Already expired cards
- [ ] Cards with no nickname
- [ ] Very long card holder names
- [ ] Multiple cards from same bank

---

## 🔄 Migration Notes

### For Existing Users
If you have an existing database, you have two options:

1. **Development/Testing**: Current implementation uses `fallbackToDestructiveMigration()` which will clear all data and recreate database with new schema.

2. **Production**: Implement proper migration:
```kotlin
val MIGRATION_1_2 = object : Migration(1, 2) {
    override fun migrate(database: SupportSQLiteDatabase) {
        database.execSQL("ALTER TABLE credit_cards ADD COLUMN isFavorite INTEGER NOT NULL DEFAULT 0")
        database.execSQL("ALTER TABLE credit_cards ADD COLUMN category TEXT NOT NULL DEFAULT 'CREDIT'")
    }
}

// Add to database builder:
.addMigrations(MIGRATION_1_2)
```

---

## 📱 Supported Android Versions

- **Minimum SDK**: 26 (Android 8.0)
- **Target SDK**: 34 (Android 14)
- **Screenshot Prevention**: API 14+ (Ice Cream Sandwich)
- **Biometric**: API 23+ (Marshmallow)

---

## 🎯 Next Priority Features

Based on current implementation, recommended next steps:

1. **Settings Screen**
   - Auto-lock timeout configuration
   - Screenshot prevention toggle
   - Clipboard clear duration settings
   - Theme selection

2. **Backup/Export**
   - Encrypted JSON export
   - Import from backup file
   - Cloud backup option (Google Drive)

3. **Card Scanner**
   - ML Kit integration
   - OCR for card number extraction
   - Auto-fill form fields

4. **Additional Card Types**
   - Bank accounts
   - Secure notes
   - Login credentials
   - Identity documents

5. **Notifications**
   - Expiry reminders (30 days before)
   - Security alerts
   - Configurable notification preferences

---

## 💡 Development Tips

### Adding New Features
1. Start with domain model updates
2. Update database entities
3. Add repository methods
4. Implement in ViewModel
5. Create/update UI screens
6. Test thoroughly

### Code Organization
- Keep security utilities in `util/` package
- Use sealed classes for navigation
- Leverage Kotlin extension functions
- Follow Material Design 3 guidelines
- Use dependency injection consistently

### Performance Tips
- Use `LaunchedEffect` for side effects
- Avoid unnecessary recompositions
- Use `derivedStateOf` for computed values
- Implement proper Flow collection
- Profile with Android Studio Profiler

---

## 📞 Support & Contribution

This is an open-source educational project. Feel free to:
- Fork and customize
- Report issues
- Suggest features
- Submit pull requests
- Use for learning

**Remember**: Always prioritize security when handling sensitive data. This app implements industry-standard security practices, but no system is 100% secure. Users should maintain device security (strong lock screen, regular updates) and avoid rooted/jailbroken devices.

---

**Last Updated**: February 3, 2026  
**Version**: 2.0  
**Database Version**: 2
