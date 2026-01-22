package cz.pid.litacka.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ConfirmationNumber
import androidx.compose.material.icons.filled.LocalParking
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cz.pid.litacka.ui.theme.GrayText
import cz.pid.litacka.ui.theme.PurplePrimary

data class BottomNavItem(
    val label: String,
    val icon: ImageVector,
    val route: String,
    val hasBadge: Boolean = false
)

val bottomNavItems = listOf(
    BottomNavItem("Search", Icons.Default.Search, "search"),
    BottomNavItem("Tickets", Icons.Default.ConfirmationNumber, "tickets", hasBadge = true),
    BottomNavItem("Parking", Icons.Default.LocalParking, "parking"),
    BottomNavItem("Map", Icons.Default.Map, "map"),
    BottomNavItem("More", Icons.Default.MoreHoriz, "more")
)

@Composable
fun BottomNavigationBar(
    currentRoute: String,
    onNavigate: (String) -> Unit,
    onNonFunctionalClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceEvenly
    ) {
        bottomNavItems.forEach { item ->
            val isSelected = currentRoute == item.route
            val isClickable = item.route == "search" || item.route == "tickets"
            
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .clickable {
                        if (isClickable) {
                            onNavigate(item.route)
                        } else {
                            onNonFunctionalClick()
                        }
                    }
                    .padding(horizontal = 12.dp, vertical = 4.dp)
            ) {
                if (item.hasBadge) {
                    BadgedBox(
                        badge = {
                            Badge(
                                containerColor = PurplePrimary
                            ) {
                                Text("1", color = Color.White, fontSize = 10.sp)
                            }
                        }
                    ) {
                        Icon(
                            imageVector = item.icon,
                            contentDescription = item.label,
                            tint = if (isSelected) PurplePrimary else GrayText,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                } else {
                    Icon(
                        imageVector = item.icon,
                        contentDescription = item.label,
                        tint = if (isSelected) PurplePrimary else GrayText,
                        modifier = Modifier.size(24.dp)
                    )
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = item.label,
                    fontSize = 12.sp,
                    fontWeight = if (isSelected) FontWeight.Medium else FontWeight.Normal,
                    color = if (isSelected) PurplePrimary else GrayText
                )
            }
        }
    }
}
