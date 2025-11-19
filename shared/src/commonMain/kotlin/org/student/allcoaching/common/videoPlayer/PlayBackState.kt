package org.student.allcoaching.common.videoPlayer

sealed class PlaybackState {
    data object Buffering : PlaybackState()
    data object Playing : PlaybackState()
    data object Paused : PlaybackState()
    data object Seeking: PlaybackState()
    data class Error(val errorMessage: String) : PlaybackState()
    data class TrackChanged(val mediaId: String): PlaybackState()
    data class QualityChanged(val tracksInfo: List<TrackGroup>): PlaybackState()
    data class PlayerReady(val status: Boolean):PlaybackState()
}