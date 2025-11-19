package org.student.allcoaching.data.network.main.responses

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class DocumentDto(
    @SerialName("Id") val id: Int,
    @SerialName("Course") val course: CourseDto?, // Assuming CourseDto exists, or replace with the correct type
    @SerialName("Name") val name: String,
    @SerialName("Description") val description: String?,
    @SerialName("File") val fileUrl: String,
    @SerialName("Playlist") val playlist: Playlist? = null,
    @SerialName("CreatedAt") val createdAt: String,
    @SerialName("UpdatedAt") val updatedAt: String
)

@Serializable
data class PaginatedCourseDocumentDto(
    @SerialName("next") val next: String?,
    @SerialName("previous") val previous: String?,
    @SerialName("count") val count:Int,
    @SerialName("data") val data: List<DocumentDto> = emptyList()
)