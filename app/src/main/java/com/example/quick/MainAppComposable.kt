package com.example.quick

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.quick.feature.auth.SignIn.SignInScreen
import com.example.quick.feature.auth.Signup.SignUpScreen

@Composable
fun Main(){
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "login"){
        composable("login") {
            SignInScreen(navController)
        }
        composable("SignUp"){
           SignUpScreen(navController)
        }
    }
}