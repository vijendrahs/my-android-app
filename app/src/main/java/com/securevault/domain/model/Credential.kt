package com.securevault.domain.model

import java.time.LocalDateTime

data class Credential(
    val id: Long = 0,
    val title: String,
    val username: String,
    val password: String,
    val website: String? = null,
    val category: CredentialCategory = CredentialCategory.OTHER,
    val notes: String? = null,
    val isFavorite: Boolean = false,
    val createdAt: LocalDateTime = LocalDateTime.now(),
    val updatedAt: LocalDateTime = LocalDateTime.now()
)

enum class CredentialCategory(val displayName: String) {
    WORK("Work/Office"),
    SOCIAL_MEDIA("Social Media"),
    EMAIL("Email"),
    BANKING("Banking"),
    SHOPPING("Shopping"),
    ENTERTAINMENT("Entertainment"),
    EDUCATION("Education"),
    GOVERNMENT("Government"),
    OTHER("Other")
}
