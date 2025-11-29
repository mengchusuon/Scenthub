package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        installSplashScreen()
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                val navController = rememberNavController()
                AppNavGraph(navController = navController)
            }
        }
    }
}

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = "Login",
        modifier = Modifier.fillMaxSize()
    ) {
        composable("Login") {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate("Home") {
                        popUpTo("Login") { inclusive = true }
                    }
                },
                onForgotPasswordClicked = { navController.navigate("ForgetPassword") },
                onSignUpClicked = { navController.navigate("SignUp") }
            )
        }

        composable("Home") {
            HomeScreen(
                navController = navController,
                onLogOut = {
                    navController.navigate("Login") {
                        popUpTo(navController.graph.startDestinationId) {
                            inclusive = true
                        }
                    }
                }
            )
        }

        composable("Cart") {
            CartScreen(
                onBackClicked = {
                    // This will navigate back from CartScreen to HomeScreen
                    navController.popBackStack()
                },
                onSearchClicked = {
                    // Add the navigation logic for the search icon
                    navController.navigate("Search")
                },
                onCheckoutClicked = {
                    navController.navigate("Checkout")
                }
            )
        }

        composable("Checkout") {
            CheckoutScreen(
                onBackClicked = {
                    // This will navigate back from CheckoutScreen to CartScreen
                    navController.popBackStack()
                },
                onSearchClicked = {
                    navController.navigate("Search")
                },
                onPayNowClicked = {
                    navController.navigate("ConfirmOrder")
                }
            )
        }

        composable("ConfirmOrder") {
            ConfirmOrderScreen(
                onBackClicked = {
                    // This will navigate back from ConfirmOrderScreen to CheckoutScreen
                    navController.popBackStack()
                },
                // This line now correctly handles the icon click
                onLocationIconClicked = { navController.navigate("Address") }
            )
        }

        // --- START OF EDIT ---
        // 3. Add the new destination for the AddressScreen
        composable("Address") {
            AddressScreen(
                onBackClicked = {
                    // This will navigate back from AddressScreen to ConfirmOrderScreen
                    navController.popBackStack()
                },
                onAddNewAddressClicked = {
                    // TODO: Handle navigation to a screen for adding a new address
                },
                onEditAddressClicked = { addressId ->
                    // TODO: Handle navigation to a screen for editing an address
                }
            )
        }
        // --- END OF EDIT ---

        composable("SignUp") {
            SignUp(
                onBackClicked = { navController.popBackStack() },
                onSignUpSuccess = { navController.popBackStack() }
            )
        }

        composable("ForgetPassword") {
            ForgetPassword(
                onBackClicked = { navController.popBackStack() },
                onContinueClicked = { navController.navigate("OtpScreen") }
            )
        }

        composable("OtpScreen") {
            OtpScreen(
                onBackClicked = { navController.popBackStack() },
                onContinueClicked = {
                    navController.navigate("Home") {
                        popUpTo("Login") { inclusive = true }
                    }
                }
            )
        }

        composable("MyAccount") {
            MyAccountScreen( // <--- Point to the correct screen
                onBackClicked = {
                    navController.popBackStack()
                },
                onSaveClicked = {
                    // TODO: Add logic to save user data
                    navController.popBackStack() // Go back after saving
                }
            )
        }

        composable("Search") {
            SearchScreen(
                onCloseClicked = {
                    navController.popBackStack()
                }
            )
        }
    }
}
