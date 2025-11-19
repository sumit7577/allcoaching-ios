package org.student.allcoaching.ui.main

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.navigation
import androidx.navigation.compose.rememberNavController
import dev.chrisbanes.haze.HazeDefaults
import dev.chrisbanes.haze.HazeState
import dev.chrisbanes.haze.HazeStyle
import dev.chrisbanes.haze.HazeTint
import dev.chrisbanes.haze.hazeEffect
import dev.chrisbanes.haze.hazeSource
import dev.chrisbanes.haze.rememberHazeState
import network.chaintech.sdpcomposemultiplatform.sdp
import org.jetbrains.compose.resources.ExperimentalResourceApi
import org.jetbrains.compose.resources.painterResource
import org.koin.compose.koinInject
import org.student.allcoaching.navigation.BottomNavRoute
import org.student.allcoaching.navigation.HomeNavigation
import org.student.allcoaching.navigation.bottomNavMeta
import org.student.allcoaching.ui.main.home.homeNavGraph

val LocalNavController = staticCompositionLocalOf<NavHostController> {
    error("No NavController provided")
}

@Composable
fun MainNav(logout:()->Unit){
    val navBottomBarController = rememberNavController()
    var showBottomBar by remember { mutableStateOf(true) }
    //val viewModel: SharedViewModel = koinInject()
    val hazeState = rememberHazeState()

    LaunchedEffect(Unit) {
        //viewModel.setHazeState(hazeState)
    }

    CompositionLocalProvider(LocalNavController provides navBottomBarController) {
        Scaffold(
            bottomBar = { if (showBottomBar) BottomNavigationUI(navBottomBarController, hazeState) }
        ) {
            Box(
                modifier = Modifier.fillMaxSize()
                    .hazeSource(hazeState)
            ) {
                NavHost(
                    startDestination = BottomNavRoute.Explore,
                    navController = navBottomBarController,
                    modifier = Modifier.fillMaxSize()
                ) {
                    navigation<BottomNavRoute.Explore>(
                        startDestination = HomeNavigation.Home
                    ) {
                        homeNavGraph(
                            navigator = navBottomBarController,
                            logout = logout,
                            hideBottomBar = { showBottomBar = !it },
                            navigateToProfile = { navBottomBarController.navigate(BottomNavRoute.Profile) },
                            navigateToNotification = { navBottomBarController.navigate(BottomNavRoute.Notification) }
                        )
                    }

                    /*composable<BottomNavRoute.Enrollments> {
                        EnrollmentNav(logout = logout, hideBottomBar = { showBottomBar = !it })
                    }
                    composable<BottomNavRoute.Test> {
                        TestNav(logout = logout, hideBottomBar = { showBottomBar = !it })
                    }
                    composable<BottomNavRoute.Downloads> {
                        DownloadNav(logout = logout, hideBottomBar = { showBottomBar = !it })
                    }
                    composable<BottomNavRoute.Educators> {
                        EducatorNav(logout = logout, hideBottomBar = { showBottomBar = !it })
                    }
                    composable<BottomNavRoute.Community> {
                        CommunityNav(
                            logout = logout,
                            hideBottomBar = { showBottomBar = !it },
                            navigateToProfile = {
                                navBottomBarController.navigate(BottomNavRoute.Profile)
                            },
                            navigateToNotification = {
                                navBottomBarController.navigate(BottomNavRoute.Notification)
                            }
                        )
                    }
                    composable<BottomNavRoute.Profile> {
                        ProfileNav(
                            logout = logout,
                            hideBottomBar = { showBottomBar = !it }
                        )
                    }

                    composable<BottomNavRoute.Notification>{
                        NotificationNav(
                            logout = logout,
                            hideBottomBar = { showBottomBar = !it },
                        )
                    }
                     */
                }
            }
        }
    }
}

@Composable
fun BottomNavigationUI(
    navController: NavController,
    hazeState: HazeState = rememberHazeState(blurEnabled = true)
) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val hazeStyle = HazeStyle(
        backgroundColor = Color.Black.copy(0.1f),
        blurRadius = 6.sdp,
        tints = listOf(HazeTint(MaterialTheme.colorScheme.background.copy(0.8f))),
        noiseFactor = HazeDefaults.noiseFactor
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(55.sdp + WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding())
            .hazeEffect(state = hazeState, style = hazeStyle),
    ) {
        NavigationBar(
            containerColor = Color.Transparent,
            contentColor = MaterialTheme.colorScheme.onBackground,
            tonalElevation =  10.dp,
            modifier = Modifier.hazeSource(hazeState)
        ) {
            val items = listOf(
                BottomNavRoute.Explore,
                BottomNavRoute.Enrollments,
                BottomNavRoute.Test,
                BottomNavRoute.Educators,
                BottomNavRoute.Community
            )

            items.forEach { route->
                val meta = bottomNavMeta[route]!!
                NavigationBarItem(
                    label = {
                        Text(
                            text = meta.title,
                            style = MaterialTheme.typography.labelSmall,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    selected = currentRoute == route::class.qualifiedName,
                    icon = {
                        Icon(
                            imageVector = if (currentRoute == route::class.qualifiedName) meta.selectedIcon else meta.unselectedIcon,
                            contentDescription = meta.title
                        )
                    },
                    onClick = {
                        if (currentRoute != route::class.qualifiedName) {
                            navController.navigate(route) {
                                popUpTo(navController.graph.findStartDestination().id) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    }
                )
            }
        }
    }
}