package org.student.allcoaching.ui.splash

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import org.student.allcoaching.navigation.HomeNavigation
import org.student.allcoaching.navigation.SplashNavigation


@Composable
fun SplashNav(navigateToMain: () -> Unit){
    val navigator = rememberNavController()

    NavHost(
        startDestination = SplashNavigation.Splash,
        navController = navigator,
        modifier = Modifier.fillMaxSize()
    ){/*
        composable<SplashNavigation.Splash> {
            SplashScreen(
                navigateToLogin = { navigator.navigate(SplashNavigation.Login) }
            )
        }
        composable<SplashNavigation.Login> {
            LoginScreen(
                navigateToOtp={
                    navigator.navigate(SplashNavigation.OTP(it))
                }
            )
        }
        composable<SplashNavigation.Register> { backStackEntry ->
            val argument = backStackEntry.toRoute<SplashNavigation.OTP>()
            val phone = argument.phone
            RegisterScreen(
                phone=phone,
                navigateToMain={
                    navigateToMain()
                },
                navigateBack = { navigator.navigateUp() }
            )
        }
        composable<SplashNavigation.OTP> { backStackEntry->
            val argument = backStackEntry.toRoute<SplashNavigation.OTP>()
            val phone = argument.phone
            OtpScreen(
                phone=phone,
                navigateToRegister={
                    navigator.navigate(SplashNavigation.Register(it))
                },
                navigateBack = { navigator.navigateUp() }
            )
        }
    */}

}