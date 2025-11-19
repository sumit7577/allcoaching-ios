package org.student.allcoaching.data.network.splash.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LoginResponseDTO(
    @SerialName("Id") val id: Int,
    @SerialName("Phone") val phone: String,
    @SerialName("Otp") val otp: String,
    @SerialName("Created") val created: String
)