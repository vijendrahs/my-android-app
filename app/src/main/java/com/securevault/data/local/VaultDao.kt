package com.securevault.data.local

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface CreditCardDao {
    @Query("SELECT * FROM credit_cards ORDER BY updatedAt DESC")
    fun getAllCards(): Flow<List<CreditCardEntity>>
    
    @Query("SELECT * FROM credit_cards WHERE id = :id")
    suspend fun getCardById(id: Long): CreditCardEntity?
    
    @Query("SELECT * FROM credit_cards WHERE cardHolderName LIKE '%' || :query || '%' OR bankName LIKE '%' || :query || '%' OR nickname LIKE '%' || :query || '%'")
    fun searchCards(query: String): Flow<List<CreditCardEntity>>
    
    @Query("SELECT * FROM credit_cards WHERE isFavorite = 1 ORDER BY updatedAt DESC")
    fun getFavoriteCards(): Flow<List<CreditCardEntity>>
    
    @Query("SELECT * FROM credit_cards WHERE category = :category ORDER BY updatedAt DESC")
    fun getCardsByCategory(category: String): Flow<List<CreditCardEntity>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCard(card: CreditCardEntity): Long
    
    @Update
    suspend fun updateCard(card: CreditCardEntity)
    
    @Delete
    suspend fun deleteCard(card: CreditCardEntity)
    
    @Query("DELETE FROM credit_cards WHERE id = :id")
    suspend fun deleteCardById(id: Long)
}

@Dao
interface PersonalInfoDao {
    @Query("SELECT * FROM personal_info ORDER BY updatedAt DESC")
    fun getAllInfo(): Flow<List<PersonalInfoEntity>>
    
    @Query("SELECT * FROM personal_info WHERE id = :id")
    suspend fun getInfoById(id: Long): PersonalInfoEntity?
    
    @Query("SELECT * FROM personal_info WHERE category = :category ORDER BY updatedAt DESC")
    fun getInfoByCategory(category: String): Flow<List<PersonalInfoEntity>>
    
    @Query("SELECT * FROM personal_info WHERE isFavorite = 1 ORDER BY updatedAt DESC")
    fun getFavorites(): Flow<List<PersonalInfoEntity>>
    
    @Query("SELECT * FROM personal_info WHERE title LIKE '%' || :query || '%'")
    fun searchInfo(query: String): Flow<List<PersonalInfoEntity>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertInfo(info: PersonalInfoEntity): Long
    
    @Update
    suspend fun updateInfo(info: PersonalInfoEntity)
    
    @Delete
    suspend fun deleteInfo(info: PersonalInfoEntity)
}

@Dao
interface DocumentDao {
    @Query("SELECT * FROM documents ORDER BY updatedAt DESC")
    fun getAllDocuments(): Flow<List<DocumentEntity>>
    
    @Query("SELECT * FROM documents WHERE id = :id")
    suspend fun getDocumentById(id: Long): DocumentEntity?
    
    @Query("SELECT * FROM documents WHERE documentType = :type ORDER BY updatedAt DESC")
    fun getDocumentsByType(type: String): Flow<List<DocumentEntity>>
    
    @Query("SELECT * FROM documents WHERE isFavorite = 1 ORDER BY updatedAt DESC")
    fun getFavoriteDocuments(): Flow<List<DocumentEntity>>
    
    @Query("SELECT * FROM documents WHERE title LIKE '%' || :query || '%' OR issuedBy LIKE '%' || :query || '%'")
    fun searchDocuments(query: String): Flow<List<DocumentEntity>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDocument(document: DocumentEntity): Long
    
    @Update
    suspend fun updateDocument(document: DocumentEntity)
    
    @Delete
    suspend fun deleteDocument(document: DocumentEntity)
    
    @Query("DELETE FROM documents WHERE id = :id")
    suspend fun deleteDocumentById(id: Long)
}

@Dao
interface CredentialDao {
    @Query("SELECT * FROM credentials ORDER BY updatedAt DESC")
    fun getAllCredentials(): Flow<List<CredentialEntity>>
    
    @Query("SELECT * FROM credentials WHERE id = :id")
    suspend fun getCredentialById(id: Long): CredentialEntity?
    
    @Query("SELECT * FROM credentials WHERE category = :category ORDER BY updatedAt DESC")
    fun getCredentialsByCategory(category: String): Flow<List<CredentialEntity>>
    
    @Query("SELECT * FROM credentials WHERE isFavorite = 1 ORDER BY updatedAt DESC")
    fun getFavoriteCredentials(): Flow<List<CredentialEntity>>
    
    @Query("SELECT * FROM credentials WHERE title LIKE '%' || :query || '%' OR website LIKE '%' || :query || '%' OR username LIKE '%' || :query || '%'")
    fun searchCredentials(query: String): Flow<List<CredentialEntity>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCredential(credential: CredentialEntity): Long
    
    @Update
    suspend fun updateCredential(credential: CredentialEntity)
    
    @Delete
    suspend fun deleteCredential(credential: CredentialEntity)
    
    @Query("DELETE FROM credentials WHERE id = :id")
    suspend fun deleteCredentialById(id: Long)
}
