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
import com.securevault.domain.model.Document
import com.securevault.domain.model.DocumentType
import com.securevault.domain.model.LocalDate
import com.securevault.presentation.viewmodel.DocumentViewModel
import java.time.LocalDateTime

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddDocumentScreen(
    documentId: Long? = null,
    onNavigateBack: () -> Unit,
    viewModel: DocumentViewModel = hiltViewModel()
) {
    var title by remember { mutableStateOf("") }
    var documentType by remember { mutableStateOf(DocumentType.DRIVERS_LICENSE) }
    var documentNumber by remember { mutableStateOf("") }
    var issuedBy by remember { mutableStateOf("") }
    var issueMonth by remember { mutableStateOf("") }
    var issueDay by remember { mutableStateOf("") }
    var issueYear by remember { mutableStateOf("") }
    var expiryMonth by remember { mutableStateOf("") }
    var expiryDay by remember { mutableStateOf("") }
    var expiryYear by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    var showTypeDropdown by remember { mutableStateOf(false) }
    var isFavorite by remember { mutableStateOf(false) }
    
    val isEditMode = documentId != null
    
    LaunchedEffect(documentId) {
        documentId?.let {
            viewModel.loadDocument(it)
        } ?: run {
            viewModel.clearSelectedDocument()
        }
    }
    
    val selectedDocument by viewModel.selectedDocument.collectAsState()
    
    LaunchedEffect(selectedDocument) {
        selectedDocument?.let { document ->
            title = document.title
            documentType = document.documentType
            documentNumber = document.documentNumber ?: ""
            issuedBy = document.issuedBy ?: ""
            issueMonth = document.issueDate?.month?.toString() ?: ""
            issueDay = document.issueDate?.day?.toString() ?: ""
            issueYear = document.issueDate?.year?.toString() ?: ""
            expiryMonth = document.expiryDate?.month?.toString() ?: ""
            expiryDay = document.expiryDate?.day?.toString() ?: ""
            expiryYear = document.expiryDate?.year?.toString() ?: ""
            notes = document.notes ?: ""
            isFavorite = document.isFavorite
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        text = if (isEditMode) "Edit Document" else "Add Document",
                        fontWeight = FontWeight.Bold
                    ) 
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, "Back")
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
                value = title,
                onValueChange = { title = it },
                label = { Text("Document Title *", fontWeight = FontWeight.Medium) },
                placeholder = { Text("My Driver's License") },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = { 
                    Icon(
                        Icons.Default.Description, 
                        null,
                        tint = MaterialTheme.colorScheme.primary
                    ) 
                },
                supportingText = { Text("e.g., 'My Driver's License', 'Passport'") },
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                )
            )
            
            ExposedDropdownMenuBox(
                expanded = showTypeDropdown,
                onExpandedChange = { showTypeDropdown = it }
            ) {
                OutlinedTextField(
                    value = documentType.displayName,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Document Type", fontWeight = FontWeight.Medium) },
                    leadingIcon = { 
                        Icon(
                            Icons.Default.Category, 
                            null,
                            tint = MaterialTheme.colorScheme.primary
                        ) 
                    },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = showTypeDropdown)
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
                    expanded = showTypeDropdown,
                    onDismissRequest = { showTypeDropdown = false }
                ) {
                    DocumentType.values().forEach { type ->
                        DropdownMenuItem(
                            text = { Text(type.displayName) },
                            onClick = {
                                documentType = type
                                showTypeDropdown = false
                            }
                        )
                    }
                }
            }
            
            OutlinedTextField(
                value = documentNumber,
                onValueChange = { documentNumber = it },
                label = { Text("Document Number (Optional)", fontWeight = FontWeight.Medium) },
                placeholder = { Text("A1234567") },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = { 
                    Icon(
                        Icons.Default.Numbers, 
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
                value = issuedBy,
                onValueChange = { issuedBy = it },
                label = { Text("Issued By (Optional)", fontWeight = FontWeight.Medium) },
                placeholder = { Text("DMV") },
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
            
            Text(
                text = "📅 Issue Date (Optional)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedTextField(
                    value = issueMonth,
                    onValueChange = { 
                        if (it.length <= 2 && it.all { char -> char.isDigit() }) {
                            issueMonth = it
                        }
                    },
                    label = { Text("MM", fontWeight = FontWeight.Medium) },
                    placeholder = { Text("12") },
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                    )
                )
                OutlinedTextField(
                    value = issueDay,
                    onValueChange = { 
                        if (it.length <= 2 && it.all { char -> char.isDigit() }) {
                            issueDay = it
                        }
                    },
                    label = { Text("DD", fontWeight = FontWeight.Medium) },
                    placeholder = { Text("31") },
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                    )
                )
                OutlinedTextField(
                    value = issueYear,
                    onValueChange = { 
                        if (it.length <= 4 && it.all { char -> char.isDigit() }) {
                            issueYear = it
                        }
                    },
                    label = { Text("YYYY", fontWeight = FontWeight.Medium) },
                    placeholder = { Text("2024") },
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                    )
                )
            }
            
            Text(
                text = "⏰ Expiry Date (Optional)",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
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
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                    )
                )
                OutlinedTextField(
                    value = expiryDay,
                    onValueChange = { 
                        if (it.length <= 2 && it.all { char -> char.isDigit() }) {
                            expiryDay = it
                        }
                    },
                    label = { Text("DD", fontWeight = FontWeight.Medium) },
                    placeholder = { Text("31") },
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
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
                    placeholder = { Text("2030") },
                    modifier = Modifier.weight(1f),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                    )
                )
            }
            
            OutlinedTextField(
                value = notes,
                onValueChange = { notes = it },
                label = { Text("Notes (Optional)", fontWeight = FontWeight.Medium) },
                placeholder = { Text("Add any additional information...") },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(140.dp),
                minLines = 5,
                maxLines = 5,
                leadingIcon = { 
                    Icon(
                        Icons.Default.Notes, 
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
            
            val isValid = title.isNotBlank()
            
            if (!isValid) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.errorContainer
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(
                        text = "⚠️ Please fill in the required field",
                        modifier = Modifier.padding(12.dp),
                        color = MaterialTheme.colorScheme.onErrorContainer,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Button(
                onClick = {
                    try {
                        // Validate and create dates with safe defaults
                        val validIssueMonth = issueMonth.toIntOrNull()?.takeIf { it in 1..12 }
                        val validIssueDay = issueDay.toIntOrNull()?.takeIf { it in 1..31 }
                        val validIssueYear = issueYear.toIntOrNull()?.takeIf { it > 0 }
                        
                        val validExpiryMonth = expiryMonth.toIntOrNull()?.takeIf { it in 1..12 }
                        val validExpiryDay = expiryDay.toIntOrNull()?.takeIf { it in 1..31 }
                        val validExpiryYear = expiryYear.toIntOrNull()?.takeIf { it > 0 }
                        
                        val issueDate = if (validIssueYear != null && validIssueMonth != null && validIssueDay != null) {
                            LocalDate(validIssueYear, validIssueMonth, validIssueDay)
                        } else null
                        
                        val expiryDate = if (validExpiryYear != null && validExpiryMonth != null && validExpiryDay != null) {
                            LocalDate(validExpiryYear, validExpiryMonth, validExpiryDay)
                        } else null
                        
                        val document = Document(
                            id = documentId ?: 0,
                            title = title,
                            documentType = documentType,
                            documentNumber = documentNumber.ifBlank { null },
                            issuedBy = issuedBy.ifBlank { null },
                            issueDate = issueDate,
                            expiryDate = expiryDate,
                            notes = notes.ifBlank { null },
                            isFavorite = isFavorite
                        )
                        
                        if (isEditMode) {
                            viewModel.updateDocument(document)
                        } else {
                            viewModel.addDocument(document)
                        }
                        viewModel.clearSelectedDocument()
                        onNavigateBack()
                    } catch (e: Exception) {
                        com.securevault.util.Logger.e("AddDocumentScreen", "Failed to save document", e)
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp),
                enabled = isValid,
                shape = RoundedCornerShape(16.dp),
                elevation = ButtonDefaults.buttonElevation(
                    defaultElevation = 4.dp,
                    pressedElevation = 8.dp
                )
            ) {
                Icon(
                    Icons.Default.Save,
                    contentDescription = null,
                    modifier = Modifier.size(22.dp)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    if (isEditMode) "Update Document" else "Save Document",
                    fontWeight = FontWeight.Bold
                )
            }
            
            // Delete button for edit mode
            if (isEditMode && selectedDocument != null) {
                Spacer(modifier = Modifier.height(12.dp))
                OutlinedButton(
                    onClick = {
                        selectedDocument?.let { viewModel.deleteDocument(it) }
                        viewModel.clearSelectedDocument()
                        onNavigateBack()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(58.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Icon(
                        Icons.Default.Delete,
                        contentDescription = null,
                        modifier = Modifier.size(22.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        "Delete Document",
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
