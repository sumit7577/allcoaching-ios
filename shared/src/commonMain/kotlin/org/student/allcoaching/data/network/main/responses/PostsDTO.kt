package org.student.allcoaching.data.network.main.responses

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CommunityPostDto(
    @SerialName("Id") val id: Int,
    @SerialName("Institute") val institute: InstituteDto?,
    @SerialName("Name") val name: String,
    @SerialName("Options") val options: String?,
    @SerialName("Image") val image: String?,
    @SerialName("Link") val link: String?,
    @SerialName("Type") val type: String,
    @SerialName("CreatedAt") val createdAt: String,
    @SerialName("UpdatedAt") val updatedAt: String
)

@Serializable
data class PostsDTO(
    @SerialName("post") val post: CommunityPostDto,
    @SerialName("likes") val likeCount: Int,
    @SerialName("comments") val commentCount:Int,
    @SerialName("user_liked") val userLiked:Boolean
)


@Serializable
data class PaginatedCommunityPostDTO(
    @SerialName("next") val next: String?,
    @SerialName("previous") val previous: String?,
    @SerialName("count") val count:Int,
    @SerialName("data") val data: List<PostsDTO>
)


@Serializable
data class CommunityCommentDTO(
    @SerialName("Id") val id:Int,
    @SerialName("Post") val post:CommunityPostDto?,
    @SerialName("User") val user:UserDto?,
    @SerialName("Comment") val comment:String,
    @SerialName("CreatedAt") val createdAt: String,
    @SerialName("UpdatedAt") val updatedAt: String
)

@Serializable
data class PaginatedCommunityCommentDTO(
    @SerialName("next") val next: String?,
    @SerialName("previous") val previous: String?,
    @SerialName("count") val count:Int,
    @SerialName("data") val data: List<CommunityCommentDTO>
)
