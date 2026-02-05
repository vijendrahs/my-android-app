package com.securevault.presentation.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.securevault.domain.model.Credential
import com.securevault.domain.model.CredentialCategory
import com.securevault.presentation.viewmodel.CredentialViewModel
import com.securevault.ui.theme.GradientColors
import com.securevault.ui.theme.getAngledGradientBrush

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CredentialsScreen(
    onNavigateToAddCredential: () -> Unit,
    onNavigateToCredentialDetail: (Long) -> Unit,
    onNavigateBack: () -> Unit,
    viewModel: CredentialViewModel = hiltViewModel()
) {
    val credentials by viewModel.credentials.collectAsState()
    var searchQuery by remember { mutableStateOf("") }
    var selectedCategory by remember { mutableStateOf<CredentialCategory?>(null) }
    var showSearchBar by remember { mutableStateOf(false) }
    
    val filteredCredentials = remember(credentials, searchQuery, selectedCategory) {
        credentials.filter { credential ->
            val matchesSearch = searchQuery.isEmpty() ||
                    credential.title.contains(searchQuery, ignoreCase = true) ||
                    credential.username.contains(searchQuery, ignoreCase = true) ||
                    credential.website?.contains(searchQuery, ignoreCase = true) == true
            
            val matchesCategory = selectedCategory == null || credential.category == selectedCategory
            
            matchesSearch && matchesCategory
        }
    }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Login Credentials") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { showSearchBar = !showSearchBar }) {
                        Icon(Icons.Default.Search, "Search")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = onNavigateToAddCredential,
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(Icons.Default.Add, "Add Credential")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            // Search bar
            if (showSearchBar) {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 8.dp),
                    placeholder = { Text("Search credentials...") },
                    leadingIcon = { Icon(Icons.Default.Search, null) },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Default.Close, "Clear")
                            }
                        }
                    },
                    singleLine = true
                )
            }
            
            // Category filter chips
            LazyRow(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    FilterChip(
                        selected = selectedCategory == null,
                        onClick = { selectedCategory = null },
                        label = { Text("All") }
                    )
                }
                items(CredentialCategory.values().toList()) { category ->
                    FilterChip(
                        selected = selectedCategory == category,
                        onClick = { 
                            selectedCategory = if (selectedCategory == category) null else category 
                        },
                        label = { Text(category.displayName) }
                    )
                }
            }
            
            // Credentials list
            if (filteredCredentials.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = null,
                            modifier = Modifier.size(80.dp),
                            tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f)
                        )
                        Spacer(modifier = Modifier.height(16.dp))
                        Text(
                            text = if (credentials.isEmpty()) "No credentials yet" else "No matching credentials",
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = if (credentials.isEmpty()) "Tap + to add your first credential" else "Try different search terms",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    itemsIndexed(filteredCredentials, key = { _, it -> it.id }) { index, credential ->
                        AnimatedCredentialItem(
                            credential = credential,
                            index = index,
                            onClick = { onNavigateToCredentialDetail(credential.id) },
                            onToggleFavorite = { viewModel.toggleFavorite(credential) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun AnimatedCredentialItem(
    credential: Credential,
    index: Int,
    onClick: () -> Unit,
    onToggleFavorite: () -> Unit
) {
    var isVisible by remember { mutableStateOf(false) }
    
    LaunchedEffect(Unit) {
        isVisible = true
    }
    
    AnimatedVisibility(
        visible = isVisible,
        enter = fadeIn(animationSpec = tween(durationMillis = 300, delayMillis = index * 50)) +
                slideInHorizontally(
                    initialOffsetX = { it / 2 },
                    animationSpec = tween(durationMillis = 300, delayMillis = index * 50)
                )
    ) {
        val scale by animateFloatAsState(
            targetValue = if (isVisible) 1f else 0.8f,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessLow
            ), label = ""
        )
        
        GradientCredentialItem(
            credential = credential,
            onClick = onClick,
            onToggleFavorite = onToggleFavorite,
            modifier = Modifier.scale(scale)
        )
    }
}

@Composable
fun GradientCredentialItem(
    credential: Credential,
    onClick: () -> Unit,
    onToggleFavorite: () -> Unit,
    modifier: Modifier = Modifier
) {
    val categoryGradient = remember(credential.category) {
        when (credential.category) {
            CredentialCategory.WORK -> listOf(Color(0xFF667eea), Color(0xFF764ba2))
            CredentialCategory.SOCIAL_MEDIA -> listOf(Color(0xFFf093fb), Color(0xFFf5576c))
            CredentialCategory.EMAIL -> listOf(Color(0xFF4facfe), Color(0xFF00f2fe))
            CredentialCategory.BANKING -> listOf(Color(0xFF43e97b), Color(0xFF38f9d7))
            CredentialCategory.SHOPPING -> listOf(Color(0xFFfa709a), Color(0xFFfee140))
            CredentialCategory.ENTERTAINMENT -> listOf(Color(0xFFa8edea), Color(0xFFfed6e3))
            CredentialCategory.EDUCATION -> listOf(Color(0xFF30cfd0), Color(0xFF330867))
            CredentialCategory.GOVERNMENT -> listOf(Color(0xFF2E3192), Color(0xFF1BFFFF))
            CredentialCategory.OTHER -> listOf(Color(0xFF89f7fe), Color(0xFF66a6ff))
        }
    }
    
    Card(
        modifier = modifier
            .fillMaxWidth()
            .shadow(6.dp, RoundedCornerShape(16.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(getAngledGradientBrush(categoryGradient))
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Icon Circle
                Surface(
                    shape = CircleShape,
                    color = Color.White.copy(alpha = 0.3f),
                    modifier = Modifier.size(56.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = when (credential.category) {
                                CredentialCategory.WORK -> Icons.Default.Work
                                CredentialCategory.SOCIAL_MEDIA -> Icons.Default.Share
                                CredentialCategory.EMAIL -> Icons.Default.Email
                                CredentialCategory.BANKING -> Icons.Default.AccountBalance
                                CredentialCategory.SHOPPING -> Icons.Default.ShoppingCart
                                CredentialCategory.ENTERTAINMENT -> Icons.Default.Movie
                                CredentialCategory.EDUCATION -> Icons.Default.School
                                CredentialCategory.GOVERNMENT -> Icons.Default.AccountBalance
                                CredentialCategory.OTHER -> Icons.Default.Lock
                            },
                            contentDescription = null,
                            modifier = Modifier.size(28.dp),
                            tint = Color.White
                        )
                    }
                }
                
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = credential.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        if (credential.isFavorite) {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = "Favorite",
                                modifier = Modifier.size(18.dp),
                                tint = Color(0xFFFFD700)
                            )
                        }
                    }
                    
                    Spacer(modifier = Modifier.height(4.dp))
                    
                    Text(
                        text = credential.username,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.9f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    
                    if (credential.website != null) {
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = credential.website,
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.7f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    
                    Spacer(modifier = Modifier.height(4.dp))
                    
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = Color.White.copy(alpha = 0.25f)
                    ) {
                        Text(
                            text = credential.category.displayName,
                            style = MaterialTheme.typography.labelSmall,
                            color = Color.White,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
                
                Surface(
                    shape = CircleShape,
                    color = Color.White.copy(alpha = 0.2f),
                    modifier = Modifier.size(40.dp)
                ) {
                    IconButton(
                        onClick = onToggleFavorite,
                        modifier = Modifier.size(40.dp)
                    ) {
                        Icon(
                            imageVector = if (credential.isFavorite) Icons.Default.Star else Icons.Default.StarBorder,
                            contentDescription = if (credential.isFavorite) "Remove from favorites" else "Add to favorites",
                            tint = if (credential.isFavorite) Color(0xFFFFD700) else Color.White,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun CredentialItem(
    credential: Credential,
    onClick: () -> Unit,
    onToggleFavorite: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                modifier = Modifier.weight(1f),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Category icon
                Icon(
                    imageVector = when (credential.category) {
                        CredentialCategory.WORK -> Icons.Default.Work
                        CredentialCategory.SOCIAL_MEDIA -> Icons.Default.Share
                        CredentialCategory.EMAIL -> Icons.Default.Email
                        CredentialCategory.BANKING -> Icons.Default.AccountBalance
                        CredentialCategory.SHOPPING -> Icons.Default.ShoppingCart
                        CredentialCategory.ENTERTAINMENT -> Icons.Default.Movie
                        CredentialCategory.EDUCATION -> Icons.Default.School
                        CredentialCategory.GOVERNMENT -> Icons.Default.AccountBalance
                        CredentialCategory.OTHER -> Icons.Default.Lock
                    },
                    contentDescription = null,
                    modifier = Modifier.size(40.dp),
                    tint = MaterialTheme.colorScheme.primary
                )
                
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = credential.title,
                            style = MaterialTheme.typography.titleMedium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        if (credential.isFavorite) {
                            Icon(
                                imageVector = Icons.Default.Star,
                                contentDescription = "Favorite",
                                modifier = Modifier.size(16.dp),
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                    
                    Text(
                        text = credential.username,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    
                    if (credential.website != null) {
                        Text(
                            text = credential.website,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    
                    Text(
                        text = credential.category.displayName,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }
            
            IconButton(onClick = onToggleFavorite) {
                Icon(
                    imageVector = if (credential.isFavorite) Icons.Default.Star else Icons.Default.StarBorder,
                    contentDescription = if (credential.isFavorite) "Remove from favorites" else "Add to favorites",
                    tint = if (credential.isFavorite) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
