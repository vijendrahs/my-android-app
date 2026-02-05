package com.securevault.presentation.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.securevault.util.AutoLockManager
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current
    val autoLockManager = remember { AutoLockManager(context) }
    val currentTimeout by autoLockManager.autoLockTimeout.collectAsState(initial = AutoLockManager.TIMEOUT_1_MINUTE)
    val coroutineScope = rememberCoroutineScope()
    var showTimeoutDialog by remember { mutableStateOf(false) }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Settings") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, "Back")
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
        ) {
            // Security Section
            Text(
                text = "Security",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(16.dp, 16.dp, 16.dp, 8.dp)
            )
            
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Column {
                    ListItem(
                        headlineContent = { Text("Auto-Lock Timer") },
                        supportingContent = { 
                            Text(getTimeoutLabel(currentTimeout))
                        },
                        leadingContent = {
                            Icon(Icons.Default.Lock, "Auto-lock")
                        },
                        modifier = Modifier.clickable { showTimeoutDialog = true }
                    )
                }
            }
            
            // About Section
            Text(
                text = "About",
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(16.dp, 24.dp, 16.dp, 8.dp)
            )
            
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Column {
                    ListItem(
                        headlineContent = { Text("Version") },
                        supportingContent = { Text("2.0.0") },
                        leadingContent = {
                            Icon(Icons.Default.Info, "Version")
                        }
                    )
                    HorizontalDivider()
                    ListItem(
                        headlineContent = { Text("Secure Vault - by Vijendra HS") },
                        supportingContent = { Text("Industry-standard encryption for your sensitive data") }
                    )
                }
            }
        }
    }
    
    if (showTimeoutDialog) {
        AlertDialog(
            onDismissRequest = { showTimeoutDialog = false },
            title = { Text("Auto-Lock Timer") },
            text = {
                Column {
                    Text(
                        "Choose when to automatically lock the app",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    TimeoutOption(
                        label = "Immediately",
                        selected = currentTimeout == AutoLockManager.TIMEOUT_IMMEDIATE,
                        onClick = {
                            coroutineScope.launch {
                                autoLockManager.setAutoLockTimeout(AutoLockManager.TIMEOUT_IMMEDIATE)
                                showTimeoutDialog = false
                            }
                        }
                    )
                    TimeoutOption(
                        label = "30 seconds",
                        selected = currentTimeout == AutoLockManager.TIMEOUT_30_SECONDS,
                        onClick = {
                            coroutineScope.launch {
                                autoLockManager.setAutoLockTimeout(AutoLockManager.TIMEOUT_30_SECONDS)
                                showTimeoutDialog = false
                            }
                        }
                    )
                    TimeoutOption(
                        label = "1 minute",
                        selected = currentTimeout == AutoLockManager.TIMEOUT_1_MINUTE,
                        onClick = {
                            coroutineScope.launch {
                                autoLockManager.setAutoLockTimeout(AutoLockManager.TIMEOUT_1_MINUTE)
                                showTimeoutDialog = false
                            }
                        }
                    )
                    TimeoutOption(
                        label = "5 minutes",
                        selected = currentTimeout == AutoLockManager.TIMEOUT_5_MINUTES,
                        onClick = {
                            coroutineScope.launch {
                                autoLockManager.setAutoLockTimeout(AutoLockManager.TIMEOUT_5_MINUTES)
                                showTimeoutDialog = false
                            }
                        }
                    )
                    TimeoutOption(
                        label = "15 minutes",
                        selected = currentTimeout == AutoLockManager.TIMEOUT_15_MINUTES,
                        onClick = {
                            coroutineScope.launch {
                                autoLockManager.setAutoLockTimeout(AutoLockManager.TIMEOUT_15_MINUTES)
                                showTimeoutDialog = false
                            }
                        }
                    )
                    TimeoutOption(
                        label = "Never",
                        selected = currentTimeout == AutoLockManager.TIMEOUT_NEVER,
                        onClick = {
                            coroutineScope.launch {
                                autoLockManager.setAutoLockTimeout(AutoLockManager.TIMEOUT_NEVER)
                                showTimeoutDialog = false
                            }
                        }
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = { showTimeoutDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}

@Composable
private fun TimeoutOption(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        RadioButton(
            selected = selected,
            onClick = onClick
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(label)
    }
}

private fun getTimeoutLabel(seconds: Int): String {
    return when (seconds) {
        AutoLockManager.TIMEOUT_IMMEDIATE -> "Immediately"
        AutoLockManager.TIMEOUT_30_SECONDS -> "30 seconds"
        AutoLockManager.TIMEOUT_1_MINUTE -> "1 minute"
        AutoLockManager.TIMEOUT_5_MINUTES -> "5 minutes"
        AutoLockManager.TIMEOUT_15_MINUTES -> "15 minutes"
        AutoLockManager.TIMEOUT_NEVER -> "Never"
        else -> "1 minute"
    }
}
