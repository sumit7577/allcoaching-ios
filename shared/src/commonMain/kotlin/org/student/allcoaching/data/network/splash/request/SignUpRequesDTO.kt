package org.student.allcoaching.data.network.splash.request

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SignUpRequestDTO(
    @SerialName("name") val name:String,
    @SerialName("email") val email: String
)