package com.iessanalberto.dam2.probandologinfirebase.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.iessanalberto.dam2.fireplan.screens.EditDeleteScreen
import com.iessanalberto.dam2.fireplan.screens.LoginScreen
import com.iessanalberto.dam2.fireplan.screens.MainScreen
import com.iessanalberto.dam2.fireplan.screens.RegisterScreen


@Composable
fun AppNavigation(){
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = AppScreens.LoginScreen.route){
        composable(route = AppScreens.LoginScreen.route) {
            LoginScreen(
                onLoginSuccess = {navController.navigate(AppScreens.MainScreen.route)},
                onRegisterButton = {navController.navigate(AppScreens.RegisterScreen.route)}
            ) }
        composable(route = AppScreens.MainScreen.route){
            MainScreen(
                onBackButton = { navController.navigate(AppScreens.LoginScreen.route) },
                onCardPress = { navController.navigate(AppScreens.EditDeleteScreen.route) }
            ) }
        composable( route = AppScreens.RegisterScreen.route) {
            RegisterScreen(
                onBackButton = { navController.navigate(AppScreens.LoginScreen.route) },
                onRegisterSuccess = { navController.navigate(AppScreens.LoginScreen.route) }
            ) }
        composable(route = AppScreens.EditDeleteScreen.route) {
            EditDeleteScreen(
                onBackButton = { navController.navigate(AppScreens.MainScreen.route) }
            ) }
    }
}