package org.student.allcoaching.data.network.common

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ErrorResponse(
    @SerialName("errors") var title: String = "",
    @SerialName("error") var message: String = ""
)