package com.example.applicationbar.ui.components

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.applicationbar.ui.screens.InfoScreen
import com.example.applicationbar.ui.screens.MainScreen
import com.example.applicationbar.ui.screens.SettingsScreen

@Composable
fun ScaffoldApp() {
    val navController = rememberNavController()
    NavHost (
        navController = navController,
        startDestination = "home"

    ) {
        composable(route ="home") {MainScreen(navController)}
        composable(route ="settings") { SettingsScreen(navController) }
        composable(route ="info") {InfoScreen(navController)}
}
}