package org.student.allcoaching.common

import androidx.compose.runtime.Composable
import platform.darwin.NSObject

actual typealias Context = NSObject

actual typealias Activity = NSObject

actual object Analytics {
    actual suspend fun logEvent(
        name: String,
        params: Map<String, Any?>
    ) {
    }
}

@Composable
actual fun getScreenSize(): Pair<Int, Int> {
    TODO("Not yet implemented")
}