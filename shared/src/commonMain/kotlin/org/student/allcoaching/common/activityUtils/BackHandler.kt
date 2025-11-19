package org.student.allcoaching.common.activityUtils

import androidx.compose.runtime.Composable


@Composable
expect fun BackHandler(enabled: Boolean = true, onBack: () -> Unit)