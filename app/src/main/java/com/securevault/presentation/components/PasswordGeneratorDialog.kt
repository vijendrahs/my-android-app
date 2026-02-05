package com.securevault.presentation.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.securevault.util.PasswordGenerator

@Composable
fun PasswordGeneratorDialog(
    onDismiss: () -> Unit,
    onPasswordGenerated: (String) -> Unit
) {
    var password by remember { mutableStateOf(PasswordGenerator.generate()) }
    var length by remember { mutableStateOf(16) }
    var includeUppercase by remember { mutableStateOf(true) }
    var includeLowercase by remember { mutableStateOf(true) }
    var includeDigits by remember { mutableStateOf(true) }
    var includeSpecial by remember { mutableStateOf(true) }
    
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Password Generator") },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Generated Password") },
                    modifier = Modifier.fillMaxWidth(),
                    readOnly = true,
                    trailingIcon = {
                        IconButton(onClick = {
                            password = PasswordGenerator.generate(
                                length = length,
                                includeUppercase = includeUppercase,
                                includeLowercase = includeLowercase,
                                includeDigits = includeDigits,
                                includeSpecial = includeSpecial
                            )
                        }) {
                            Icon(Icons.Default.Refresh, "Regenerate")
                        }
                    }
                )
                
                val strength = PasswordGenerator.calculateStrength(password)
                LinearProgressIndicator(
                    progress = when (strength) {
                        com.securevault.util.PasswordStrength.WEAK -> 0.25f
                        com.securevault.util.PasswordStrength.MEDIUM -> 0.5f
                        com.securevault.util.PasswordStrength.STRONG -> 0.75f
                        com.securevault.util.PasswordStrength.VERY_STRONG -> 1f
                    },
                    modifier = Modifier.fillMaxWidth(),
                    color = when (strength) {
                        com.securevault.util.PasswordStrength.WEAK -> MaterialTheme.colorScheme.error
                        com.securevault.util.PasswordStrength.MEDIUM -> MaterialTheme.colorScheme.tertiary
                        com.securevault.util.PasswordStrength.STRONG -> MaterialTheme.colorScheme.primary
                        com.securevault.util.PasswordStrength.VERY_STRONG -> MaterialTheme.colorScheme.primary
                    }
                )
                Text(
                    text = "Strength: ${strength.name.replace('_', ' ')}",
                    style = MaterialTheme.typography.labelMedium
                )
                
                Text("Length: $length", style = MaterialTheme.typography.labelMedium)
                Slider(
                    value = length.toFloat(),
                    onValueChange = { length = it.toInt() },
                    valueRange = 8f..32f,
                    steps = 23
                )
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = includeUppercase,
                        onCheckedChange = { includeUppercase = it }
                    )
                    Text("Uppercase (A-Z)")
                }
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = includeLowercase,
                        onCheckedChange = { includeLowercase = it }
                    )
                    Text("Lowercase (a-z)")
                }
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = includeDigits,
                        onCheckedChange = { includeDigits = it }
                    )
                    Text("Digits (0-9)")
                }
                
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Checkbox(
                        checked = includeSpecial,
                        onCheckedChange = { includeSpecial = it }
                    )
                    Text("Special (!@#$%)")
                }
            }
        },
        confirmButton = {
            TextButton(onClick = {
                onPasswordGenerated(password)
                onDismiss()
            }) {
                Text("Use Password")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}
