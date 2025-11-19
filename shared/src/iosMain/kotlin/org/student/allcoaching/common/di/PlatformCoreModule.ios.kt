package org.student.allcoaching.common.di

import org.koin.core.module.Module
import org.koin.dsl.module
import org.student.allcoaching.common.Activity
import org.student.allcoaching.common.Context
import org.student.allcoaching.common.videoPlayer.PlaybackStateController
import platform.darwin.OSType

internal actual fun platformCoreModule(context: Context,activity: Activity): Module = module {
    single<PlaybackStateController> { PlaybackStateController() }
}