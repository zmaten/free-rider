package cz.pid.litacka.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cz.pid.litacka.data.UserRepository
import cz.pid.litacka.ui.components.BottomNavigationBar
import cz.pid.litacka.ui.components.LoadingDialog
import cz.pid.litacka.ui.components.TopBar
import cz.pid.litacka.ui.theme.*

@Composable
fun ProfileScreen(
    onNavigateBack: () -> Unit,
    onNavigateToSearch: () -> Unit,
    onNavigateToTickets: () -> Unit,
    onNonFunctionalClick: () -> Unit,
    showLoading: Boolean,
    onDismissLoading: () -> Unit
) {
    val user = UserRepository.currentUser
    
    Scaffold(
        bottomBar = {
            BottomNavigationBar(
                currentRoute = "profile",
                onNavigate = { route ->
                    when (route) {
                        "search" -> onNavigateToSearch()
                        "tickets" -> onNavigateToTickets()
                    }
                },
                onNonFunctionalClick = onNonFunctionalClick
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { onNonFunctionalClick() },
                containerColor = GreenPrimary,
                contentColor = Color.White
            ) {
                Icon(
                    imageVector = Icons.Default.Edit,
                    contentDescription = "Edit"
                )
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            TopBar(
                title = "Profile",
                showBackButton = true,
                onBackClick = onNavigateBack,
                showMoreIcon = true,
                onMoreClick = onNonFunctionalClick
            )
            
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(GrayBackground)
            ) {
                // Profile card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Profile image placeholder
                        Box(
                            modifier = Modifier.size(120.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(100.dp)
                                    .clip(CircleShape)
                                    .background(GrayLight)
                                    .border(3.dp, GrayLight, CircleShape),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Person,
                                    contentDescription = "Profile",
                                    tint = GrayText,
                                    modifier = Modifier.size(60.dp)
                                )
                            }
                            // Red X button
                            Box(
                                modifier = Modifier
                                    .align(Alignment.BottomEnd)
                                    .size(32.dp)
                                    .clip(CircleShape)
                                    .background(RedAccent),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Remove",
                                    tint = Color.White,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                        
                        Spacer(modifier = Modifier.height(16.dp))
                        
                        Text(
                            text = user.email,
                            fontSize = 18.sp,
                            fontWeight = FontWeight.Bold,
                            color = GrayDark
                        )
                        
                        Text(
                            text = user.name,
                            fontSize = 16.sp,
                            color = GrayText
                        )
                    }
                }
                
                // Profile details
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                ) {
                    ProfileField("Date of birth", user.dateOfBirth)
                    ProfileField("ISIC", user.isic)
                    ProfileField("Phone number", user.phoneNumber)
                    ProfileField("Verification code", user.verificationCode)
                    ProfileField(
                        "Tariff type",
                        "${user.tariffType} (${user.tariffValidFrom} - ${user.tariffValidTo})"
                    )
                }
            }
        }
    }
    
    LoadingDialog(
        isVisible = showLoading,
        onDismiss = onDismissLoading
    )
}

@Composable
private fun ProfileField(label: String, value: String) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
    ) {
        Text(
            text = label,
            fontSize = 16.sp,
            fontWeight = FontWeight.Medium,
            color = GrayDark
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = value,
            fontSize = 14.sp,
            color = GrayText
        )
    }
}
