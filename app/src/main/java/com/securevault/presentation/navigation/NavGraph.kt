package com.securevault.presentation.navigation

import androidx.compose.runtime.*
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.securevault.presentation.screens.AddCardScreen
import com.securevault.presentation.screens.CardDetailScreen
import com.securevault.presentation.screens.HomeScreen
import com.securevault.presentation.screens.LockScreen
import com.securevault.presentation.screens.SettingsScreen
import com.securevault.presentation.screens.CardScannerScreen
import com.securevault.presentation.screens.DocumentsScreen
import com.securevault.presentation.screens.AddDocumentScreen
import com.securevault.presentation.screens.CredentialsScreen
import com.securevault.presentation.screens.AddCredentialScreen

sealed class Screen(val route: String) {
    object Lock : Screen("lock")
    object Home : Screen("home")
    object AddCard : Screen("add_card")
    object CardScanner : Screen("card_scanner")
    object Settings : Screen("settings")
    object Documents : Screen("documents")
    object AddDocument : Screen("add_document")
    object DocumentDetail : Screen("document_detail/{documentId}") {
        fun createRoute(documentId: Long) = "document_detail/$documentId"
    }
    object Credentials : Screen("credentials")
    object AddCredential : Screen("add_credential")
    object CredentialDetail : Screen("credential_detail/{credentialId}") {
        fun createRoute(credentialId: Long) = "credential_detail/$credentialId"
    }
    object CardDetail : Screen("card_detail/{cardId}") {
        fun createRoute(cardId: Long) = "card_detail/$cardId"
    }
}

