package com.example.myshiftcalendar.presentation

sealed class Screens(
    val route: String
) {
    object Home: Screens(route = "home_screen")
    object Stats: Screens(route = "stats_screen")
    object Settings: Screens(route = "setting_screen")
}