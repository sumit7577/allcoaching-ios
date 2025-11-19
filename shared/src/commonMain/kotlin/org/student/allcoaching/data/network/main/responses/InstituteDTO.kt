package org.student.allcoaching.data.network.main.responses

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class InstituteDto(
    @SerialName("Id") val id: Int,
    @SerialName("Name") val name: String,
    @SerialName("About") val about: String,
    @SerialName("Category") val category: Category?,
    @SerialName("Banner") val banner: String? = "",
    @SerialName("DirectorName") val directorName: String,
    @SerialName("User") val user: UserDto?,
    @SerialName("Image") val image: String?,
    @SerialName("DateCreated") val dateCreated: String,
    @SerialName("DateUpdated") val dateUpdated: String
)

@Serializable
data class GroupedData(
    @SerialName("course") val course:List<CourseDto>? = listOf(),
    @SerialName("institute") val institute: InstituteDto,
    @SerialName("free_course") val freeCourse: CourseDto? = null,
    @SerialName("followed") val followed :Boolean,
    @SerialName("followers_count") val followersCount:Int
)


@Serializable
data class PaginatedInstituteDto(
    @SerialName("next") val next: String?,
    @SerialName("previous") val previous: String?,
    @SerialName("count") val count:Int,
    @SerialName("data") val data: GroupedData
)

@Serializable
data class FollowedInstitute(
    @SerialName("institute") val institute:InstituteDto,
    @SerialName("followers_count") val followersCount:Int
)

@Serializable
data class PaginatedFollowedInstituteDto(
    @SerialName("next") val next: String?,
    @SerialName("previous") val previous: String?,
    @SerialName("count") val count:Int,
    @SerialName("data") val data: List<FollowedInstitute>
)


