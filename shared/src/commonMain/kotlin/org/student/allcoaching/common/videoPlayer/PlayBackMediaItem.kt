package org.student.allcoaching.common.videoPlayer

import kotlinx.serialization.Serializable

@Serializable
data class PlaybackMediaItem(
    val id: String,
    val title: String,
    val isDownloaded: Boolean = false,
    val streamUrl: String,
    val downloadUrl: String = "",
    val artworkUrl: String = "",
    val duration :Long = 0L,
)