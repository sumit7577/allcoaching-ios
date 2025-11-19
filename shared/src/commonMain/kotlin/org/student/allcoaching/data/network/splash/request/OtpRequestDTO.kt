package org.student.allcoaching.data.network.splash.request

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.student.allcoaching.data.network.main.responses.UserDto

@Serializable
data class OtpRequestDTO(
    @SerialName("phone") val phone:String,
    @SerialName("otp") val otp: String
)