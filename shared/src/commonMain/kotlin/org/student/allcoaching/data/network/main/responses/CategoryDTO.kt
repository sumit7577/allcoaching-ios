package org.student.allcoaching.data.network.main.responses

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Category(
    @SerialName("Id") val id: Int,
    @SerialName("Name") val name: String,
    @SerialName("Icon") val icon: String?,
    @SerialName("DateCreated") val dateCreated: String,
    @SerialName("DateUpdated") val dateUpdated: String
)