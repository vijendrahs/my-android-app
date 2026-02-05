package com.securevault.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import kotlinx.coroutines.launch
import com.securevault.domain.model.isExpired
import com.securevault.domain.model.isExpiringSoon
import com.securevault.domain.model.maskCardNumber
import com.securevault.presentation.viewmodel.CardViewModel
import com.securevault.util.ClipboardUtil

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CardDetailScreen(
    cardId: Long,
    viewModel: CardViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current
    val card by viewModel.selectedCard.collectAsState()
    var showCardNumber by remember { mutableStateOf(false) }
    var showCvv by remember { mutableStateOf(false) }
    var showDeleteDialog by remember { mutableStateOf(false) }
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()
    var isLoading by remember { mutableStateOf(true) }
    
    // Track if we're toggling favorite to prevent unwanted UI flickers
    var isTogglingFavorite by remember { mutableStateOf(false) }
    
    LaunchedEffect(cardId) {
        if (cardId > 0) {
            isLoading = true
            viewModel.loadCard(cardId)
            // Small delay to ensure smooth transition
            kotlinx.coroutines.delay(100)
            isLoading = false
        } else {
            onNavigateBack()
        }
    }
    
    DisposableEffect(Unit) {
        onDispose {
            viewModel.clearSelectedCard()
        }
    }
    
    if (showDeleteDialog) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            title = { Text("Delete Card") },
            text = { Text("Are you sure you want to delete this card? This action cannot be undone.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        card?.let { 
                            viewModel.deleteCard(it)
                            // Clear the card state before navigating back to prevent stale data
                            viewModel.clearSelectedCard()
                        }
                        showDeleteDialog = false
                        // Use coroutine scope to ensure deletion completes before navigation
                        coroutineScope.launch {
                            // Small delay to ensure deletion completes
                            kotlinx.coroutines.delay(150)
                            onNavigateBack()
                        }
                    }
                ) {
                    Text("Delete")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
    
    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = { Text("Card Details") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    card?.let { c ->
                        IconButton(
                            enabled = !isTogglingFavorite,
                            onClick = { 
                                coroutineScope.launch {
                                    isTogglingFavorite = true
                                    viewModel.toggleFavorite(c.id)
                                    isTogglingFavorite = false
                                }
                            }
                        ) {
                            Icon(
                                imageVector = if (c.isFavorite) Icons.Default.Star else Icons.Default.StarBorder,
                                contentDescription = "Favorite",
                                tint = if (c.isFavorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                    IconButton(onClick = { showDeleteDialog = true }) {
                        Icon(Icons.Default.Delete, contentDescription = "Delete")
                    }
                }
            )
        }
    ) { padding ->
        if (isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            card?.let { creditCard ->
                Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(
                                    text = creditCard.bankName,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                
                                Text(
                                    text = "${creditCard.cardType.name} • ${creditCard.category.name}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                                )
                            }
                            
                            if (creditCard.isExpired()) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Warning,
                                        contentDescription = "Expired",
                                        tint = MaterialTheme.colorScheme.error
                                    )
                                    Text(
                                        text = "EXPIRED",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.error
                                    )
                                }
                            } else if (creditCard.isExpiringSoon()) {
                                Row(
                                    horizontalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Warning,
                                        contentDescription = "Expiring Soon",
                                        tint = MaterialTheme.colorScheme.tertiary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Text(
                                        text = "EXPIRING",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.tertiary
                                    )
                                }
                            }
                        }
                    }
                }
                
                DetailRow(
                    label = "Cardholder Name",
                    value = creditCard.cardHolderName
                )
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        DetailRow(
                            label = "Card Number",
                            value = if (showCardNumber) creditCard.cardNumber else creditCard.cardNumber.maskCardNumber(),
                            sensitive = true
                        )
                    }
                    Row {
                        IconButton(onClick = {
                            ClipboardUtil.copyToClipboard(context, "Card Number", creditCard.cardNumber)
                            coroutineScope.launch {
                                snackbarHostState.showSnackbar("Card number copied (will clear in 30s)")
                            }
                        }) {
                            Icon(Icons.Default.ContentCopy, "Copy")
                        }
                        IconButton(onClick = { showCardNumber = !showCardNumber }) {
                            Icon(
                                imageVector = if (showCardNumber) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                                contentDescription = if (showCardNumber) "Hide" else "Show"
                            )
                        }
                    }
                }
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        DetailRow(
                            label = "Expiry",
                            value = "${creditCard.expiryMonth.toString().padStart(2, '0')}/${creditCard.expiryYear}"
                        )
                    }
                    
                    Column(modifier = Modifier.weight(1f)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            DetailRow(
                                label = "CVV",
                                value = if (showCvv) creditCard.cvv else "•••",
                                sensitive = true
                            )
                            Row {
                                IconButton(onClick = {
                                    ClipboardUtil.copyToClipboard(context, "CVV", creditCard.cvv, 15000)
                                    coroutineScope.launch {
                                        snackbarHostState.showSnackbar("CVV copied (will clear in 15s)")
                                    }
                                }) {
                                    Icon(Icons.Default.ContentCopy, "Copy", modifier = Modifier.size(20.dp))
                                }
                                IconButton(onClick = { showCvv = !showCvv }) {
                                    Icon(
                                        imageVector = if (showCvv) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                                        contentDescription = if (showCvv) "Hide" else "Show"
                                    )
                                }
                            }
                        }
                    }
                }
                
                creditCard.nickname?.let {
                    DetailRow(label = "Nickname", value = it)
                }
                
                creditCard.notes?.let {
                    Card(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp)
                        ) {
                            Text(
                                text = "Notes",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = it,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            }
            }
        }
    }
}

@Composable
fun DetailRow(
    label: String,
    value: String,
    sensitive: Boolean = false
) {
    Column {
        Text(
            text = label,
            style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            color = if (sensitive) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface
        )
    }
}
