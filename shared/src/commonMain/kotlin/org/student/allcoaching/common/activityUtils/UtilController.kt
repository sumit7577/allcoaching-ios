package org.student.allcoaching.common.activityUtils

import androidx.compose.foundation.gestures.Orientation
import org.student.allcoaching.data.network.main.responses.OrderResponseDto

expect class UtilController{
    fun toggleOrientation(nextOrientation: Orientation)
    fun setBrightness(brightness:Float)
    fun getBrightness():Float
    fun setVolume(volume:Float,showVolumePanel:Boolean=false)
    fun getVolume():Pair<Float,Float>
    fun shareInstitute(id:Int)
    fun completePayment(data:OrderResponseDto)
}