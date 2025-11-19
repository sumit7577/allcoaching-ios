package org.student.allcoaching.data.network.main.responses

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import org.student.allcoaching.business.util.VideoMetadataSerializer


@Serializable
data class VideoMetadata(
    @SerialName("guid") val guid: String,
    @SerialName("title") val title: String? = null,
    @SerialName("views") val views: Int? = null,
    @SerialName("width") val width: Int? = null,
    @SerialName("height") val height: Int? = null,
    @SerialName("length") val length: Int? = null,
    @SerialName("status") val status: Int? = null,
    @SerialName("moments") val moments: List<String> = emptyList(),
    @SerialName("captions") val captions: List<String> = emptyList(),
    @SerialName("category") val category: String? = null,
    @SerialName("chapters") val chapters: List<String> = emptyList(),
    @SerialName("isPublic") val isPublic: Boolean? = null,
    @SerialName("metaTags") val metaTags: List<String> = emptyList(),
    @SerialName("rotation") val rotation: Float? = null,
    @SerialName("framerate") val framerate: Float? = null,
    @SerialName("storageSize") val storageSize: Long? = null,
    @SerialName("collectionId") val collectionId: String? = null,
    @SerialName("dateUploaded") val dateUploaded: String? = null,
    @SerialName("outputCodecs") val outputCodecs: String? = null,
    @SerialName("encodeProgress") val encodeProgress: Int? = null,
    @SerialName("hasMP4Fallback") val hasMP4Fallback: Boolean? = null,
    @SerialName("thumbnailCount") val thumbnailCount: Int? = null,
    @SerialName("totalWatchTime") val totalWatchTime: Int? = null,
    @SerialName("videoLibraryId") val videoLibraryId: Int? = null,
    @SerialName("averageWatchTime") val averageWatchTime: Int? = null,
    @SerialName("thumbnailFileName") val thumbnailFileName: String? = null,
    @SerialName("transcodingMessages") val transcodingMessages: List<JsonObject> = emptyList(),
    @SerialName("availableResolutions") val availableResolutions: String? = null
)


@Serializable
data class VideoDto(
    @SerialName("Id") val id: Int,
    @SerialName("Name") val name: String,
    @SerialName("Course") val course: JsonObject?,
    @SerialName("Description") val description: String,
    @SerialName("Video") val videoUrl: String,
    @Serializable(with = VideoMetadataSerializer::class)
    @SerialName("Metadata") val metadata: VideoMetadata? = null,
    @SerialName("Views") val views :Int,
    @SerialName("Playlist") val playlist: Playlist? = null,
    @SerialName("CreatedAt") val createdAt: String,
    @SerialName("UpdatedAt") val updatedAt: String
)

@Serializable
data class PaginatedCourseVideoDto(
    @SerialName("next") val next: String?,
    @SerialName("previous") val previous: String?,
    @SerialName("count") val count:Int,
    @SerialName("data") val data: List<VideoDto> = emptyList()
)

@Serializable
data class VideoIdDTO(
    @SerialName("Id") val id: Int,
    @SerialName("Name") val name: String,
    @SerialName("Course") val course: JsonObject?,
    @SerialName("Description") val description: String,
    @SerialName("Video") val videoUrl: String,
    @SerialName("CreatedAt") val createdAt: String,
    @SerialName("UpdatedAt") val updatedAt: String
)

@Serializable
data class VideoCommentDTO(
    @SerialName("Id") val id:Int,
    @SerialName("Video") val video:VideoIdDTO?,
    @SerialName("User") val user:UserDto?,
    @SerialName("Comment") val comment:String,
    @SerialName("CreatedAt") val createdAt: String,
    @SerialName("UpdatedAt") val updatedAt: String
)

@Serializable
data class VideoLikeCountDTO(
    @SerialName("user_liked") val userLiked:Boolean,
    @SerialName("total_like") val totalLikes:Int,
)

@Serializable
data class PaginatedVideoCommentsDTO(
    @SerialName("next") val next: String?,
    @SerialName("previous") val previous: String?,
    @SerialName("count") val count:Int,
    @SerialName("data") val data: List<VideoCommentDTO>
)
