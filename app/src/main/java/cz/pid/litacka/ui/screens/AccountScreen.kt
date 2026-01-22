package cz.pid.litacka.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cz.pid.litacka.ui.components.BottomNavigationBar
import cz.pid.litacka.ui.components.LoadingDialog
import cz.pid.litacka.ui.components.TopBar
import cz.pid.litacka.ui.theme.*

data class AccountMenuItem(
    val icon: ImageVector,
    val title: String,
    val route: String? = null
)

@Composable
fun AccountScreen(
    onNavigateBack: () -> Unit,
    onNavigateToProfile: () -> Unit,
    onNavigateToSearch: () -> Unit,
    onNavigateToTickets: () -> Unit,
    onNonFunctionalClick: () -> Unit,
    showLoading: Boolean,
    onDismissLoading: () -> Unit
) {
    val menuItems = listOf(
        AccountMenuItem(Icons.Default.Person, "Profile", "profile"),
        AccountMenuItem(Icons.Default.Badge, "My passes", null)
    )
    
    val settingsItems = listOf(
        AccountMenuItem(Icons.Default.ConfirmationNumber, "Tickets and passes"),
        AccountMenuItem(Icons.Default.LocalParking, "Parking"),
        AccountMenuItem(Icons.Default.Receipt, "Receipts"),
        AccountMenuItem(Icons.Default.Notifications, "Notifications")
    )
    
    Scaffold(
        bottomBar = {
            BottomNavigationBar(
                currentRoute = "account",
                onNavigate = { route ->
                    when (route) {
                        "search" -> onNavigateToSearch()
                        "tickets" -> onNavigateToTickets()
                    }
                },
                onNonFunctionalClick = onNonFunctionalClick
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            TopBar(
                title = "Account",
                showBackButton = true,
                onBackClick = onNavigateBack
            )
            
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.White)
            ) {
                // Profile and My passes items
                menuItems.forEach { item ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                if (item.route == "profile") {
                                    onNavigateToProfile()
                                } else {
                                    onNonFunctionalClick()
                                }
                            }
                            .padding(horizontal = 16.dp, vertical = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = item.title,
                            tint = PurplePrimary,
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(
                            text = item.title,
                            fontSize = 16.sp,
                            color = GrayDark
                        )
                    }
                    HorizontalDivider(color = GrayLight)
                }
                
                // Settings section header
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(GrayBackground)
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    Text(
                        text = "Settings",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = GrayDark
                    )
                }
                
                // Settings items
                settingsItems.forEach { item ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onNonFunctionalClick() }
                            .padding(horizontal = 16.dp, vertical = 16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = item.title,
                            tint = PurplePrimary,
                            modifier = Modifier.size(28.dp)
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(
                            text = item.title,
                            fontSize = 16.sp,
                            color = GrayDark
                        )
                    }
                    HorizontalDivider(color = GrayLight)
                }
                
                // Gray background for the rest
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(GrayBackground)
                )
            }
        }
    }
    
    LoadingDialog(
        isVisible = showLoading,
        onDismiss = onDismissLoading
    )
}
