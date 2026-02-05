package com.securevault.presentation.screens

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material.icons.filled.Warning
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
import com.securevault.domain.model.Document
import com.securevault.domain.model.DocumentType
import com.securevault.domain.model.isExpired
import com.securevault.domain.model.isExpiringSoon
import com.securevault.presentation.viewmodel.DocumentViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DocumentsScreen(
    onNavigateBack: () -> Unit,
    onNavigateToAddDocument: () -> Unit,
    onNavigateToDocumentDetail: (Long) -> Unit,
    viewModel: DocumentViewModel = hiltViewModel()
) {
    val documents by viewModel.documents.collectAsState()
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Documents") },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, "Back")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onNavigateToAddDocument) {
                Icon(Icons.Default.Add, "Add Document")
            }
        }
    ) { padding ->
        if (documents.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = Icons.Default.Description,
                        contentDescription = null,
                        modifier = Modifier.size(80.dp),
                        tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.6f)
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        text = "No documents yet",
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Add your IDs, licenses, and cards",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                itemsIndexed(documents, key = { _, it -> it.id }) { index, document ->
                    AnimatedDocumentItem(
                        document = document,
                        index = index,
                        onClick = { onNavigateToDocumentDetail(document.id) }
                    )
                }
            }
        }
    }
}

@Composable
fun AnimatedDocumentItem(
    document: Document,
    index: Int,
    onClick: () -> Unit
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
        
        GradientDocumentItem(
            document = document,
            onClick = onClick,
            modifier = Modifier.scale(scale)
        )
    }
}

@Composable
fun GradientDocumentItem(
    document: Document,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val documentGradient = remember(document.documentType) {
        when (document.documentType) {
            DocumentType.DRIVERS_LICENSE -> listOf(Color(0xFF667eea), Color(0xFF764ba2))
            DocumentType.PASSPORT -> listOf(Color(0xFF4facfe), Color(0xFF00f2fe))
            DocumentType.ID_CARD -> listOf(Color(0xFF43e97b), Color(0xFF38f9d7))
            DocumentType.HEALTH_INSURANCE -> listOf(Color(0xFFf093fb), Color(0xFFf5576c))
            DocumentType.VEHICLE_INSURANCE -> listOf(Color(0xFFfa709a), Color(0xFFfee140))
            DocumentType.SOCIAL_SECURITY -> listOf(Color(0xFF30cfd0), Color(0xFF330867))
            DocumentType.MEMBERSHIP_CARD -> listOf(Color(0xFFa8edea), Color(0xFFfed6e3))
            DocumentType.LOYALTY_CARD -> listOf(Color(0xFFffecd2), Color(0xFFfcb69f))
            DocumentType.OTHER -> listOf(Color(0xFF89f7fe), Color(0xFF66a6ff))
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
                .background(
                    brush = Brush.horizontalGradient(
                        colors = documentGradient
                    )
                )
                .padding(16.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(
                            text = document.title,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        if (document.isFavorite) {
                            Spacer(modifier = Modifier.width(6.dp))
                            Surface(
                                shape = CircleShape,
                                color = Color.White.copy(alpha = 0.3f),
                                modifier = Modifier.size(24.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = "Favorite",
                                    modifier = Modifier
                                        .padding(4.dp)
                                        .size(16.dp),
                                    tint = Color.White
                                )
                            }
                        }
                    }
                    
                    if (document.isExpired()) {
                        Surface(
                            shape = CircleShape,
                            color = Color(0xFFEF5350).copy(alpha = 0.9f),
                            modifier = Modifier.size(32.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Warning,
                                contentDescription = "Expired",
                                tint = Color.White,
                                modifier = Modifier.padding(6.dp)
                            )
                        }
                    } else if (document.isExpiringSoon()) {
                        Surface(
                            shape = CircleShape,
                            color = Color(0xFFFFB74D).copy(alpha = 0.9f),
                            modifier = Modifier.size(32.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Warning,
                                contentDescription = "Expiring Soon",
                                tint = Color.White,
                                modifier = Modifier.padding(6.dp)
                            )
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = Color.White.copy(alpha = 0.2f)
                ) {
                    Text(
                        text = document.documentType.displayName,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
                
                if (document.documentNumber != null) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = document.documentNumber,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.9f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
                
                if (document.expiryDate != null) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Expires: ${document.expiryDate}",
                            style = MaterialTheme.typography.bodySmall,
                            color = if (document.isExpired() || document.isExpiringSoon())
                                Color.White
                            else
                                Color.White.copy(alpha = 0.8f),
                            fontWeight = if (document.isExpired() || document.isExpiringSoon())
                                FontWeight.Bold
                            else
                                FontWeight.Normal
                        )
                    }
                }
                
                if (document.issuedBy != null) {
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Issued by: ${document.issuedBy}",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color.White.copy(alpha = 0.7f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}
