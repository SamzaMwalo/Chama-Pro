package com.example.chamapro.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.chamapro.ui.screens.authentications.forgotpassword.ForgotPasswordScreen
import com.example.chamapro.ui.screens.authentications.login.LoginScreen
import com.example.chamapro.ui.screens.authentications.signup.SignUpScreen
import com.example.chamapro.ui.screens.onboarding.OnboardingScreen

@Composable
fun AppNavigation(navController: NavHostController, modifier: Modifier) {
    NavHost(
        navController = navController,
        startDestination = { ROUTES.Onboarding.name }
    ) {
        composable (ROUTES.Onboarding.name ) { OnboardingScreen(navController) }
        composable (ROUTES.Login.name) { LoginScreen(navController, modifier) }
        composable (ROUTES.ForgotPassword.name) { ForgotPasswordScreen(navController, modifier) }
        composable (ROUTES.SignUp.name) { SignUpScreen(navController, modifier) }
        composable (ROUTES.ForgotPassword.name) { ForgotPasswordScreen(navController, modifier) }
    }
}