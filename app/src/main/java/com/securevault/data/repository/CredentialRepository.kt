package com.securevault.data.repository

import com.securevault.data.local.CredentialDao
import com.securevault.data.local.toDomain
import com.securevault.data.local.toEntity
import com.securevault.domain.model.Credential
import com.securevault.util.CryptoManager
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CredentialRepository @Inject constructor(
    private val credentialDao: CredentialDao,
    private val cryptoManager: CryptoManager
) {
    
    fun getAllCredentials(): Flow<List<Credential>> {
        return credentialDao.getAllCredentials().map { entities ->
            entities.map { entity ->
                entity.copy(
                    username = cryptoManager.decrypt(entity.username),
                    password = cryptoManager.decrypt(entity.password)
                ).toDomain()
            }
        }
    }
    
    suspend fun getCredentialById(id: Long): Credential? {
        return credentialDao.getCredentialById(id)?.let { entity ->
            entity.copy(
                username = cryptoManager.decrypt(entity.username),
                password = cryptoManager.decrypt(entity.password)
            ).toDomain()
        }
    }
    
    fun getCredentialsByCategory(category: String): Flow<List<Credential>> {
        return credentialDao.getCredentialsByCategory(category).map { entities ->
            entities.map { entity ->
                entity.copy(
                    username = cryptoManager.decrypt(entity.username),
                    password = cryptoManager.decrypt(entity.password)
                ).toDomain()
            }
        }
    }
    
    fun getFavoriteCredentials(): Flow<List<Credential>> {
        return credentialDao.getFavoriteCredentials().map { entities ->
            entities.map { entity ->
                entity.copy(
                    username = cryptoManager.decrypt(entity.username),
                    password = cryptoManager.decrypt(entity.password)
                ).toDomain()
            }
        }
    }
    
    fun searchCredentials(query: String): Flow<List<Credential>> {
        return credentialDao.searchCredentials(query).map { entities ->
            entities.map { entity ->
                entity.copy(
                    username = cryptoManager.decrypt(entity.username),
                    password = cryptoManager.decrypt(entity.password)
                ).toDomain()
            }
        }
    }
    
    suspend fun insertCredential(credential: Credential): Long {
        val encryptedEntity = credential.copy(
            username = cryptoManager.encrypt(credential.username),
            password = cryptoManager.encrypt(credential.password)
        ).toEntity()
        return credentialDao.insertCredential(encryptedEntity)
    }
    
    suspend fun updateCredential(credential: Credential) {
        // Fetch the original credential to compare and avoid double encryption
        val originalEntity = credentialDao.getCredentialById(credential.id)
        
        if (originalEntity != null) {
            val originalDecrypted = originalEntity.copy(
                username = cryptoManager.decrypt(originalEntity.username),
                password = cryptoManager.decrypt(originalEntity.password)
            ).toDomain()
            
            // Only encrypt fields that changed, otherwise use original encrypted values
            val usernameToStore = if (credential.username == originalDecrypted.username) {
                originalEntity.username  // Use original encrypted value
            } else {
                cryptoManager.encrypt(credential.username)  // Encrypt new value
            }
            
            val passwordToStore = if (credential.password == originalDecrypted.password) {
                originalEntity.password  // Use original encrypted value
            } else {
                cryptoManager.encrypt(credential.password)  // Encrypt new value
            }
            
            val updatedEntity = credential.copy(
                username = usernameToStore,
                password = passwordToStore
            ).toEntity()
            
            credentialDao.updateCredential(updatedEntity)
        } else {
            // New credential or not found, encrypt normally
            val encryptedEntity = credential.copy(
                username = cryptoManager.encrypt(credential.username),
                password = cryptoManager.encrypt(credential.password)
            ).toEntity()
            credentialDao.updateCredential(encryptedEntity)
        }
    }
    
    suspend fun deleteCredential(credential: Credential) {
        credentialDao.deleteCredential(credential.toEntity())
    }
    
    suspend fun deleteCredentialById(id: Long) {
        credentialDao.deleteCredentialById(id)
    }
    
    suspend fun toggleFavorite(credential: Credential) {
        updateCredential(credential.copy(isFavorite = !credential.isFavorite))
    }
}
