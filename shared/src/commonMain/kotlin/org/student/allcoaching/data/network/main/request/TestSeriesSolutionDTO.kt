package org.student.allcoaching.data.network.main.request

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import org.student.allcoaching.data.network.main.responses.CourseDto

data class TestSeriesSolutionDTO(
    @SerialName("Id") val id: Int,
    @SerialName("Answer") val answer: String,
    @SerialName("Question") val question :String
)

@Serializable
data class AttemptSolutionRequestDTO(
    @SerialName("TestSeries") val testSeries: TestSeriesRequest,
    @SerialName("Result") val result: String
)

@kotlinx.serialization.Serializable
data class TestSeriesRequest(
    @SerialName("Id") val id: Int
)


@Serializable
data class SubmitTestSeriesRequestDTO(
    @SerialName("testseries") val id:Int
)