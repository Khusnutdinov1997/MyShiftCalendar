package com.example.myshiftcalendar.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.myshiftcalendar.presentation.Screens
import com.example.myshiftcalendar.presentation.calendar.HomeScreen

@Composable
fun NavGraph(
    navController: NavHostController
) {
    NavHost(
        startDestination = Screens.Home.route,
        navController = navController
    ){
        composable(Screens.Home.route) {
            HomeScreen(
                navController
            )
        }
    }
}