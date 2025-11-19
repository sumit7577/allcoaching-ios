package org.student.allcoaching.data.network.main.responses

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.student.allcoaching.business.util.QuestionTypeSerializer
import org.student.allcoaching.business.util.TestAnswerSerializer
import org.student.allcoaching.business.util.TestResultSerializer

@kotlinx.serialization.Serializable
data class TestResultDTO(
    @SerialName("solutions") val solutions:Solutions,
    @SerialName("answer") val userAnswer:Answer,
    @SerialName("best_score") val bestScore:Double?= null,
    @SerialName("average_score") val averageScore:Double? = null,
    @SerialName("total_user_attempts") val userAttempts:Int? = null
)

@kotlinx.serialization.Serializable
data class Solutions(
    @SerialName("Id") val id: Int,
    @SerialName("Description") val description: String?,
    @Serializable(with = TestAnswerSerializer::class)
    @SerialName("Solution") val solutions: List<TestSolutions>? = null,
    @SerialName("CreatedAt") val createdAt: String? = null,
    @SerialName("UpdatedAt") val updatedAt: String? = null
)

@Serializable
data class Answer(
    @SerialName("Id") val id: Int,
    @Serializable(with = TestResultSerializer::class)
    @SerialName("Result") val result: List<ResultItem>? = null,
    @SerialName("Submitted") val submitted: Boolean? = null,
    @SerialName("TotalScore") val totalScore: Double? = null,
    @SerialName("TotalMarks") val totalMarks: Double? = null,
    @SerialName("Percentile") val percentile: Double? = null,
    @SerialName("Rank") val rank: Int? = null,
    @SerialName("CreatedAt") val createdAt: String? = null,
    @SerialName("UpdatedAt") val updatedAt: String? = null
)

@Serializable
data class ResultItem(
    @SerialName("Answer") val answer: String? = null,
    @SerialName("Question") val question: String? = null,
    @SerialName("Time") val time:Int? = null
)

@Serializable
data class TestSolutions(
    @SerialName("UUID") val uuid:String,
    @SerialName("Question") @Serializable(with = QuestionTypeSerializer::class) val question: List<String>,
    @SerialName("NegativeMarks") @Serializable(with = QuestionTypeSerializer::class) val negativeMarks: List<String?>,
    @SerialName("PositiveMarks") @Serializable(with = QuestionTypeSerializer::class) val positiveMarks: List<String?>,
    @SerialName("Answer") val answer:String,
    @SerialName("Solution") val explanation:String,
)
