package org.student.allcoaching.data.network.main.responses

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AttemptAnswer(
    @SerialName("Id") val id: Int,
)