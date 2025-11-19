package org.student.allcoaching.common.videoPlayer

import androidx.compose.foundation.gestures.Orientation
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.SheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
expect fun PlatformMediaPlayerView(
    modifier: Modifier,
    playbackStateController: PlaybackStateController
)