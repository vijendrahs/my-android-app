package com.securevault.data.repository

import com.securevault.data.local.CreditCardDao
import com.securevault.data.local.PersonalInfoDao
import com.securevault.data.local.toDomain
import com.securevault.data.local.toEntity
import com.securevault.domain.model.CreditCard
import com.securevault.domain.model.PersonalInfo
import com.securevault.util.CryptoManager
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.json.Json
import kotlinx.serialization.encodeToString
import kotlinx.serialization.decodeFromString
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class VaultRepository @Inject constructor(
    private val creditCardDao: CreditCardDao,
    private val personalInfoDao: PersonalInfoDao,
    private val cryptoManager: CryptoManager
) {
    
    // Credit Card operations
    fun getAllCards(): Flow<List<CreditCard>> {
        return creditCardDao.getAllCards().map { entities ->
            entities.map { entity ->
                entity.copy(
                    cardNumber = cryptoManager.decrypt(entity.cardNumber),
                    cvv = cryptoManager.decrypt(entity.cvv)
                ).toDomain()
            }
        }
    }
    
    suspend fun getCardById(id: Long): CreditCard? {
        return creditCardDao.getCardById(id)?.let { entity ->
            entity.copy(
                cardNumber = cryptoManager.decrypt(entity.cardNumber),
                cvv = cryptoManager.decrypt(entity.cvv)
            ).toDomain()
        }
    }
    
    fun searchCards(query: String): Flow<List<CreditCard>> {
        return creditCardDao.searchCards(query).map { entities ->
            entities.map { entity ->
                entity.copy(
                    cardNumber = cryptoManager.decrypt(entity.cardNumber),
                    cvv = cryptoManager.decrypt(entity.cvv)
                ).toDomain()
            }
        }
    }
    
    suspend fun insertCard(card: CreditCard): Long {
        val encryptedEntity = card.copy(
            cardNumber = cryptoManager.encrypt(card.cardNumber),
            cvv = cryptoManager.encrypt(card.cvv)
        ).toEntity()
        return creditCardDao.insertCard(encryptedEntity)
    }
    
    suspend fun updateCard(card: CreditCard) {
        val encryptedEntity = card.copy(
            cardNumber = cryptoManager.encrypt(card.cardNumber),
            cvv = cryptoManager.encrypt(card.cvv)
        ).toEntity()
        creditCardDao.updateCard(encryptedEntity)
    }
    
    suspend fun deleteCard(card: CreditCard) {
        creditCardDao.deleteCard(card.toEntity())
    }
    
    suspend fun deleteCardById(id: Long) {
        creditCardDao.deleteCardById(id)
    }
    
    fun getFavoriteCards(): Flow<List<CreditCard>> {
        return creditCardDao.getFavoriteCards().map { entities ->
            entities.map { entity ->
                entity.copy(
                    cardNumber = cryptoManager.decrypt(entity.cardNumber),
                    cvv = cryptoManager.decrypt(entity.cvv)
                ).toDomain()
            }
        }
    }
    
    fun getCardsByCategory(category: String): Flow<List<CreditCard>> {
        return creditCardDao.getCardsByCategory(category).map { entities ->
            entities.map { entity ->
                entity.copy(
                    cardNumber = cryptoManager.decrypt(entity.cardNumber),
                    cvv = cryptoManager.decrypt(entity.cvv)
                ).toDomain()
            }
        }
    }
    
    suspend fun toggleFavorite(cardId: Long) {
        val card = creditCardDao.getCardById(cardId)
        card?.let {
            val updated = it.copy(
                isFavorite = !it.isFavorite,
                updatedAt = System.currentTimeMillis()
            )
            creditCardDao.updateCard(updated)
        }
    }
    
    // Personal Info operations
    fun getAllInfo(): Flow<List<PersonalInfo>> {
        return personalInfoDao.getAllInfo().map { entities ->
            entities.map { entity ->
                val decryptedFields = try {
                    val encryptedMap = Json.decodeFromString<Map<String, String>>(entity.fields)
                    encryptedMap.mapValues { cryptoManager.decrypt(it.value) }
                } catch (e: Exception) {
                    emptyMap()
                }
                entity.toDomain(decryptedFields)
            }
        }
    }
    
    suspend fun getInfoById(id: Long): PersonalInfo? {
        return personalInfoDao.getInfoById(id)?.let { entity ->
            val decryptedFields = try {
                val encryptedMap = Json.decodeFromString<Map<String, String>>(entity.fields)
                encryptedMap.mapValues { cryptoManager.decrypt(it.value) }
            } catch (e: Exception) {
                emptyMap()
            }
            entity.toDomain(decryptedFields)
        }
    }
    
    fun getInfoByCategory(category: String): Flow<List<PersonalInfo>> {
        return personalInfoDao.getInfoByCategory(category).map { entities ->
            entities.map { entity ->
                val decryptedFields = try {
                    val encryptedMap = Json.decodeFromString<Map<String, String>>(entity.fields)
                    encryptedMap.mapValues { cryptoManager.decrypt(it.value) }
                } catch (e: Exception) {
                    emptyMap()
                }
                entity.toDomain(decryptedFields)
            }
        }
    }
    
    suspend fun insertInfo(info: PersonalInfo): Long {
        val encryptedFields = info.fields.mapValues { cryptoManager.encrypt(it.value) }
        val fieldsJson = Json.encodeToString(encryptedFields)
        
        val entity = com.securevault.data.local.PersonalInfoEntity(
            id = info.id,
            title = info.title,
            category = info.category.name,
            fields = fieldsJson,
            notes = info.notes,
            isFavorite = info.isFavorite,
            createdAt = info.createdAt.atZone(java.time.ZoneId.systemDefault()).toInstant().toEpochMilli(),
            updatedAt = info.updatedAt.atZone(java.time.ZoneId.systemDefault()).toInstant().toEpochMilli()
        )
        return personalInfoDao.insertInfo(entity)
    }
    
    suspend fun deleteInfo(info: PersonalInfo) {
        val entity = com.securevault.data.local.PersonalInfoEntity(
            id = info.id,
            title = info.title,
            category = info.category.name,
            fields = "",
            notes = info.notes,
            isFavorite = info.isFavorite,
            createdAt = info.createdAt.atZone(java.time.ZoneId.systemDefault()).toInstant().toEpochMilli(),
            updatedAt = info.updatedAt.atZone(java.time.ZoneId.systemDefault()).toInstant().toEpochMilli()
        )
        personalInfoDao.deleteInfo(entity)
    }
}
