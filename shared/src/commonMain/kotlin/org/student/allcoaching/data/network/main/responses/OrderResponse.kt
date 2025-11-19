package org.student.allcoaching.data.network.main.responses

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class OrderResponseDto(
    @SerialName("institute") val institute: institute,
    @SerialName("course") val course: course,
    @SerialName("user") val user: user,
    @SerialName("status") val status: String,
    @SerialName("order_id") val orderId: String
)

@Serializable
data class institute(
    @SerialName("name") val name: String,
    @SerialName("image") val image: String
)

@Serializable
data class course(
    @SerialName("name") val name: String,
    @SerialName("image") val image: String,
    @SerialName("price") val price: Int,
    @SerialName("description") val description: String
)

@Serializable
data class user(
    @SerialName("name") val name: String,
    @SerialName("email") val email: String,
    @SerialName("phone") val phone: String
)
