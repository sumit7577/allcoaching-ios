package org.student.allcoaching.data.network.main.responses

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FreeTestDto(
    @SerialName("category") val category: String,
    @SerialName("courses") val courses: List<CourseDto>
)


@Serializable
data class PaginatedFreeTestDto(
    @SerialName("next") val next: String?,
    @SerialName("previous") val previous: String?,
    @SerialName("count") val count:Int,
    @SerialName("data") val data: List<FreeTestDto>
)