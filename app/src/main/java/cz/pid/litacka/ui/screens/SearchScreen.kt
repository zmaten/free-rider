package cz.pid.litacka.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DirectionsBus
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.SwapVert
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cz.pid.litacka.ui.components.BottomNavigationBar
import cz.pid.litacka.ui.components.LoadingDialog
import cz.pid.litacka.ui.components.TabBar
import cz.pid.litacka.ui.components.TopBar
import cz.pid.litacka.ui.theme.*

@Composable
fun SearchScreen(
    onNavigateToTickets: () -> Unit,
    onNonFunctionalClick: () -> Unit,
    showLoading: Boolean,
    onDismissLoading: () -> Unit
) {
    var selectedTabIndex by remember { mutableIntStateOf(0) }
    var selectedBottomTabIndex by remember { mutableIntStateOf(0) }
    
    Scaffold(
        bottomBar = {
            BottomNavigationBar(
                currentRoute = "search",
                onNavigate = { route ->
                    if (route == "tickets") onNavigateToTickets()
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
                title = "Search",
                rightText = "BUY A TICKET",
                onRightTextClick = onNonFunctionalClick
            )
            
            TabBar(
                tabs = listOf("ROUTES", "DEPARTURES"),
                selectedIndex = selectedTabIndex,
                onTabSelected = { selectedTabIndex = it }
            )
            
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.White)
            ) {
                // From/To Section
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(12.dp)
                                .border(2.dp, GrayText, CircleShape)
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(
                            text = "My location (±8 m)",
                            fontSize = 16.sp,
                            color = GrayDark,
                            modifier = Modifier.weight(1f)
                        )
                    }
                    
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.SwapVert,
                            contentDescription = "Swap",
                            tint = GrayText,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        HorizontalDivider(color = GrayLight)
                    }
                    
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(12.dp)
                                .background(GrayText, CircleShape)
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Text(
                            text = "To",
                            fontSize = 16.sp,
                            color = GrayText,
                            modifier = Modifier
                                .weight(1f)
                                .clickable { onNonFunctionalClick() }
                        )
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Add",
                            tint = PurplePrimary,
                            modifier = Modifier
                                .size(28.dp)
                                .border(2.dp, PurplePrimary, CircleShape)
                                .padding(4.dp)
                                .clickable { onNonFunctionalClick() }
                        )
                    }
                    
                    HorizontalDivider(
                        modifier = Modifier.padding(top = 16.dp),
                        color = GrayLight
                    )
                }
                
                // Departure time
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onNonFunctionalClick() }
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Schedule,
                        contentDescription = "Schedule",
                        tint = GrayDark,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(
                        text = "Departure now",
                        fontSize = 16.sp,
                        color = GrayText
                    )
                }
                HorizontalDivider(color = GrayLight, modifier = Modifier.padding(horizontal = 16.dp))
                
                // Route settings
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onNonFunctionalClick() }
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.Tune,
                        contentDescription = "Settings",
                        tint = PurplePrimary,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Text(
                        text = "Route settings",
                        fontSize = 16.sp,
                        color = GrayDark
                    )
                }
                
                // Advanced search card
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp)
                        .clickable { onNonFunctionalClick() },
                    shape = RoundedCornerShape(12.dp),
                    colors = CardDefaults.cardColors(containerColor = GrayLight)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.DirectionsBus,
                            contentDescription = "Bus",
                            tint = GrayDark,
                            modifier = Modifier.size(32.dp)
                        )
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = "Advanced search",
                                    fontSize = 16.sp,
                                    fontWeight = FontWeight.Medium,
                                    color = GrayDark
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Box(
                                    modifier = Modifier
                                        .background(RedAccent, RoundedCornerShape(4.dp))
                                        .padding(horizontal = 6.dp, vertical = 2.dp)
                                ) {
                                    Text(
                                        text = "Beta",
                                        fontSize = 10.sp,
                                        color = Color.White
                                    )
                                }
                            }
                            Text(
                                text = "Combine with other means",
                                fontSize = 14.sp,
                                color = GrayText
                            )
                        }
                        Switch(
                            checked = false,
                            onCheckedChange = { onNonFunctionalClick() },
                            colors = SwitchDefaults.colors(
                                checkedTrackColor = GreenPrimary
                            )
                        )
                    }
                }
                
                // Find a route button
                Button(
                    onClick = { onNonFunctionalClick() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp)
                        .height(56.dp),
                    shape = RoundedCornerShape(28.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = GreenPrimary)
                ) {
                    Text(
                        text = "Find a route",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                // Bottom tabs
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(GrayLight)
                ) {
                    listOf("FAVORITES", "HISTORY").forEachIndexed { index, tab ->
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .clickable { selectedBottomTabIndex = index }
                                .padding(vertical = 12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = tab,
                                fontSize = 14.sp,
                                fontWeight = FontWeight.Medium,
                                color = if (selectedBottomTabIndex == index) PurplePrimary else GrayText
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(3.dp)
                                    .background(
                                        if (selectedBottomTabIndex == index) PurplePrimary
                                        else Color.Transparent
                                    )
                            )
                        }
                    }
                }
                
                // Empty history
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(GrayBackground),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Routes history is empty",
                        fontSize = 16.sp,
                        color = GrayText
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
