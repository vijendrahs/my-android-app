package com.securevault.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.securevault.domain.model.CardCategory
import com.securevault.domain.model.CardType
import com.securevault.domain.model.CreditCard
import com.securevault.domain.model.toCardType
import com.securevault.presentation.viewmodel.CardViewModel
import java.time.LocalDateTime

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddCardScreen(
    viewModel: CardViewModel = hiltViewModel(),
    scannedCardNumber: String? = null,
    scannedExpiryMonth: Int? = null,
    scannedExpiryYear: Int? = null,
    scannedHolderName: String? = null,
    onNavigateBack: () -> Unit
) {
    // Use safe defaults: if expiry not scanned, use next year
    val currentYear = remember { LocalDateTime.now().year }
    val defaultYear = currentYear + 1
    
    var cardHolderName by remember { mutableStateOf(scannedHolderName ?: "") }
    var cardNumber by remember { mutableStateOf(scannedCardNumber ?: "") }
    var expiryMonth by remember { mutableStateOf(scannedExpiryMonth?.toString() ?: "") }
    var expiryYear by remember { mutableStateOf(scannedExpiryYear?.toString() ?: "") }
    var cvv by remember { mutableStateOf("") }
    var saveError by remember { mutableStateOf<String?>(null) }
    var bankName by remember { mutableStateOf("") }
    var nickname by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    var category by remember { mutableStateOf(CardCategory.CREDIT) }
    var showCategoryDropdown by remember { mutableStateOf(false) }
    var isFavorite by remember { mutableStateOf(false) }
    
    // Check if data was scanned
    val isScanned = scannedCardNumber != null
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Column {
                        Text(
                            text = "Add New Card",
                            fontWeight = FontWeight.Bold
                        )
                        if (isScanned) {
                            Text(
                                text = "✓ Scanned data loaded",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (isFavorite) 
                            MaterialTheme.colorScheme.primaryContainer 
                        else 
                            MaterialTheme.colorScheme.surfaceVariant
                    ) {
                        IconButton(onClick = { isFavorite = !isFavorite }) {
                            Icon(
                                imageVector = if (isFavorite) Icons.Default.Star else Icons.Default.StarBorder,
                                contentDescription = if (isFavorite) "Remove from favorites" else "Add to favorites",
                                tint = if (isFavorite) 
                                    MaterialTheme.colorScheme.primary 
                                else 
                                    MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            OutlinedTextField(
                value = cardHolderName,
                onValueChange = { cardHolderName = it },
                label = { Text("Cardholder Name *", fontWeight = FontWeight.Medium) },
                placeholder = { Text("John Doe") },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = { 
                    Icon(
                        Icons.Default.Person, 
                        null,
                        tint = MaterialTheme.colorScheme.primary
                    ) 
                },
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                )
            )
            
            ExposedDropdownMenuBox(
                expanded = showCategoryDropdown,
                onExpandedChange = { showCategoryDropdown = it }
            ) {
                OutlinedTextField(
                    value = category.name,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Card Category", fontWeight = FontWeight.Medium) },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = showCategoryDropdown)
                    },
                    leadingIcon = { 
                        Icon(
                            Icons.Default.Category, 
                            null,
                            tint = MaterialTheme.colorScheme.primary
                        ) 
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(),
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                    )
                )
                ExposedDropdownMenu(
                    expanded = showCategoryDropdown,
                    onDismissRequest = { showCategoryDropdown = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("CREDIT") },
                        onClick = {
                            category = CardCategory.CREDIT
                            showCategoryDropdown = false
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("DEBIT") },
                        onClick = {
                            category = CardCategory.DEBIT
                            showCategoryDropdown = false
                        }
                    )
                }
            }
            
            OutlinedTextField(
                value = cardNumber,
                onValueChange = { 
                    if (it.length <= 16 && it.all { char -> char.isDigit() }) {
                        cardNumber = it
                    }
                },
                label = { Text("Card Number *", fontWeight = FontWeight.Medium) },
                placeholder = { Text("1234567890123456") },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = { 
                    Icon(
                        Icons.Default.CreditCard, 
                        null,
                        tint = MaterialTheme.colorScheme.primary
                    ) 
                },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                supportingText = { Text("Enter 16 digits") },
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                )
            )
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedTextField(
                    value = expiryMonth,
                    onValueChange = { 
                        if (it.length <= 2 && it.all { char -> char.isDigit() }) {
                            expiryMonth = it
                        }
                    },
                    label = { Text("MM", fontWeight = FontWeight.Medium) },
                    placeholder = { Text("12") },
                    modifier = Modifier.weight(0.8f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                    )
                )
                
                OutlinedTextField(
                    value = expiryYear,
                    onValueChange = { 
                        if (it.length <= 4 && it.all { char -> char.isDigit() }) {
                            expiryYear = it
                        }
                    },
                    label = { Text("YYYY", fontWeight = FontWeight.Medium) },
                    placeholder = { Text("2026") },
                    modifier = Modifier.weight(1.2f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                    )
                )
                
                OutlinedTextField(
                    value = cvv,
                    onValueChange = { 
                        if (it.length <= 4 && it.all { char -> char.isDigit() }) {
                            cvv = it
                        }
                    },
                    label = { Text("CVV", fontWeight = FontWeight.Medium) },
                    placeholder = { Text("123") },
                    modifier = Modifier.weight(0.9f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                    )
                )
            }
            
            OutlinedTextField(
                value = bankName,
                onValueChange = { bankName = it },
                label = { Text("Bank Name *", fontWeight = FontWeight.Medium) },
                placeholder = { Text("Chase Bank") },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = { 
                    Icon(
                        Icons.Default.AccountBalance, 
                        null,
                        tint = MaterialTheme.colorScheme.primary
                    ) 
                },
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                )
            )
            
            OutlinedTextField(
                value = nickname,
                onValueChange = { nickname = it },
                label = { Text("Nickname (Optional)", fontWeight = FontWeight.Medium) },
                placeholder = { Text("Personal Card") },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = { 
                    Icon(
                        Icons.Default.Label, 
                        null,
                        tint = MaterialTheme.colorScheme.primary
                    ) 
                },
                supportingText = { Text("e.g., 'Personal Card', 'Business Card'") },
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                )
            )
            
            OutlinedTextField(
                value = notes,
                onValueChange = { notes = it },
                label = { Text("Notes (Optional)", fontWeight = FontWeight.Medium) },
                placeholder = { Text("Additional information...") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp),
                leadingIcon = { 
                    Icon(
                        Icons.Default.Notes, 
                        null
                    ) 
                },
                minLines = 5,
                maxLines = 5,
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                )
            )
            
            val isValid = cardHolderName.isNotBlank() && 
                          cardNumber.length == 16 && 
                          expiryMonth.toIntOrNull() in 1..12 && 
                          expiryYear.length == 4 && 
                          cvv.length >= 3 &&
                          bankName.isNotBlank()
            
            if (!isValid) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = "⚠️ Please complete:",
                            style = MaterialTheme.typography.labelLarge,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onErrorContainer
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        if (cardHolderName.isBlank()) {
                            Text("• Cardholder name", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onErrorContainer)
                        }
                        if (cardNumber.length != 16) {
                            Text("• Card number (16 digits)", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onErrorContainer)
                        }
                        if (expiryMonth.toIntOrNull() !in 1..12) {
                            Text("• Valid month (01-12)", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onErrorContainer)
                        }
                        if (expiryYear.length != 4) {
                            Text("• Valid year (YYYY)", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onErrorContainer)
                        }
                        if (cvv.length < 3) {
                            Text("• CVV (3+ digits)", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onErrorContainer)
                        }
                        if (bankName.isBlank()) {
                            Text("• Bank name", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onErrorContainer)
                        }
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Show error message if save failed
            saveError?.let { error ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    )
                ) {
                    Text(
                        text = error,
                        modifier = Modifier.padding(12.dp),
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        style = MaterialTheme.typography.bodySmall
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
            }
            
            Button(
                onClick = {
                    try {
                        // Validate and use safe defaults
                        val validExpiryMonth = expiryMonth.toIntOrNull()?.takeIf { it in 1..12 } ?: 1
                        // Allow historical years (e.g., expired cards) with reasonable bounds
                        val validExpiryYear = expiryYear.toIntOrNull()?.takeIf { it in 1900..2100 } ?: defaultYear
                        val validCvv = cvv.ifBlank { "000" } // Default CVV if not provided
                        
                        // Additional validation: ensure card number is valid
                        if (cardNumber.length < 13) {
                            saveError = "Invalid card number length"
                            return@Button
                        }
                        
                        val card = CreditCard(
                            cardHolderName = cardHolderName.ifBlank { "Card Holder" },
                            cardNumber = cardNumber,
                            expiryMonth = validExpiryMonth,
                            expiryYear = validExpiryYear,
                            cvv = validCvv,
                            cardType = cardNumber.toCardType(),
                            bankName = bankName,
                            nickname = nickname.ifBlank { null },
                            notes = notes.ifBlank { null },
                            category = category,
                            isFavorite = isFavorite,
                            createdAt = LocalDateTime.now(),
                            updatedAt = LocalDateTime.now()
                        )
                        viewModel.addCard(card)
                        saveError = null
                        onNavigateBack()
                    } catch (e: Exception) {
                        saveError = "Failed to save card: ${e.message}"
                        com.securevault.util.Logger.e("AddCardScreen", "Save failed", e)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp),
                enabled = isValid,
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                ),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp)
            ) {
                Icon(Icons.Default.Save, null, modifier = Modifier.size(22.dp))
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = "Save Card",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
            
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
