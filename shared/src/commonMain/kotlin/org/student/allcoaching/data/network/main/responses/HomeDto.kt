package org.student.allcoaching.data.network.main.responses

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class HomeDTO(
    @SerialName("category") val category: Category?,
    @SerialName("institutes") val institutes: List<InstituteDto>
)