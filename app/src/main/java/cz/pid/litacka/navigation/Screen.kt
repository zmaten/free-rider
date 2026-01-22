package cz.pid.litacka.navigation

sealed class Screen(val route: String) {
    data object Splash : Screen("splash")
    data object Search : Screen("search")
    data object Tickets : Screen("tickets")
    data object Account : Screen("account")
    data object Profile : Screen("profile")
    data object TicketDetail : Screen("ticket_detail")
}
