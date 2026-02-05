# Secure Vault - Android Application

## Project Overview
This is a secure Android application for storing sensitive information like credit cards, debit cards, and personal data with industry-standard encryption.

## Tech Stack
- **Language**: Kotlin
- **UI**: Jetpack Compose with Material Design 3
- **Database**: Room with SQLCipher for encryption
- **Security**: Android Keystore, AES-256 encryption, Biometric authentication
- **Architecture**: MVVM with Clean Architecture
- **DI**: Hilt for dependency injection

## Security Features
- AES-256 encryption for all stored data
- Android Keystore for secure key management
- Biometric authentication (fingerprint/face)
- Encrypted database using SQLCipher
- Auto-lock on app backgrounding
- No data logging or analytics

## Development Guidelines
- Follow Material Design 3 guidelines
- Use Jetpack Compose for all UI
- Implement proper error handling
- Write clean, maintainable code
- Follow SOLID principles
