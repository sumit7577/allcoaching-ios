package org.student.allcoaching.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Assignment
import androidx.compose.material.icons.automirrored.outlined.Assignment
import androidx.compose.material.icons.filled.Assignment
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.EmojiPeople
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.ExploreOff
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.outlined.Download
import androidx.compose.material.icons.outlined.EmojiPeople
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Group
import androidx.compose.material.icons.outlined.Payment
import androidx.compose.material.icons.outlined.Payments
import androidx.compose.ui.graphics.vector.ImageVector
import kotlinx.serialization.Serializable


@Serializable
sealed interface BottomNavRoute{
    @Serializable
    data object Explore : BottomNavRoute

    @Serializable
    data object Enrollments : BottomNavRoute

    @Serializable
    data object Test : BottomNavRoute

    @Serializable
    data object Downloads : BottomNavRoute

    @Serializable
    data object Educators : BottomNavRoute

    @Serializable
    data object Community : BottomNavRoute

    // Add these 👇
    @Serializable data object Profile : BottomNavRoute
    @Serializable data object Notification : BottomNavRoute
}

data class BottomNavMeta(
    val title: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
)

val bottomNavMeta = mapOf<BottomNavRoute, BottomNavMeta>(
    BottomNavRoute.Explore to BottomNavMeta("Explore", Icons.Filled.Explore, Icons.Outlined.Explore),
    BottomNavRoute.Enrollments to BottomNavMeta("Enrollments", Icons.Filled.Payments, Icons.Outlined.Payments),
    BottomNavRoute.Test to BottomNavMeta("Test Series", Icons.AutoMirrored.Filled.Assignment,
        Icons.AutoMirrored.Outlined.Assignment
    ),
    BottomNavRoute.Downloads to BottomNavMeta("Downloads", Icons.Filled.Download, Icons.Outlined.Download),
    BottomNavRoute.Educators to BottomNavMeta("My Educators", Icons.Filled.Group, Icons.Outlined.Group),
    BottomNavRoute.Community to BottomNavMeta("Community", Icons.Filled.EmojiPeople, Icons.Outlined.EmojiPeople)
)