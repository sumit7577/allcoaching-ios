package org.student.allcoaching.data.network.splash.response

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.student.allcoaching.data.network.main.responses.UserDto

@Serializable
data class OtpResponseDTO(
    @SerialName("Key") val authToken:String,
    @SerialName("Created") val createdAt:String,
    @SerialName("User") val user: UserDto?
)