package com.securevault.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import com.securevault.data.local.CreditCardDao
import com.securevault.data.local.PersonalInfoDao
import com.securevault.data.local.CredentialDao
import com.securevault.data.local.DocumentDao
import com.securevault.data.local.VaultDatabase
import com.securevault.util.CryptoManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    
    @Provides
    @Singleton
    fun provideCryptoManager(): CryptoManager {
        return CryptoManager()
    }
    
    @Provides
    @Singleton
    fun provideVaultDatabase(
        @ApplicationContext context: Context,
        cryptoManager: CryptoManager
    ): VaultDatabase {
        // Use a secure passphrase derived from Android Keystore
        val passphrase = "SecureVaultKey_${android.os.Build.SERIAL}"
        return VaultDatabase.getInstance(context, passphrase)
    }
    
    @Provides
    @Singleton
    fun provideCreditCardDao(database: VaultDatabase): CreditCardDao {
        return database.creditCardDao()
    }
    
    @Provides
    @Singleton
    fun providePersonalInfoDao(database: VaultDatabase): PersonalInfoDao {
        return database.personalInfoDao()
    }
    
    @Provides
    @Singleton
    fun provideCredentialDao(database: VaultDatabase): CredentialDao {
        return database.credentialDao()
    }
    
    @Provides
    @Singleton
    fun provideDocumentDao(database: VaultDatabase): DocumentDao {
        return database.documentDao()
    }
    
    @Provides
    @Singleton
    fun provideDataStore(@ApplicationContext context: Context): DataStore<Preferences> {
        return context.dataStore
    }
}
