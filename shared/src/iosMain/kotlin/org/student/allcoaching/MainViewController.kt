package org.student.allcoaching

import androidx.compose.ui.window.ComposeUIViewController
import org.student.allcoaching.common.Activity
import org.student.allcoaching.common.Context


fun MainViewController() = ComposeUIViewController { App(context = Context(), activity = Activity()) }