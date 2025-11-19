package org.student.allcoaching.common.videoPlayer

import platform.AVFoundation.AVQueuePlayer
import kotlinx.cinterop.ExperimentalForeignApi
import platform.AVFoundation.AVPlayer
import platform.AVFoundation.AVPlayerItem
import platform.AVFoundation.currentItem
import platform.AVFoundation.currentTime
import platform.AVFoundation.duration
import platform.AVFoundation.play
import platform.CoreMedia.CMTimeGetSeconds
import platform.CoreMedia.CMTimeMake
import platform.Foundation.NSTimer
import platform.Foundation.NSURL
import platform.AVFoundation.isPlaybackBufferEmpty
import platform.AVFoundation.isPlaybackBufferFull
import platform.AVFoundation.isPlaybackLikelyToKeepUp
import platform.AVFoundation.pause
import platform.AVFoundation.rate
import platform.AVFoundation.seekToTime

@Suppress("EXPECT_ACTUAL_CLASSIFIERS_ARE_IN_BETA_WARNING")
@OptIn(ExperimentalForeignApi::class)
actual class PlaybackStateController {

    val avPlayer: AVQueuePlayer = AVQueuePlayer()
    actual fun addItem(mediaItem: PlaybackMediaItem) {
        val nsUrl = NSURL.URLWithString(mediaItem.streamUrl)
        val playerItem = nsUrl?.let { AVPlayerItem(it) }
        if (playerItem != null) {
            avPlayer.insertItem(playerItem, null)
        }
    }

    actual fun initPlayer(callback: (Long, Long) -> Unit, playbackState: (PlaybackState) -> Unit) {
        NSTimer.scheduledTimerWithTimeInterval(1.0, true) {
            if (isPlaying()) {
                callback(currentPosition(), duration())
                playbackState(playerState())
            }
            if (avPlayer.currentItem?.isPlaybackBufferEmpty() == true) {
                playbackState(PlaybackState.Buffering)
            }
        }
    }

    actual fun pause(playbackState: (PlaybackState) -> Unit) {
        (avPlayer as AVPlayer).pause()
        playbackState(PlaybackState.Paused)
    }

    actual fun release() {
        avPlayer.removeAllItems()
    }

    actual fun resume() {
        avPlayer.play()
    }

    actual fun isPlaying(): Boolean {
        return avPlayer.rate.toLong().toInt() != 0 && avPlayer.error == null
    }

    actual fun duration(): Long {
        val duration = avPlayer.currentItem?.let { CMTimeGetSeconds(it.duration) }
        if (duration != null) {
            return duration.toLong()
        }
        return 0L
    }

    actual fun currentPosition(): Long {
        val currentTime = avPlayer.currentItem?.let { CMTimeGetSeconds(it.currentTime()) }
        if (currentTime != null) {
            return currentTime.toLong()
        }
        return 0L
    }


    actual fun seekTo(position: Long) {
        val seekPosition = CMTimeMake(position, 1)
        avPlayer.seekToTime(seekPosition)
    }

    actual fun play(playbackState: (PlaybackState) -> Unit) {
        avPlayer.play()
        playbackState(PlaybackState.Playing)
    }

    actual fun addItemItems(items: List<PlaybackMediaItem>) {
        val iterator = items.iterator()
        while (iterator.hasNext()) {
            addItem(iterator.next())
        }
    }

    private fun playerState(): PlaybackState {
        val item = avPlayer.currentItem
        return if (item?.isPlaybackLikelyToKeepUp() == true || item?.isPlaybackBufferFull() == true) {
            PlaybackState.Playing
        } else if (item?.isPlaybackBufferEmpty() == true) {
            PlaybackState.Buffering
        } else {
            if (avPlayer.error != null) {
                error(avPlayer.error!!.code().toString() + "Something went wrong")
            } else {
                PlaybackState.Buffering
            }
        }
    }

    actual fun getAllTracks(): List<TrackGroup> {
        TODO("Not yet implemented")
    }

    actual fun selectVideoTrack(groupIndex: Int, trackIndex: Int) {
    }

    actual fun resetToAutoQuality() {
    }

    actual fun playNextItem() {
    }

    actual fun playPreviousItem() {
    }

    actual fun playMediaById(index: Int) {
    }

    actual fun setPlayBackSpeed(speed: Float) {
    }
}