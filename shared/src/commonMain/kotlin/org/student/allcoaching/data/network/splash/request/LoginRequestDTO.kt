package org.student.allcoaching.data.network.splash.request

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LoginRequestDTO(
    @SerialName("phone") val phone:String
)