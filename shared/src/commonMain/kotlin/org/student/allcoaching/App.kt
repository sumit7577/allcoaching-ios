package org.student.allcoaching

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import coil3.ImageLoader
import coil3.compose.setSingletonImageLoaderFactory
import coil3.network.ktor3.KtorNetworkFetcherFactory
import org.koin.compose.KoinApplication
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.annotation.KoinExperimentalAPI
import org.koin.mp.KoinPlatformTools
import org.student.allcoaching.common.Activity
import org.student.allcoaching.common.Context
import org.student.allcoaching.data.di.appModule
import org.student.allcoaching.navigation.AppNavigation
import org.student.allcoaching.ui.main.MainNav
import org.student.allcoaching.ui.splash.SplashNav
import org.student.allcoaching.ui.theme.AllCoachingTheme

@Composable
internal fun App(context: Context, activity: Activity){
    val alreadyStarted = remember { KoinPlatformTools.defaultContext().getOrNull() != null}

    if (!alreadyStarted) {
        KoinApplication(application = {
            modules(modules = appModule(context))
        }) {
            RenderAppUI()
        }
    } else {
        RenderAppUI()
    }
}

@OptIn(KoinExperimentalAPI::class)
@Composable
private fun RenderAppUI() {
    setSingletonImageLoaderFactory { context ->
        ImageLoader.Builder(context)
            .components { add(KtorNetworkFetcherFactory()) }
            .build()
    }

    AllCoachingTheme {
        val navigator = rememberNavController()
        val viewModel: SharedViewModel = koinInject()
        //val editProfileViewModel:EditProfileViewModel = koinViewModel()
        val token = viewModel.token.collectAsStateWithLifecycle()
        val verified = viewModel.userVerified.collectAsStateWithLifecycle()
        var myPushNotificationToken by remember { mutableStateOf("") }

        Box(modifier = Modifier.fillMaxSize()) {
            NavHost(
                navController = navigator,
                startDestination = if(token.value.isNullOrBlank() || verified.value == "false" || verified.value.isBlank()) AppNavigation.Splash else AppNavigation.Main,
                modifier = Modifier.fillMaxSize()
            ) {
                composable<AppNavigation.Splash> {
                    SplashNav(navigateToMain = {
                        navigator.popBackStack()
                        navigator.navigate(AppNavigation.Main)
                    })
                }

                composable<AppNavigation.Main> {
                    /*LaunchedEffect(true) {
                        NotifierManager.addListener(object : NotifierManager.Listener {
                            override fun onNewToken(token: String) {
                                editProfileViewModel.updateUser(fcmToken = token)
                            }
                        })
                        myPushNotificationToken = NotifierManager.getPushNotifier().getToken() ?: ""
                        if(viewModel.user.value?.token == null || viewModel.user.value!!.token != myPushNotificationToken){
                            editProfileViewModel.updateUser(fcmToken = myPushNotificationToken)
                        }
                    }*/
                    MainNav {
                        navigator.popBackStack()
                        navigator.navigate(AppNavigation.Splash)
                    }
                }
            }
        }
    }
}