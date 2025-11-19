package org.student.allcoaching.data.network.main.responses

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.student.allcoaching.business.util.QuestionSerializer
import org.student.allcoaching.business.util.QuestionTypeSerializer
import org.student.allcoaching.business.util.VideoMetadataSerializer

@Serializable
data class TestSeriesDTO(
    @SerialName("Id") val id: Int,
    @SerialName("Course") val course: CourseDto?, // Nullable since it's null in JSON
    @SerialName("Name") val name: String,
    @SerialName("Description") val description: String,
    @SerialName("File") val file: String,
    @Serializable(with = QuestionSerializer::class)
    @SerialName("Questions") val questions: List<Question>? = null,
    @SerialName("Timer") val timer:Int,
    @SerialName("Playlist") val playlist: Playlist? = null,
    @SerialName("CreatedAt") val createdAt:String,
    @SerialName("UpdatedAt") val updatedAt:String,
)


@Serializable
data class TestSeriesDataDTO(
    @SerialName("Id") val id: Int,
    @SerialName("Course") val course: CourseDto?, // Nullable since it's null in JSON
    @SerialName("Name") val name: String,
    @SerialName("Description") val description: String,
    @SerialName("Timer") val timer:Int,
    @SerialName("TotalMarks") val totalMarks: Double,
    @SerialName("TotalQuestions") val totalQuestions:Int,
    @SerialName("Playlist") val playlist: Playlist? = null,
    @SerialName("CreatedAt") val createdAt:String,
    @SerialName("UpdatedAt") val updatedAt:String,
)


@Serializable
data class PaginatedCourseTestSeriesDto(
    @SerialName("next") val next: String?,
    @SerialName("previous") val previous: String?,
    @SerialName("count") val count:Int,
    @SerialName("data") val data: List<TestSeriesDataDTO> = emptyList()
)

@Serializable
data class Question(
    @SerialName("UUID") val uuid:String,
    @SerialName("Type") @Serializable(with = QuestionTypeSerializer::class) val type: List<String>,
    @SerialName("Option") val options: List<String>,
    @SerialName("Question") @Serializable(with = QuestionTypeSerializer::class) val question: List<String>,
    @SerialName("NegativeMarks") @Serializable(with = QuestionTypeSerializer::class) val negativeMarks: List<String?>,
    @SerialName("PositiveMarks") @Serializable(with = QuestionTypeSerializer::class) val positiveMarks: List<String?>,
    //these 2 are not actual reponse these are adjusted for groupedData refractor later
    @SerialName("Selected Answer") var selectedAnswer: String? = null,
    @SerialName("Time") val time:Int?= null
)

@Serializable
data class PaginatedTestSeriesLeaderboard(
    @SerialName("next") val next: String?,
    @SerialName("previous") val previous: String?,
    @SerialName("count") val count:Int,
    @SerialName("data") val data: List<TestSeriesLeaderboard>
)


@Serializable
data class TestSeriesLeaderboard(
    @SerialName("Id") val id:Int,
    @SerialName("User") val user: UserDto? = null,
    @SerialName("Result") val result: String,
    @SerialName("Submitted") val submitted: Boolean,
    @SerialName("TotalScore") val totalScore: Double,
    @SerialName("TotalMarks") val totalMarks: Double,
    @SerialName("Percentile") val percentile: Double,
    @SerialName("Rank") val rank: Int,
    @SerialName("CreatedAt") val createdAt: String,
    @SerialName("UpdatedAt") val updatedAt: String
)