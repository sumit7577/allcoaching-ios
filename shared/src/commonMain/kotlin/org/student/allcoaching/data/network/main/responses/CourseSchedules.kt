package org.student.allcoaching.data.network.main.responses

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Schedule(
    @SerialName("Id") val id: Int,
    @SerialName("Title") val title: String,
    @SerialName("Course") val course: String? = null,
    @SerialName("Description") val description: String,
    @SerialName("Image") val image: String,
    @SerialName("Type") val type: String,
    @SerialName("ScheduleDate") val scheduleDate: String,
    @SerialName("CreatedAt") val createdAt: String,
    @SerialName("UpdatedAt") val updatedAt: String
)

@Serializable
data class PaginatedSchedule(
    @SerialName("next") val next: String?,
    @SerialName("previous") val previous: String?,
    @SerialName("count") val count:Int,
    @SerialName("data") val data: List<Schedule>
)
