package com.securevault.data.repository

import com.securevault.data.local.DocumentDao
import com.securevault.data.local.toDomain
import com.securevault.data.local.toEntity
import com.securevault.domain.model.Document
import com.securevault.util.CryptoManager
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DocumentRepository @Inject constructor(
    private val documentDao: DocumentDao,
    private val cryptoManager: CryptoManager
) {
    
    fun getAllDocuments(): Flow<List<Document>> {
        return documentDao.getAllDocuments().map { entities ->
            entities.map { entity ->
                entity.copy(
                    documentNumber = entity.documentNumber?.let { cryptoManager.decrypt(it) }
                ).toDomain()
            }
        }
    }
    
    suspend fun getDocumentById(id: Long): Document? {
        return documentDao.getDocumentById(id)?.let { entity ->
            entity.copy(
                documentNumber = entity.documentNumber?.let { cryptoManager.decrypt(it) }
            ).toDomain()
        }
    }
    
    fun getDocumentsByType(type: String): Flow<List<Document>> {
        return documentDao.getDocumentsByType(type).map { entities ->
            entities.map { entity ->
                entity.copy(
                    documentNumber = entity.documentNumber?.let { cryptoManager.decrypt(it) }
                ).toDomain()
            }
        }
    }
    
    fun getFavoriteDocuments(): Flow<List<Document>> {
        return documentDao.getFavoriteDocuments().map { entities ->
            entities.map { entity ->
                entity.copy(
                    documentNumber = entity.documentNumber?.let { cryptoManager.decrypt(it) }
                ).toDomain()
            }
        }
    }
    
    fun searchDocuments(query: String): Flow<List<Document>> {
        return documentDao.searchDocuments(query).map { entities ->
            entities.map { entity ->
                entity.copy(
                    documentNumber = entity.documentNumber?.let { cryptoManager.decrypt(it) }
                ).toDomain()
            }
        }
    }
    
    suspend fun insertDocument(document: Document): Long {
        val encryptedEntity = document.toEntity().copy(
            documentNumber = document.documentNumber?.let { cryptoManager.encrypt(it) }
        )
        return documentDao.insertDocument(encryptedEntity)
    }
    
    suspend fun updateDocument(document: Document) {
        // Fetch the original document to compare and avoid double encryption
        val originalEntity = documentDao.getDocumentById(document.id)
        
        if (originalEntity != null) {
            val originalDecrypted = originalEntity.copy(
                documentNumber = originalEntity.documentNumber?.let { cryptoManager.decrypt(it) }
            ).toDomain()
            
            // Only encrypt if document number changed, otherwise use original encrypted value
            val documentNumberToStore = if (document.documentNumber == originalDecrypted.documentNumber) {
                originalEntity.documentNumber  // Use original encrypted value
            } else {
                document.documentNumber?.let { cryptoManager.encrypt(it) }  // Encrypt new value
            }
            
            val updatedEntity = document.toEntity().copy(
                documentNumber = documentNumberToStore
            )
            
            documentDao.updateDocument(updatedEntity)
        } else {
            // New document or not found, encrypt normally
            val encryptedEntity = document.toEntity().copy(
                documentNumber = document.documentNumber?.let { cryptoManager.encrypt(it) }
            )
            documentDao.updateDocument(encryptedEntity)
        }
    }
    
    suspend fun deleteDocument(document: Document) {
        documentDao.deleteDocument(document.toEntity())
    }
    
    suspend fun deleteDocumentById(id: Long) {
        documentDao.deleteDocumentById(id)
    }
}
