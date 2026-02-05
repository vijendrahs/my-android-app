package com.securevault.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import net.sqlcipher.database.SQLiteDatabase
import net.sqlcipher.database.SupportFactory

@Database(
    entities = [CreditCardEntity::class, PersonalInfoEntity::class, DocumentEntity::class, CredentialEntity::class],
    version = 4,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class VaultDatabase : RoomDatabase() {
    
    abstract fun creditCardDao(): CreditCardDao
    abstract fun personalInfoDao(): PersonalInfoDao
    abstract fun documentDao(): DocumentDao
    abstract fun credentialDao(): CredentialDao
    
    companion object {
        private const val DATABASE_NAME = "secure_vault.db"
        
        @Volatile
        private var INSTANCE: VaultDatabase? = null
        
        fun getInstance(context: Context, passphrase: String): VaultDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = buildDatabase(context, passphrase)
                INSTANCE = instance
                instance
            }
        }
        
        private fun buildDatabase(context: Context, passphrase: String): VaultDatabase {
            val passphraseBytes = SQLiteDatabase.getBytes(passphrase.toCharArray())
            val factory = SupportFactory(passphraseBytes)
            
            return Room.databaseBuilder(
                context.applicationContext,
                VaultDatabase::class.java,
                DATABASE_NAME
            )
                .openHelperFactory(factory)
                .fallbackToDestructiveMigration()
                .build()
        }
    }
}
