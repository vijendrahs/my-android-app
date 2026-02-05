# Add project specific ProGuard rules here.
-keep class com.securevault.** { *; }
-keepclassmembers class com.securevault.** { *; }
-dontwarn com.securevault.**

# Room
-keep class * extends androidx.room.RoomDatabase
-keep @androidx.room.Entity class *
-dontwarn androidx.room.paging.**

# SQLCipher - Critical for encrypted database
-keep class net.sqlcipher.** { *; }
-keep class net.sqlcipher.database.** { *; }

# Hilt
-keep class dagger.hilt.** { *; }
-keep class javax.inject.** { *; }
-keep class * extends dagger.hilt.android.lifecycle.HiltViewModel

# Biometric Authentication - Critical for security
-keep class androidx.biometric.** { *; }
-keep class android.hardware.biometrics.** { *; }
-keep interface androidx.biometric.BiometricPrompt$AuthenticationCallback { *; }

# Google ML Kit - Text Recognition for card scanner
-keep class com.google.mlkit.** { *; }
-keep class com.google.android.gms.internal.mlkit_vision_** { *; }
-dontwarn com.google.android.gms.internal.mlkit_vision_**

# CameraX - Required for card scanner
-keep class androidx.camera.** { *; }
-dontwarn androidx.camera.**

# Jetpack Compose Navigation - Preserve NavArgs
-keepnames class androidx.navigation.** { *; }
-keepnames class * extends androidx.navigation.Navigator