@Composable
fun NavGraph(
    shouldShowLockScreen: Boolean = false,
    onLockScreenDismissed: () -> Unit = {}
) {
    val navController = rememberNavController()
    var isAuthenticated by remember { mutableStateOf(false) }
    var lockScreenPending by remember { mutableStateOf(false) }
    
    // Track when lock screen should show but delay navigation
    LaunchedEffect(shouldShowLockScreen) {
        if (shouldShowLockScreen && isAuthenticated) {
            lockScreenPending = true
        }
    }
    
    val startDestination = Screen.Lock.route
    
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Lock.route) {
            LockScreen(
                onAuthenticated = {
                    isAuthenticated = true
                    lockScreenPending = false
                    onLockScreenDismissed()
                    navController.navigate(Screen.Home.route) {
                        popUpTo(Screen.Lock.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.Home.route) {
            // Check if lock screen should show before entering Home
            LaunchedEffect(lockScreenPending) {
                if (lockScreenPending) {
                    isAuthenticated = false
                    lockScreenPending = false
                    navController.navigate(Screen.Lock.route) {
                        popUpTo(Screen.Home.route) { inclusive = false }
                    }
                }
            }
            
            HomeScreen(
                onNavigateToAddCard = {
                    navController.navigate(Screen.AddCard.route)
                },
                onNavigateToCardDetail = { cardId ->
                    navController.navigate(Screen.CardDetail.createRoute(cardId))
                },
                onNavigateToScanner = {
                    navController.navigate(Screen.CardScanner.route)
                },
                onNavigateToSettings = {
                    navController.navigate(Screen.Settings.route)
                },
                onNavigateToDocuments = {
                    navController.navigate(Screen.Documents.route)
                },
                onNavigateToCredentials = {
                    navController.navigate(Screen.Credentials.route)
                }
            )
        }
        
        composable(Screen.Documents.route) {
            DocumentsScreen(
                onNavigateBack = {
                    navController.popBackStack(Screen.Home.route, inclusive = false)
                },
                onNavigateToAddDocument = {
                    navController.navigate(Screen.AddDocument.route)
                },
                onNavigateToDocumentDetail = { documentId ->
                    navController.navigate(Screen.DocumentDetail.createRoute(documentId))
                }
            )
        }
        
        composable(Screen.AddDocument.route) {
            AddDocumentScreen(
                onNavigateBack = {
                    if (!navController.popBackStack()) {
                        navController.navigate(Screen.Documents.route) {
                            popUpTo(Screen.Home.route) { inclusive = false }
                        }
                    }
                }
            )
        }
        
        composable(
            route = Screen.DocumentDetail.route,
            arguments = listOf(navArgument("documentId") { type = NavType.LongType })
        ) { backStackEntry ->
            val documentId = backStackEntry.arguments?.getLong("documentId") ?: 0L
            AddDocumentScreen(
                documentId = documentId,
                onNavigateBack = {
                    if (!navController.popBackStack()) {
                        navController.navigate(Screen.Documents.route) {
                            popUpTo(Screen.Home.route) { inclusive = false }
                        }
                    }
                }
            )
        }
        
        composable(Screen.Settings.route) {
            SettingsScreen(
                onNavigateBack = {
                    navController.popBackStack(Screen.Home.route, inclusive = false)
                }
            )
        }
        
        composable(
            route = Screen.CardScanner.route
        ) {
            CardScannerScreen(
                onScanComplete = { cardNumber, expiryMonth, expiryYear, holderName ->
                    // Log the scanned data
                    com.securevault.util.Logger.d("NavGraph", "Scanned: $cardNumber, $expiryMonth/$expiryYear, $holderName")
                    
                    // Navigate to AddCard with scanned data
                    navController.navigate(
                        "${Screen.AddCard.route}?cardNumber=$cardNumber" +
                        "&expiryMonth=${expiryMonth ?: ""}" +
                        "&expiryYear=${expiryYear ?: ""}" +
                        "&holderName=${holderName ?: ""}"
                    ) {
                        // Remove scanner from back stack
                        popUpTo(Screen.CardScanner.route) { inclusive = true }
                    }
                },
                onNavigateBack = {
                    if (!navController.popBackStack()) {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Home.route) { inclusive = false }
                        }
                    }
                }
            )
        }
        
        composable(
            route = Screen.AddCard.route + "?cardNumber={cardNumber}&expiryMonth={expiryMonth}&expiryYear={expiryYear}&holderName={holderName}",
            arguments = listOf(
                navArgument("cardNumber") { 
                    type = NavType.StringType
                    defaultValue = ""
                },
                navArgument("expiryMonth") { 
                    type = NavType.StringType
                    defaultValue = ""
                },
                navArgument("expiryYear") { 
                    type = NavType.StringType
                    defaultValue = ""
                },
                navArgument("holderName") { 
                    type = NavType.StringType
                    defaultValue = ""
                }
            )
        ) { backStackEntry ->
            val cardNumber = backStackEntry.arguments?.getString("cardNumber")?.takeIf { it.isNotEmpty() }
            val expiryMonth = backStackEntry.arguments?.getString("expiryMonth")?.toIntOrNull()
            val expiryYear = backStackEntry.arguments?.getString("expiryYear")?.toIntOrNull()
            val holderName = backStackEntry.arguments?.getString("holderName")?.takeIf { it.isNotEmpty() }
            
            AddCardScreen(
                scannedCardNumber = cardNumber,
                scannedExpiryMonth = expiryMonth,
                scannedExpiryYear = expiryYear,
                scannedHolderName = holderName,
                onNavigateBack = {
                    if (!navController.popBackStack()) {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Home.route) { inclusive = false }
                        }
                    }
                }
            )
        }
        
        composable(
            route = Screen.CardDetail.route,
            arguments = listOf(navArgument("cardId") { type = NavType.LongType })
        ) { backStackEntry ->
            val cardId = backStackEntry.arguments?.getLong("cardId") ?: 0L
            CardDetailScreen(
                cardId = cardId,
                onNavigateBack = {
                    navController.popBackStack(Screen.Home.route, inclusive = false)
                }
            )
        }
        
        composable(Screen.Credentials.route) {
            CredentialsScreen(
                onNavigateToAddCredential = {
                    navController.navigate(Screen.AddCredential.route)
                },
                onNavigateToCredentialDetail = { credentialId ->
                    navController.navigate(Screen.CredentialDetail.createRoute(credentialId))
                },
                onNavigateBack = {
                    navController.popBackStack(Screen.Home.route, inclusive = false)
                }
            )
        }
        
        composable(Screen.AddCredential.route) {
            AddCredentialScreen(
                onNavigateBack = {
                    if (!navController.popBackStack()) {
                        navController.navigate(Screen.Credentials.route) {
                            popUpTo(Screen.Home.route) { inclusive = false }
                        }
                    }
                }
            )
        }
        
        composable(
            route = Screen.CredentialDetail.route,
            arguments = listOf(navArgument("credentialId") { type = NavType.LongType })
        ) { backStackEntry ->
            val credentialId = backStackEntry.arguments?.getLong("credentialId") ?: 0L
            AddCredentialScreen(
                credentialId = credentialId,
                onNavigateBack = {
                    if (!navController.popBackStack()) {
                        navController.navigate(Screen.Credentials.route) {
                            popUpTo(Screen.Home.route) { inclusive = false }
                        }
                    }
                }
            )
        }
    }
}
