package org.student.allcoaching.common.di

import org.koin.core.module.Module
import org.student.allcoaching.common.Activity
import org.student.allcoaching.common.Context

internal expect fun platformCoreModule(context: Context,activity: Activity): Module


