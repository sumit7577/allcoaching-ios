package org.student.allcoaching.common

import androidx.compose.runtime.Composable

expect class Context

@Composable
expect fun getScreenSize():Pair<Int,Int>

expect class Activity

expect object Analytics {
    suspend fun logEvent(
        name: String,
        params: Map<String, Any?>
    )
}