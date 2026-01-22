package cz.pid.litacka.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import cz.pid.litacka.ui.components.TopBar
import cz.pid.litacka.ui.theme.GrayBackground

@Composable
fun TicketDetailScreen(
    onNavigateBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(GrayBackground)
    ) {
        TopBar(
            title = "Ticket Detail",
            showBackButton = true,
            onBackClick = onNavigateBack
        )
        
        // Empty content - to be specified in later stages
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(GrayBackground)
        )
    }
}
