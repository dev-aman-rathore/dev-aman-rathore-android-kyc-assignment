package com.example.androidkycapp.ui.screen

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import kotlinx.serialization.Serializable

object Routes {
    @Serializable
    object Accounts

    @Serializable
    data class AccountDetails(val customerId: Int)

    @Serializable
    data class Camera(val customerId: Int)
}

@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.Accounts
    ) {
        composable<Routes.Accounts> {
            AccountScreen(
                onCustomerClick = { customer ->
                    navController.navigate(Routes.AccountDetails(customer.id))
                }
            )
        }

        composable<Routes.AccountDetails> {
            val route = it.toRoute<Routes.AccountDetails>()
            AccountDetailsScreen(
                customerId = route.customerId,
                onBack = { navController.popBackStack() },
                onDoKyc = {
                    navController.navigate(Routes.Camera(route.customerId))
                }
            )
        }

        composable<Routes.Camera> {
            val route = it.toRoute<Routes.Camera>()
            CameraScreen(
                customerId = route.customerId,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
