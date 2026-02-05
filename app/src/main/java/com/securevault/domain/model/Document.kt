package com.securevault.domain.model

import java.time.LocalDateTime

data class Document(
    val id: Long = 0,
    val title: String,
    val documentType: DocumentType,
    val documentNumber: String? = null,
    val issuedBy: String? = null,
    val issueDate: LocalDate? = null,
    val expiryDate: LocalDate? = null,
    val notes: String? = null,
    val isFavorite: Boolean = false,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now()
)

data class LocalDate(
    val year: Int,
    val month: Int,
    val day: Int
) {
    override fun toString(): String = "${month.toString().padStart(2, '0')}/${day.toString().padStart(2, '0')}/$year"
}

enum class DocumentType(val displayName: String) {
    DRIVERS_LICENSE("Driver's License"),
    PASSPORT("Passport"),
    ID_CARD("ID Card"),
    HEALTH_INSURANCE("Health Insurance"),
    VEHICLE_INSURANCE("Vehicle Insurance"),
    SOCIAL_SECURITY("Social Security"),
    MEMBERSHIP_CARD("Membership Card"),
    LOYALTY_CARD("Loyalty Card"),
    OTHER("Other")
}

fun Document.isExpired(): Boolean {
    if (expiryDate == null) return false
    // Validate date components to prevent DateTimeException
    if (expiryDate.month !in 1..12 || expiryDate.day !in 1..31 || expiryDate.year < 1) return false
    
    return try {
        val now = java.time.LocalDate.now()
        val expiry = java.time.LocalDate.of(expiryDate.year, expiryDate.month, expiryDate.day)
        expiry.isBefore(now)
    } catch (e: Exception) {
        false
    }
}

fun Document.isExpiringSoon(): Boolean {
    if (expiryDate == null) return false
    // Validate date components to prevent DateTimeException
    if (expiryDate.month !in 1..12 || expiryDate.day !in 1..31 || expiryDate.year < 1) return false
    
    return try {
        val now = java.time.LocalDate.now()
        val expiry = java.time.LocalDate.of(expiryDate.year, expiryDate.month, expiryDate.day)
        val threeMonthsLater = now.plusMonths(3)
        expiry.isAfter(now) && expiry.isBefore(threeMonthsLater)
    } catch (e: Exception) {
        false
    }
}
