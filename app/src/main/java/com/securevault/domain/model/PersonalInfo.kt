package com.securevault.domain.model

import java.time.LocalDateTime

data class PersonalInfo(
    val id: Long = 0,
    val title: String,
    val category: InfoCategory,
    val fields: Map<String, String>,
    val notes: String? = null,
    val isFavorite: Boolean = false,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now()
)

enum class InfoCategory {
    LOGIN,
    BANK_ACCOUNT,
    IDENTITY,
    SECURE_NOTE,
    PASSWORD,
    OTHER
}

data class InfoField(
    val label: String,
    val value: String,
    val isSensitive: Boolean = false
)
