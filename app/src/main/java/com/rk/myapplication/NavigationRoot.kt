package com.rk.myapplication

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import com.rk.auth.presentation.intro.IntroScreenRoot
import com.rk.auth.presentation.register.RegisterScreenRoot

@Composable
fun NavigationRoot(
    navController: NavHostController,
) {

    NavHost(
        navController = navController,
        startDestination = "auth"
    ) {
        authGraph(navController)
    }
}

private fun NavGraphBuilder.authGraph(navController: NavController) {
    navigation(
        startDestination = "intro",
        route = "auth"
    ) {
        composable("intro") {
            IntroScreenRoot(
                onSignUpClick = {
                    navController.navigate("register")
                },
                onSignInClick = {
                    navController.navigate("login")
                }
            )
        }

        composable("register") {
            RegisterScreenRoot(
                // This lambda is invoked when the user clicks the "Sign In" button on the Register screen.
                onSignInClick = {
                    // We navigate to the "login" destination.`
                    navController.navigate("login") {
                        // popUpTo specifies that when navigating to "login",
                        // we should pop destinations off the back stack UNTIL we reach "register".
                        popUpTo("register") {
                            // inclusive = true means that the "register" destination itself
                            // will ALSO be popped from the back stack.
                            // So, after this navigation, "register" will no longer be in the back stack.
                            // If inclusive was false (the default), "register" would remain as the
                            // top-most item in the back stack after "login" is pushed.
                            inclusive = true

                            // saveState = true means that the state of all popped destinations
                            // (in this case, "register" because inclusive is true) will be saved.
                            // This allows their state to be restored if the user navigates back to them later.
                            saveState = true
                        }
                        // restoreState = true means that if there's any previously saved state
                        // associated with the "login" destination (e.g., if we navigated away from
                        // "login" and saved its state before), that state will be restored.
                        // This is often used in conjunction with saveState = true on the popUpTo
                        // to ensure a seamless user experience when navigating back and forth.
                        restoreState = true
                    }
                },
                onSuccessfulRegistration = {
                    navController.navigate("login")
                }
            )
        }
        composable("login") {
            Text(text = "Login")
        }

    }
}