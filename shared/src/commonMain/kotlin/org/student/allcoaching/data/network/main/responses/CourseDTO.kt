package org.student.allcoaching.data.network.main.responses

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.student.allcoaching.business.util.FaqsSerializer
import org.student.allcoaching.business.util.VideoMetadataSerializer

@Serializable
data class FaqJson(
    @SerialName("name") val name: String?=null,
    @SerialName("value") val value: String? = null,
)

@Serializable
data class CourseDto(
    @SerialName("Id") val id: Int,
    @SerialName("Name") val name: String,
    @SerialName("Institute") val institute: InstituteDto?,
    @SerialName("Category") val category: Category?,
    @SerialName("Banner") val banner: List<BannerDTO>?,
    @SerialName("Collection") val collection: String,
    @SerialName("Description") val description: String,
    @SerialName("Price") val price: Int,
    @SerialName("DemoVideo") val demoVideo:String,
    @SerialName("Pdf") val pdf:String,
    @SerialName("Image") val image: String,
    @SerialName("CreatedAt") val createdAt: String,
    @SerialName("UpdatedAt") val updatedAt: String,
    @SerialName("StartDate") val startDate:String,
    @SerialName("EndDate") val endDate:String,
    @Serializable(with = FaqsSerializer::class)
    @SerialName("Faqs") val faqs:List<FaqJson>? = null,
    @SerialName("has_purchased") val purchased:Boolean? = false,
)

@Serializable
data class CourseDataDTO(
    @SerialName("course") val course:CourseDto? = null,
    @SerialName("followed") val followed :Boolean? = false,
    @SerialName("followers_count") val followersCount:Int? = 0,
)

@Serializable
data class PaginatedCourseDTO(
    @SerialName("next") val next: String?,
    @SerialName("previous") val previous: String?,
    @SerialName("count") val count:Int,
    @SerialName("data") val data: List<CourseDto>
)