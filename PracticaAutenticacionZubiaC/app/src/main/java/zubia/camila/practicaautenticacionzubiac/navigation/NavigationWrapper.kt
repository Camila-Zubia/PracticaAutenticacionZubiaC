package zubia.camila.practicaautenticacionzubiac.navigation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.google.firebase.auth.FirebaseAuth
import zubia.camila.practicaautenticacionzubiac.screens.HomeScreen
import zubia.camila.practicaautenticacionzubiac.screens.InicioScreen
import zubia.camila.practicaautenticacionzubiac.screens.LoginScreen
import zubia.camila.practicaautenticacionzubiac.screens.SignUpScreen

@Composable
fun NavigationWrapper(innerPadding: PaddingValues, navHostController: NavHostController, auth: FirebaseAuth) {

    NavHost(navController = navHostController, startDestination = "home"){
        composable("initial") {
            InicioScreen(navigateToLogin = { navHostController.navigate("logIn") },
                navigateToSignUp = { navHostController.navigate("signUp") })
        }
        composable("logIn") {
            LoginScreen(auth){ navHostController.navigate("home") }
        }
        composable("signUp") {
            SignUpScreen(auth)
        }
        composable("home") {
            HomeScreen()
        }
    }
}