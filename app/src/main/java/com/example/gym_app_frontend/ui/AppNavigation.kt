package com.example.gym_app_frontend.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gym_app_frontend.ui.screens.HomeScreen
import com.example.gym_app_frontend.ui.screens.LoginScreen
import com.example.gym_app_frontend.ui.screens.SignUpScreen
import com.example.gym_app_frontend.ui.screens.WelcomeScreen

/** The "address" of each screen. */
object Routes {
    const val WELCOME = "welcome"
    const val SIGN_UP = "sign_up"
    const val LOGIN = "login"
    const val HOME = "home"
}

/** The app map: which screen lives at each route and how to move between them. */
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.WELCOME) {
        composable(Routes.WELCOME) {
            WelcomeScreen(
                onSignUpClick = { navController.navigate(Routes.SIGN_UP) },
                onLoginClick = { navController.navigate(Routes.LOGIN) },
            )
        }
        composable(Routes.SIGN_UP) {
            SignUpScreen(
                onAccountCreated = { goToHome(navController) },
                onGoToLogin = { navController.navigate(Routes.LOGIN) },
            )
        }
        composable(Routes.LOGIN) {
            LoginScreen(
                onLoginSuccess = { goToHome(navController) },
                onGoToSignUp = { navController.navigate(Routes.SIGN_UP) },
            )
        }
        composable(Routes.HOME) {
            HomeScreen()
        }
    }
}

// After logging in, remove Welcome/Login/SignUp from the back stack,
// so pressing "back" on Home closes the app instead of returning to login.
private fun goToHome(navController: NavController) {
    navController.navigate(Routes.HOME) {
        popUpTo(Routes.WELCOME) { inclusive = true }
    }
}
