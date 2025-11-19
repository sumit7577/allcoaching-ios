package org.student.allcoaching.common.videoPlayer

expect class PlaybackStateController {
    fun initPlayer(callback: (Long, Long) -> Unit, playbackState: (PlaybackState) -> Unit)
    fun addItem(mediaItem: PlaybackMediaItem)
    fun pause(playbackState: (PlaybackState) -> Unit)
    fun play(playbackState: (PlaybackState) -> Unit)
    fun resume()
    fun release()
    fun isPlaying(): Boolean
    fun duration(): Long
    fun currentPosition(): Long
    fun seekTo(position: Long)
    fun addItemItems(items: List<PlaybackMediaItem>)
    fun getAllTracks():List<TrackGroup>
    fun selectVideoTrack(groupIndex:Int,trackIndex:Int)
    fun resetToAutoQuality()
    fun playNextItem()
    fun playPreviousItem()
    fun playMediaById(index:Int)
    fun setPlayBackSpeed(speed:Float)
}