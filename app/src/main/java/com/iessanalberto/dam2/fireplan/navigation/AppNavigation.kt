package com.iessanalberto.dam2.probandologinfirebase.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.iessanalberto.dam2.fireplan.screens.AddScreen
import com.iessanalberto.dam2.fireplan.screens.EditDeleteScreen
import com.iessanalberto.dam2.fireplan.screens.LoginScreen
import com.iessanalberto.dam2.fireplan.screens.MainScreen
import com.iessanalberto.dam2.fireplan.screens.RegisterScreen
import com.iessanalberto.dam2.fireplan.screens.RememberPasswordScreen


@Composable
fun AppNavigation(){
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = AppScreens.LoginScreen.route){

        // LoginScreen
        composable( route = AppScreens.LoginScreen.route) {
            LoginScreen(
                onLoginSuccess = {navController.navigate(AppScreens.MainScreen.route)},
                onRegisterButton = {navController.navigate(AppScreens.RegisterScreen.route)},
                onPasswordForget = {navController.navigate(AppScreens.RememberPasswordScreen.route)}
            ) }
        // RegisterScreen
        composable( route = AppScreens.RegisterScreen.route) {
            RegisterScreen(
                onBackButton = { navController.popBackStack() },
                onRegisterSuccess = { navController.navigate(AppScreens.LoginScreen.route) }
            ) }
        // RememberPassword
        composable(route = AppScreens.RememberPasswordScreen.route) {
            RememberPasswordScreen(
                onBackButton = { navController.popBackStack() }
            ) }
        // MainScreen - pasamos id como argumento
        composable( route = AppScreens.MainScreen.route){
            MainScreen(
                onBackButton = { navController.popBackStack() },
                // Forma de pasar id por navegacion apartir de una lamda
                onCardPress = { id ->
                    navController.navigate("${AppScreens.EditDeleteScreen.route}/$id")
                },
                onAddButton = { navController.navigate(AppScreens.AddScreen.route) },
                onProfileButton = { navController.navigate(AppScreens.EditProfileScreen.route) }
            ) }
        // AddScreen
        composable(route = AppScreens.AddScreen.route) {
            AddScreen(
                onBackButton = {navController.popBackStack() }
            )
        }

        // EditDeleteScreen - Navegacion con argumentos
        composable( route = AppScreens.EditDeleteScreen.route + "/{id}",
            arguments = listOf(navArgument(name = "id") {type = NavType.StringType})
        ) {
            backStackEntry ->
            val id = backStackEntry.arguments?.getString("id") ?: ""
            EditDeleteScreen(
                onBackButton = { navController.navigate(AppScreens.MainScreen.route)
                },
                id = id
            ) }
    }
}