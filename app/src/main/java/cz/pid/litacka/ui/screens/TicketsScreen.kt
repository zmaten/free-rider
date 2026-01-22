package cz.pid.litacka.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.People
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cz.pid.litacka.data.AppState
import cz.pid.litacka.ui.components.BottomNavigationBar
import cz.pid.litacka.ui.components.LoadingDialog
import cz.pid.litacka.ui.components.TabBar
import cz.pid.litacka.ui.components.TopBar
import cz.pid.litacka.ui.theme.*
import kotlinx.coroutines.delay

@Composable
fun TicketsScreen(
    onNavigateToSearch: () -> Unit,
    onNavigateToAccount: () -> Unit,
    onNavigateToTicketDetail: () -> Unit,
    onNonFunctionalClick: () -> Unit,
    showLoading: Boolean,
    onDismissLoading: () -> Unit
) {
    var selectedTabIndex by remember { mutableIntStateOf(0) }
    
    Scaffold(
        bottomBar = {
            BottomNavigationBar(
                currentRoute = "tickets",
                onNavigate = { route ->
                    if (route == "search") onNavigateToSearch()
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
                title = "My tickets",
                rightText = "HISTORY",
                onRightTextClick = onNonFunctionalClick,
                showSettingsIcon = true,
                onSettingsClick = onNavigateToAccount
            )
            
            TabBar(
                tabs = listOf("TICKETS", "PASSES"),
                selectedIndex = selectedTabIndex,
                onTabSelected = { selectedTabIndex = it }
            )
            
            when (selectedTabIndex) {
                0 -> ActiveTicketsContent(
                    onNavigateToTicketDetail = onNavigateToTicketDetail,
                    onNonFunctionalClick = onNonFunctionalClick
                )
                1 -> PassesContent(onNonFunctionalClick = onNonFunctionalClick)
            }
        }
    }
    
    LoadingDialog(
        isVisible = showLoading,
        onDismiss = onDismissLoading
    )
}

@Composable
private fun ActiveTicketsContent(
    onNavigateToTicketDetail: () -> Unit,
    onNonFunctionalClick: () -> Unit
) {
    val totalDurationMs = 30 * 60 * 1000L // 30 minutes in ms
    val initialRemainingMs = (22 * 60 + 30) * 1000L // 22 min 30 sec = 75% of 30 min
    
    var remainingMs by remember { mutableLongStateOf(0L) }
    
    LaunchedEffect(Unit) {
        val startTime = AppState.startTime
        while (true) {
            val elapsed = System.currentTimeMillis() - startTime
            val remaining = initialRemainingMs - elapsed
            
            remainingMs = if (remaining <= 0) {
                AppState.resetStartTime()
                initialRemainingMs
            } else {
                remaining
            }
            delay(100)
        }
    }
    
    val minutes = (remainingMs / 1000 / 60).toInt()
    val seconds = ((remainingMs / 1000) % 60).toInt()
    val progress = remainingMs.toFloat() / totalDurationMs
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(GrayBackground)
    ) {
        Text(
            text = "Active tickets",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = GrayDark,
            modifier = Modifier.padding(16.dp)
        )
        
        // Ticket Card
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column {
                // Ticket info row
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Price
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "36",
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold,
                            color = GrayDark
                        )
                        Text(
                            text = "CZK",
                            fontSize = 14.sp,
                            color = GrayDark
                        )
                    }
                    
                    Spacer(modifier = Modifier.width(24.dp))
                    
                    // Duration
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "30",
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Normal,
                            color = GrayDark
                        )
                        Text(
                            text = "min",
                            fontSize = 14.sp,
                            color = GrayDark
                        )
                    }
                    
                    Spacer(modifier = Modifier.width(24.dp))
                    
                    // Zone
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Row {
                            Text(
                                text = "P",
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Normal,
                                color = GrayDark
                            )
                            Column {
                                Text(
                                    text = "0",
                                    fontSize = 12.sp,
                                    color = GrayDark
                                )
                                Text(
                                    text = "B",
                                    fontSize = 12.sp,
                                    color = GrayDark
                                )
                            }
                        }
                        Text(
                            text = "Prague",
                            fontSize = 14.sp,
                            color = GrayDark
                        )
                    }
                    
                    Spacer(modifier = Modifier.width(24.dp))
                    
                    // Adult icon
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .background(OrangeAccent, RoundedCornerShape(8.dp)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.People,
                                contentDescription = "Adult",
                                tint = Color.White,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                        Text(
                            text = "adult",
                            fontSize = 14.sp,
                            color = GrayDark
                        )
                    }
                    
                    Spacer(modifier = Modifier.weight(1f))
                    
                    // Three dots menu
                    Icon(
                        imageVector = Icons.Default.MoreVert,
                        contentDescription = "More",
                        tint = GrayText,
                        modifier = Modifier
                            .size(24.dp)
                            .clickable { onNavigateToTicketDetail() }
                    )
                }
                
                // Green progress bar (visualizer)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(4.dp)
                        .padding(horizontal = 16.dp)
                ) {
                    // Background
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(GreenLight, RoundedCornerShape(2.dp))
                    )
                    // Progress - anchored to right, shrinks from left
                    Box(
                        modifier = Modifier
                            .fillMaxHeight()
                            .fillMaxWidth(progress.coerceIn(0f, 1f))
                            .align(Alignment.CenterEnd)
                            .background(GreenPrimary, RoundedCornerShape(2.dp))
                    )
                }
                
                // Time remaining
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(GreenLight)
                        .padding(12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Row {
                        Text(
                            text = "$minutes min $seconds s",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Medium,
                            color = GreenPrimary
                        )
                        Text(
                            text = " remaining",
                            fontSize = 16.sp,
                            color = GreenPrimary
                        )
                    }
                }
            }
        }
        
        Spacer(modifier = Modifier.weight(1f))
        
        // Buy a ticket button
        Button(
            onClick = { onNonFunctionalClick() },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .height(56.dp),
            shape = RoundedCornerShape(28.dp),
            colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
        ) {
            Text(
                text = "Buy a ticket",
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
private fun PassesContent(onNonFunctionalClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // Ticket icon with exclamation
        Box(
            modifier = Modifier.size(120.dp),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .background(GrayText.copy(alpha = 0.3f), RoundedCornerShape(8.dp))
            )
            Box(
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .size(36.dp)
                    .background(GrayText.copy(alpha = 0.5f), shape = androidx.compose.foundation.shape.CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "!",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White
                )
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Text(
            text = "Register this app as an identifier and use\nit for pass purchase, ticket inspection\nand check-in",
            fontSize = 16.sp,
            color = GrayText,
            textAlign = TextAlign.Center,
            lineHeight = 24.sp
        )
        
        Spacer(modifier = Modifier.weight(1f))
        
        Button(
            onClick = { onNonFunctionalClick() },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .height(56.dp),
            shape = RoundedCornerShape(28.dp),
            colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
        ) {
            Text(
                text = "Register as identifier",
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}
