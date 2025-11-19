package org.student.allcoaching.data.network.main.request

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class AddVideoCommentDTO(
    @SerialName("video_id") val videoId:Int,
    @SerialName("comment") val comment:String
)


@Serializable
data class AddVideoLike(
    @SerialName("video_id") val videoId: Int
)