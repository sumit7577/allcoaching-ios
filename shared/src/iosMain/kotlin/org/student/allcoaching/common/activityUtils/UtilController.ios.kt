package org.student.allcoaching.common.activityUtils

import androidx.compose.foundation.gestures.Orientation
import org.student.allcoaching.data.network.main.responses.OrderResponseDto

actual class UtilController {
    actual fun toggleOrientation(nextOrientation: Orientation) {
    }

    actual fun setBrightness(brightness: Float) {
    }

    actual fun getBrightness(): Float {
        TODO("Not yet implemented")
    }

    actual fun setVolume(volume: Float, showVolumePanel: Boolean) {
    }

    actual fun getVolume(): Pair<Float, Float> {
        TODO("Not yet implemented")
    }

    actual fun shareInstitute(id: Int) {
    }

    actual fun completePayment(data: OrderResponseDto) {
    }
}