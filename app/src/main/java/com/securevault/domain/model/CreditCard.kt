package com.securevault.domain.model

import java.time.LocalDateTime

data class CreditCard(
    val id: Long = 0,
    val cardHolderName: String,
    val cardNumber: String,
    val expiryMonth: Int,
    val expiryYear: Int,
    val cvv: String,
    val cardType: CardType,
    val bankName: String,
    val nickname: String? = null,
    val notes: String? = null,
    val isFavorite: Boolean = false,
    val category: CardCategory = CardCategory.CREDIT,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now()
)

enum class CardCategory {
    CREDIT,
    DEBIT
}

enum class CardType {
    VISA,
    MASTERCARD,
    AMEX,
    DISCOVER,
    RUPAY,
    OTHER
}

fun String.toCardType(): CardType {
    return when {
        startsWith("4") -> CardType.VISA
        startsWith("5") -> CardType.MASTERCARD
        startsWith("3") -> CardType.AMEX
        startsWith("6") -> CardType.DISCOVER
        startsWith("60") || startsWith("65") || startsWith("81") || startsWith("82") -> CardType.RUPAY
        else -> CardType.OTHER
    }
}

fun String.maskCardNumber(): String {
    if (length < 4) return "****"
    return "•••• •••• •••• ${takeLast(4)}"
}

fun CreditCard.isExpiringSoon(): Boolean {
    val now = LocalDateTime.now()
    // Validate month range to prevent DateTimeException
    if (expiryMonth !in 1..12 || expiryYear < 1) return false
    
    return try {
        val expiryDate = LocalDateTime.of(expiryYear, expiryMonth, 1, 0, 0)
        val monthsUntilExpiry = java.time.temporal.ChronoUnit.MONTHS.between(now, expiryDate)
        monthsUntilExpiry in 0..3
    } catch (e: Exception) {
        false
    }
}

fun CreditCard.isExpired(): Boolean {
    val now = LocalDateTime.now()
    // Validate month range
    if (expiryMonth !in 1..12 || expiryYear < 1) return false
    return expiryYear < now.year || (expiryYear == now.year && expiryMonth < now.monthValue)
}
