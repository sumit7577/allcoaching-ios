package org.student.allcoaching.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface SplashNavigation {

    @Serializable
    data object Splash : SplashNavigation

    @Serializable
    data object Login : SplashNavigation

    @Serializable
    data class Register(val phone: String) : SplashNavigation

    @Serializable
    data class OTP(val phone:String) : SplashNavigation

}