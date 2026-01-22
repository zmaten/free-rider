package cz.pid.litacka.navigation

import androidx.compose.runtime.*
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import cz.pid.litacka.data.AppState
import cz.pid.litacka.ui.screens.*

@Composable
fun NavGraph(
    navController: NavHostController,
    startDestination: String = Screen.Splash.route
) {
    var showLoading by remember { mutableStateOf(false) }
    
    val onNonFunctionalClick: () -> Unit = {
        showLoading = true
    }
    
    val onDismissLoading: () -> Unit = {
        showLoading = false
    }
    
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Splash.route) {
            SplashScreen(
                onSplashComplete = {
                    AppState.initializeStartTime()
                    navController.navigate(Screen.Search.route) {
                        popUpTo(Screen.Splash.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.Search.route) {
            SearchScreen(
                onNavigateToTickets = {
                    navController.navigate(Screen.Tickets.route)
                },
                onNonFunctionalClick = onNonFunctionalClick,
                showLoading = showLoading,
                onDismissLoading = onDismissLoading
            )
        }
        
        composable(Screen.Tickets.route) {
            TicketsScreen(
                onNavigateToSearch = {
                    navController.navigate(Screen.Search.route) {
                        popUpTo(Screen.Search.route) { inclusive = true }
                    }
                },
                onNavigateToAccount = {
                    navController.navigate(Screen.Account.route)
                },
                onNavigateToTicketDetail = {
                    navController.navigate(Screen.TicketDetail.route)
                },
                onNonFunctionalClick = onNonFunctionalClick,
                showLoading = showLoading,
                onDismissLoading = onDismissLoading
            )
        }
        
        composable(Screen.Account.route) {
            AccountScreen(
                onNavigateBack = {
                    navController.popBackStack()
                },
                onNavigateToProfile = {
                    navController.navigate(Screen.Profile.route)
                },
                onNavigateToSearch = {
                    navController.navigate(Screen.Search.route) {
                        popUpTo(Screen.Search.route) { inclusive = true }
                    }
                },
                onNavigateToTickets = {
                    navController.navigate(Screen.Tickets.route) {
                        popUpTo(Screen.Search.route)
                    }
                },
                onNonFunctionalClick = onNonFunctionalClick,
                showLoading = showLoading,
                onDismissLoading = onDismissLoading
            )
        }
        
        composable(Screen.Profile.route) {
            ProfileScreen(
                onNavigateBack = {
                    navController.popBackStack()
                },
                onNavigateToSearch = {
                    navController.navigate(Screen.Search.route) {
                        popUpTo(Screen.Search.route) { inclusive = true }
                    }
                },
                onNavigateToTickets = {
                    navController.navigate(Screen.Tickets.route) {
                        popUpTo(Screen.Search.route)
                    }
                },
                onNonFunctionalClick = onNonFunctionalClick,
                showLoading = showLoading,
                onDismissLoading = onDismissLoading
            )
        }
        
        composable(Screen.TicketDetail.route) {
            TicketDetailScreen(
                onNavigateBack = {
                    navController.popBackStack()
                }
            )
        }
    }
}
