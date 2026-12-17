package com.iessanalberto.dam2.probandologinfirebase.navigation

sealed class AppScreens(val route: String){
    object LoginScreen: AppScreens (route = "login_screen")
    object RegisterScreen: AppScreens (route = "register_screen")
    object RememberPasswordScreen: AppScreens (route = "rememberPassword_screen")
    object MainScreen: AppScreens (route = "main_screen")
    object AddScreen: AppScreens (route = "add_screen")
    object EditProfileScreen : AppScreens (route = "editProfile_screen")
    object EditDeleteScreen: AppScreens (route = "editDelete_screen")

}