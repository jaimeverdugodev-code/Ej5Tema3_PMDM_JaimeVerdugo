package com.example.camisas_api

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.camisas_api.ui.screens.CamisasScreen
import com.example.camisas_api.ui.screens.LoginScreen
import com.example.camisas_api.ui.screens.RegisterScreen
import com.google.firebase.auth.FirebaseAuth

@Composable
fun AppNav() {
    val navController = rememberNavController()
    val startDestination = if (FirebaseAuth.getInstance().currentUser != null) "home" else "login"

    NavHost(navController = navController, startDestination = startDestination) {
        composable("login") {
            LoginScreen(navController)
        }
        composable("register") {
            RegisterScreen(navController)
        }
        composable("home") {
            CamisasScreen(navController = navController)
        }
    }
}
