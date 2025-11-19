package org.student.allcoaching.data.network.common

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class ApiViewResponse<T>(
    @SerialName("data") var result: T?,
    @SerialName("status") var status: Boolean?,
    @SerialName("errors") val validationErrors: Map<String, String>? = null,
    @SerialName("error") var error: String = "",
    @SerialName("message") val message :String = "",
)