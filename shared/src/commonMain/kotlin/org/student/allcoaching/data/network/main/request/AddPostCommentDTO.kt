package org.student.allcoaching.data.network.main.request

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AddPostCommentDTO(
    @SerialName("post_id") val postId:Int,
    @SerialName("comment") val comment:String
)