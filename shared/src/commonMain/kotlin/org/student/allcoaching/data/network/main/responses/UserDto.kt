package org.student.allcoaching.data.network.main.responses

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.Serializer

@Serializable
data class NullableEmail(
    @SerialName("String") val email:String? = null,
    @SerialName("Valid") val valid:Boolean? = null,
)

@Serializable
data class UserDto(
    @SerialName("Id") val id: Int,
    @SerialName("Name") val name: String,
    @SerialName("Username") val username: String,
    @SerialName("Email") val email: NullableEmail? =null,
    @SerialName("Password") val password: String?=null,
    @SerialName("Phone") val phone: String,
    @SerialName("State") val state: String?= null,
    @SerialName("Pincode") val pincode: Int?=null,
    @SerialName("Address") val address: String?=null,
    @SerialName("DateJoined") val dateJoined: String,
    @SerialName("DateUpdated") val dateUpdated: String,
    @SerialName("IsActive") val isActive: Boolean,
    @SerialName("Image") val image: String,
    @SerialName("IsInstitute") val isInstitute: Boolean,
    @SerialName("FcmToken") val token:String?=null
)