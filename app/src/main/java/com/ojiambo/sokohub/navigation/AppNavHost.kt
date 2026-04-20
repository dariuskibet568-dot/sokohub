package com.ojiambo.sokohub.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ojiambo.sokohub.ui.screens.about.AboutScreen
import com.ojiambo.sokohub.ui.screens.auth.loginScreen
import com.ojiambo.sokohub.ui.screens.auth.RegisterScreen
import com.ojiambo.sokohub.ui.screens.home.HomeScreen
import com.ojiambo.sokohub.ui.screens.intent.IntentScreens
import com.ojiambo.sokohub.ui.screens.onboarding.OnboardingScreen
import com.ojiambo.sokohub.ui.screens.scaffold.ScaffoldScreen
import com.ojiambo.sokohub.ui.screens.service.ServiceScreen
import com.ojiambo.sokohub.ui.screens.splash.SplashScreen

@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUTE_SPLASH
) {

    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(ROUTE_HOME) {
            HomeScreen(navController)
        }
        composable(ROUTE_ABOUT){
            AboutScreen(navController)
        }
        composable(ROUTE_LOGIN) {
            loginScreen(navController)
        }
        composable(ROUTE_SERVICE){
            ServiceScreen(navController)
        }
        composable(ROUTE_INTENT){
            IntentScreens(navController)
        }
        composable(ROUTE_ONBOARDING){
            OnboardingScreen(navController)
        }
        composable(ROUTE_REGISTER){
            RegisterScreen(navController)
        }
        composable(ROUTE_SPLASH){
            SplashScreen(  navController)
        }
        composable(ROUTE_SCAFFOLD){
            ScaffoldScreen(navController)
        }

    }
}