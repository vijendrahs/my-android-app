package com.securevault.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverter
import com.securevault.domain.model.CardType
import com.securevault.domain.model.CreditCard
import com.securevault.domain.model.InfoCategory
import com.securevault.domain.model.PersonalInfo
import com.securevault.domain.model.Document
import com.securevault.domain.model.DocumentType
import com.securevault.domain.model.LocalDate
import com.securevault.domain.model.Credential
import com.securevault.domain.model.CredentialCategory
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId

@Entity(tableName = "credit_cards")
data class CreditCardEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val cardHolderName: String,
    val cardNumber: String, // Will be encrypted
    val expiryMonth: Int,
    val expiryYear: Int,
    val cvv: String, // Will be encrypted
    val cardType: String,
    val bankName: String,
    val nickname: String?,
    val notes: String?,
    val isFavorite: Boolean = false,
    val category: String = "CREDIT", // CREDIT, DEBIT
    val createdAt: Long,
    val updatedAt: Long
)

@Entity(tableName = "personal_info")
data class PersonalInfoEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val category: String,
    val fields: String, // JSON string of encrypted fields
    val notes: String?,
    val isFavorite: Boolean,
    val createdAt: Long,
    val updatedAt: Long
)

@Entity(tableName = "documents")
data class DocumentEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val documentType: String,
    val documentNumber: String?, // Will be encrypted
    val issuedBy: String?,
    val issueYear: Int?,
    val issueMonth: Int?,
    val issueDay: Int?,
    val expiryYear: Int?,
    val expiryMonth: Int?,
    val expiryDay: Int?,
    val notes: String?,
    val isFavorite: Boolean = false,
    val createdAt: Long,
    val updatedAt: Long
)

@Entity(tableName = "credentials")
data class CredentialEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val username: String, // Will be encrypted
    val password: String, // Will be encrypted
    val website: String?,
    val category: String,
    val notes: String?,
    val isFavorite: Boolean = false,
    val createdAt: Long,
    val updatedAt: Long
)

class Converters {
    @TypeConverter
    fun fromTimestamp(value: Long?): LocalDateTime? {
        return value?.let {
            LocalDateTime.ofInstant(Instant.ofEpochMilli(it), ZoneId.systemDefault())
        }
    }

    @TypeConverter
    fun dateToTimestamp(date: LocalDateTime?): Long? {
        return date?.atZone(ZoneId.systemDefault())?.toInstant()?.toEpochMilli()
    }
}

// Extension functions for mapping
fun CreditCardEntity.toDomain(): CreditCard {
    return CreditCard(
        id = id,
        cardHolderName = cardHolderName,
        cardNumber = cardNumber,
        expiryMonth = expiryMonth,
        expiryYear = expiryYear,
        cvv = cvv,
        cardType = CardType.valueOf(cardType),
        bankName = bankName,
        nickname = nickname,
        notes = notes,
        isFavorite = isFavorite,
        category = com.securevault.domain.model.CardCategory.valueOf(category),
        createdAt = LocalDateTime.ofInstant(Instant.ofEpochMilli(createdAt), ZoneId.systemDefault()),
        updatedAt = LocalDateTime.ofInstant(Instant.ofEpochMilli(updatedAt), ZoneId.systemDefault())
    )
}

fun CreditCard.toEntity(): CreditCardEntity {
    return CreditCardEntity(
        id = id,
        cardHolderName = cardHolderName,
        cardNumber = cardNumber,
        expiryMonth = expiryMonth,
        expiryYear = expiryYear,
        cvv = cvv,
        cardType = cardType.name,
        bankName = bankName,
        nickname = nickname,
        notes = notes,
        isFavorite = isFavorite,
        category = category.name,
        createdAt = createdAt.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli(),
        updatedAt = updatedAt.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()
    )
}

fun PersonalInfoEntity.toDomain(fieldsMap: Map<String, String>): PersonalInfo {
    return PersonalInfo(
        id = id,
        title = title,
        category = InfoCategory.valueOf(category),
        fields = fieldsMap,
        notes = notes,
        isFavorite = isFavorite,
        createdAt = LocalDateTime.ofInstant(Instant.ofEpochMilli(createdAt), ZoneId.systemDefault()),
        updatedAt = LocalDateTime.ofInstant(Instant.ofEpochMilli(updatedAt), ZoneId.systemDefault())
    )
}

fun DocumentEntity.toDomain(): Document {
    return Document(
        id = id,
        title = title,
        documentType = DocumentType.valueOf(documentType),
        documentNumber = documentNumber,
        issuedBy = issuedBy,
        issueDate = if (issueYear != null && issueMonth != null && issueDay != null) 
            LocalDate(issueYear, issueMonth, issueDay) else null,
        expiryDate = if (expiryYear != null && expiryMonth != null && expiryDay != null) 
            LocalDate(expiryYear, expiryMonth, expiryDay) else null,
        notes = notes,
        isFavorite = isFavorite,
        createdAt = LocalDateTime.ofInstant(Instant.ofEpochMilli(createdAt), ZoneId.systemDefault()),
        updatedAt = LocalDateTime.ofInstant(Instant.ofEpochMilli(updatedAt), ZoneId.systemDefault())
    )
}

fun Document.toEntity(): DocumentEntity {
    return DocumentEntity(
        id = id,
        title = title,
        documentType = documentType.name,
        documentNumber = documentNumber,
        issuedBy = issuedBy,
        issueYear = issueDate?.year,
        issueMonth = issueDate?.month,
        issueDay = issueDate?.day,
        expiryYear = expiryDate?.year,
        expiryMonth = expiryDate?.month,
        expiryDay = expiryDate?.day,
        notes = notes,
        isFavorite = isFavorite,
        createdAt = createdAt.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli(),
        updatedAt = updatedAt.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()
    )
}

fun CredentialEntity.toDomain(): Credential {
    return Credential(
        id = id,
        title = title,
        username = username,
        password = password,
        website = website,
        category = CredentialCategory.valueOf(category),
        notes = notes,
        isFavorite = isFavorite,
        createdAt = LocalDateTime.ofInstant(Instant.ofEpochMilli(createdAt), ZoneId.systemDefault()),
        updatedAt = LocalDateTime.ofInstant(Instant.ofEpochMilli(updatedAt), ZoneId.systemDefault())
    )
}

fun Credential.toEntity(): CredentialEntity {
    return CredentialEntity(
        id = id,
        title = title,
        username = username,
        password = password,
        website = website,
        category = category.name,
        notes = notes,
        isFavorite = isFavorite,
        createdAt = createdAt.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli(),
        updatedAt = updatedAt.atZone(ZoneId.systemDefault()).toInstant().toEpochMilli()
    )
}
