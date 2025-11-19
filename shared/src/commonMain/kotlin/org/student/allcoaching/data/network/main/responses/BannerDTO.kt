package org.student.allcoaching.data.network.main.responses

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class BannerDTO(
    @SerialName("Id") val id: Int,
    @SerialName("Title") val name: String,
    @SerialName("Image") val image: String?,
    @SerialName("DateCreated") val dateCreated: String,
    @SerialName("DateUpdated") val dateUpdated: String
)