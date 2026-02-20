package com.example.govtschemefinder.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.govtschemefinder.ui.screens.HomeScreen
import com.example.govtschemefinder.ui.screens.LoginScreen
import com.example.govtschemefinder.ui.screens.OtpScreen
import com.example.govtschemefinder.viewmodel.AuthViewModel

@Composable
fun AppNav(navController: NavHostController) {

    // 🔥 SINGLE INSTANCE
    val authViewModel: AuthViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {

        composable("login") {
            LoginScreen(
                onOtpSent = {
                    navController.navigate("otp")
                },
                authViewModel = authViewModel
            )
        }

        composable("otp") {
            OtpScreen(
                onOtpVerified = {
                    navController.navigate("home") {
                        popUpTo("login") { inclusive = true }
                    }
                },
                onGoBackToLogin = {
                    navController.popBackStack("login", false)
                },
                authViewModel = authViewModel
            )
        }

        composable("home") {
            HomeScreen()
        }
    }
}