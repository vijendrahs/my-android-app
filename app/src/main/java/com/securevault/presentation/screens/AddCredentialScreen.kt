package com.securevault.presentation.screens

import androidx.compose.animation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.securevault.domain.model.Credential
import com.securevault.domain.model.CredentialCategory
import com.securevault.presentation.viewmodel.CredentialViewModel
import com.securevault.util.PasswordGenerator

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddCredentialScreen(
    credentialId: Long? = null,
    onNavigateBack: () -> Unit,
    viewModel: CredentialViewModel = hiltViewModel()
) {
    var title by remember { mutableStateOf("") }
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var website by remember { mutableStateOf("") }
    var category by remember { mutableStateOf(CredentialCategory.OTHER) }
    var notes by remember { mutableStateOf("") }
    var isFavorite by remember { mutableStateOf(false) }
    var passwordVisible by remember { mutableStateOf(false) }
    var showCategoryMenu by remember { mutableStateOf(false) }
    var showError by remember { mutableStateOf(false) }
    var isSaving by remember { mutableStateOf(false) }
    
    val isEditMode = credentialId != null
    
    LaunchedEffect(credentialId) {
        credentialId?.let {
            viewModel.loadCredential(it)
        } ?: run {
            viewModel.clearSelectedCredential()
        }
    }
    
    val selectedCredential by viewModel.selectedCredential.collectAsState()
    
    LaunchedEffect(selectedCredential) {
        selectedCredential?.let { credential ->
            if (!isSaving) {
                title = credential.title
                username = credential.username
                password = credential.password
                website = credential.website ?: ""
                category = credential.category
                notes = credential.notes ?: ""
                isFavorite = credential.isFavorite
            }
        }
    }
    
    DisposableEffect(Unit) {
        onDispose {
            viewModel.clearSelectedCredential()
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    Text(
                        text = if (isEditMode) "Edit Credential" else "Add Credential",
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
            // Title
            OutlinedTextField(
                value = title,
                onValueChange = { 
                    title = it
                    showError = false
                },
                label = { Text("Title *", fontWeight = FontWeight.Medium) },
                placeholder = { Text("e.g., Office Portal, Gmail") },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = { 
                    Icon(
                        Icons.Default.Title, 
                        null,
                        tint = MaterialTheme.colorScheme.primary
                    ) 
                },
                isError = showError && title.isBlank(),
                supportingText = {
                    if (showError && title.isBlank()) {
                        Text("Title is required", color = MaterialTheme.colorScheme.error)
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                )
            )
            
            // Category
            ExposedDropdownMenuBox(
                expanded = showCategoryMenu,
                onExpandedChange = { showCategoryMenu = it }
            ) {
                OutlinedTextField(
                    value = category.displayName,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Category", fontWeight = FontWeight.Medium) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(),
                    leadingIcon = { 
                        Icon(
                            Icons.Default.Category, 
                            null,
                            tint = MaterialTheme.colorScheme.primary
                        ) 
                    },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = showCategoryMenu) },
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                    )
                )
                ExposedDropdownMenu(
                    expanded = showCategoryMenu,
                    onDismissRequest = { showCategoryMenu = false }
                ) {
                    CredentialCategory.values().forEach { cat ->
                        DropdownMenuItem(
                            text = { Text(cat.displayName) },
                            onClick = {
                                category = cat
                                showCategoryMenu = false
                            }
                        )
                    }
                }
            }
            
            // Username
            OutlinedTextField(
                value = username,
                onValueChange = { 
                    username = it
                    showError = false
                },
                label = { Text("Username/Email *", fontWeight = FontWeight.Medium) },
                placeholder = { Text("your.email@example.com") },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = { 
                    Icon(
                        Icons.Default.Person, 
                        null,
                        tint = MaterialTheme.colorScheme.primary
                    ) 
                },
                isError = showError && username.isBlank(),
                supportingText = {
                    if (showError && username.isBlank()) {
                        Text("Username is required", color = MaterialTheme.colorScheme.error)
                    }
                },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                )
            )
            
            // Password with generator
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                OutlinedTextField(
                    value = password,
                    onValueChange = { 
                        password = it
                        showError = false
                    },
                    label = { Text("Password *", fontWeight = FontWeight.Medium) },
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = { 
                        Icon(
                            Icons.Default.Lock, 
                            null,
                            tint = MaterialTheme.colorScheme.primary
                        ) 
                    },
                    trailingIcon = {
                        IconButton(onClick = { passwordVisible = !passwordVisible }) {
                            Icon(
                                imageVector = if (passwordVisible) Icons.Default.Visibility else Icons.Default.VisibilityOff,
                                contentDescription = if (passwordVisible) "Hide password" else "Show password"
                            )
                        }
                    },
                    visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                    isError = showError && password.isBlank(),
                    supportingText = {
                        if (showError && password.isBlank()) {
                            Text("Password is required", color = MaterialTheme.colorScheme.error)
                        }
                    },
                    singleLine = true,
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                    )
                )
                
                Button(
                    onClick = { password = PasswordGenerator.generate() },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer,
                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer
                    ),
                    contentPadding = PaddingValues(vertical = 14.dp)
                ) {
                    Icon(Icons.Default.AutoAwesome, null, modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(10.dp))
                    Text("Generate Strong Password", fontWeight = FontWeight.SemiBold)
                }
            }
            
            // Website
            OutlinedTextField(
                value = website,
                onValueChange = { website = it },
                label = { Text("Website (Optional)", fontWeight = FontWeight.Medium) },
                placeholder = { Text("https://example.com") },
                modifier = Modifier.fillMaxWidth(),
                leadingIcon = { 
                    Icon(
                        Icons.Default.Language, 
                        null,
                        tint = MaterialTheme.colorScheme.primary
                    ) 
                },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Uri),
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                )
            )
            
            // Notes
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
                maxLines = 5,
                shape = RoundedCornerShape(16.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)
                )
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            // Save button
            Button(
                onClick = {
                    if (isSaving) return@Button
                    
                    if (title.isBlank() || username.isBlank() || password.isBlank()) {
                        showError = true
                        return@Button
                    }
                    
                    isSaving = true
                    
                    val credential = Credential(
                        id = credentialId ?: 0,
                        title = title,
                        username = username,
                        password = password,
                        website = website.ifBlank { null },
                        category = category,
                        notes = notes.ifBlank { null },
                        isFavorite = isFavorite
                    )
                    
                    if (isEditMode) {
                        viewModel.updateCredential(credential)
                    } else {
                        viewModel.addCredential(credential)
                    }
                    
                    onNavigateBack()
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp),
                shape = RoundedCornerShape(16.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                ),
                elevation = ButtonDefaults.buttonElevation(defaultElevation = 4.dp),
                enabled = !isSaving
            ) {
                Icon(Icons.Default.Save, null, modifier = Modifier.size(22.dp))
                Spacer(modifier = Modifier.width(10.dp))
                Text(
                    text = if (isEditMode) "Update Credential" else "Save Credential",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
            
            // Delete button for edit mode
            if (isEditMode && selectedCredential != null) {
                OutlinedButton(
                    onClick = {
                        if (isSaving) return@OutlinedButton
                        isSaving = true
                        selectedCredential?.let { viewModel.deleteCredential(it) }
                        onNavigateBack()
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(58.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    ),
                    border = ButtonDefaults.outlinedButtonBorder.copy(
                        width = 2.dp,
                        brush = androidx.compose.ui.graphics.SolidColor(MaterialTheme.colorScheme.error)
                    ),
                    enabled = !isSaving
                ) {
                    Icon(Icons.Default.Delete, null, modifier = Modifier.size(22.dp))
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = "Delete Credential",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(20.dp))
        }
    }
}
