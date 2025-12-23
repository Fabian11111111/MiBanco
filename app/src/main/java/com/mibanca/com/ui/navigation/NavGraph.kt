package com.mibanca.com.ui.theme

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.mibanca.com.ui.cards.CardsScreen
import com.mibanca.com.ui.home.HomeScreen
import com.mibanca.com.ui.login.LoginScreen
import com.mibanca.com.ui.movements.MovementsScreen
import com.mibanca.com.ui.navigation.Routes
import com.mibanca.com.ui.pay.PayScreen

@Composable
fun NavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.LOGIN
    ) {

        composable(Routes.LOGIN) {
            LoginScreen(
                navController = navController,
                viewModel = hiltViewModel()
            )
        }

        composable(Routes.HOME) {
            HomeScreen(
                navController = navController,
                viewModel = hiltViewModel()
            )
        }

        composable(Routes.CARDS) {
            CardsScreen(
                navController = navController,
                viewModel = hiltViewModel()
            )
        }

        composable(Routes.PAY) {
            PayScreen(
                navController = navController,
                viewModel = hiltViewModel()
                    )
        }

        composable(Routes.MOVEMENTS) {
            MovementsScreen(
                navController = navController,
                viewModel = hiltViewModel()
            )
        }
    }
}