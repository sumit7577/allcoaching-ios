package org.student.allcoaching.data.network

import io.github.vinceglb.filekit.PlatformFile
import io.github.vinceglb.filekit.dialogs.FileKitType
import io.github.vinceglb.filekit.extension
import io.github.vinceglb.filekit.name
import io.github.vinceglb.filekit.readBytes
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.forms.MultiPartFormDataContent
import io.ktor.client.request.forms.formData
import io.ktor.client.request.get
import io.ktor.client.statement.HttpResponse
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.http.contentType
import io.ktor.http.encodedPath
import io.ktor.client.request.headers
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.bodyAsText
import io.ktor.http.Headers
import org.student.allcoaching.business.constants.BASE_URL
import io.ktor.http.takeFrom
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import org.student.allcoaching.TokenManager
import org.student.allcoaching.business.constants.USER_URL
import org.student.allcoaching.data.network.common.ApiViewResponse
import org.student.allcoaching.data.network.main.request.AddPostCommentDTO
import org.student.allcoaching.data.network.main.request.AddVideoCommentDTO
import org.student.allcoaching.data.network.main.request.AddVideoLike
import org.student.allcoaching.data.network.main.request.AttemptSolutionRequestDTO
import org.student.allcoaching.data.network.main.request.SubmitTestSeriesRequestDTO
import org.student.allcoaching.data.network.main.request.TestSeriesRequest
import org.student.allcoaching.data.network.main.responses.AttemptAnswer
import org.student.allcoaching.data.network.main.responses.BannerDTO
import org.student.allcoaching.data.network.main.responses.Category
import org.student.allcoaching.data.network.main.responses.CommunityCommentDTO
import org.student.allcoaching.data.network.main.responses.CourseDataDTO
import org.student.allcoaching.data.network.main.responses.CourseDto
import org.student.allcoaching.data.network.main.responses.FreeTestDto
import org.student.allcoaching.data.network.main.responses.HomeDTO
import org.student.allcoaching.data.network.main.responses.InstituteDto
import org.student.allcoaching.data.network.main.responses.InstituteFollowDTO
import org.student.allcoaching.data.network.main.responses.OrderResponseDto
import org.student.allcoaching.data.network.main.responses.PaginatedCommunityCommentDTO
import org.student.allcoaching.data.network.main.responses.PaginatedCommunityPostDTO
import org.student.allcoaching.data.network.main.responses.PaginatedCourseDTO
import org.student.allcoaching.data.network.main.responses.PaginatedCourseDocumentDto
import org.student.allcoaching.data.network.main.responses.PaginatedCourseTestSeriesDto
import org.student.allcoaching.data.network.main.responses.PaginatedCourseVideoDto
import org.student.allcoaching.data.network.main.responses.PaginatedFollowedInstituteDto
import org.student.allcoaching.data.network.main.responses.PaginatedFreeTestDto
import org.student.allcoaching.data.network.main.responses.PaginatedInstituteDto
import org.student.allcoaching.data.network.main.responses.PaginatedSchedule
import org.student.allcoaching.data.network.main.responses.PaginatedTestSeriesLeaderboard
import org.student.allcoaching.data.network.main.responses.PaginatedVideoCommentsDTO
import org.student.allcoaching.data.network.main.responses.TestResultDTO
import org.student.allcoaching.data.network.main.responses.TestSeriesDTO
import org.student.allcoaching.data.network.main.responses.UserDto
import org.student.allcoaching.data.network.main.responses.VideoCommentDTO
import org.student.allcoaching.data.network.main.responses.VideoLikeCountDTO
import org.student.allcoaching.data.network.splash.request.LoginRequestDTO
import org.student.allcoaching.data.network.splash.request.OtpRequestDTO
import org.student.allcoaching.data.network.splash.request.SignUpRequestDTO
import org.student.allcoaching.data.network.splash.response.LoginResponseDTO
import org.student.allcoaching.data.network.splash.response.OtpResponseDTO

class MainServiceImpl(
    private val httpClient: HttpClient,
    private val tokenManager: TokenManager
) : MainService {

    override suspend fun getHome(): ApiViewResponse<List<HomeDTO>> {
        return httpClient.get {
            url {
                headers {
                    append(HttpHeaders.Authorization, "Token ${tokenManager.token.value}")
                }
                takeFrom(BASE_URL)
                encodedPath += MainService.HOME
            }
            contentType(ContentType.Application.Json)
        }.body()
    }

    override suspend fun getInstitute(id:Long): ApiViewResponse<PaginatedInstituteDto> {
        return httpClient.get {
            url {
                headers {
                    append(HttpHeaders.Authorization, "Token ${tokenManager.token.value}")
                }
                takeFrom(BASE_URL)
                encodedPath += "${MainService.HOME}/${id}"
            }
            contentType(ContentType.Application.Json)
        }.body()
    }

    override suspend fun getInsCategories(): ApiViewResponse<List<Category>> {
        return httpClient.get{
            url {
                headers {
                    append(HttpHeaders.Authorization, "Token ${tokenManager.token.value}")
                }
                takeFrom(BASE_URL)
                encodedPath += MainService.CATEGORIES
            }
            contentType(ContentType.Application.Json)
        }.body()
    }

    override suspend fun toggleInsFollow(id:Int): ApiViewResponse<InstituteFollowDTO> {
        return httpClient.get {
            url {
                headers {
                    append(HttpHeaders.Authorization, "Token ${tokenManager.token.value}")
                }
                takeFrom(BASE_URL)
                encodedPath += "${MainService.HOME}/follow/${id}"
            }
            contentType(ContentType.Application.Json)
        }.body()
    }

    override suspend fun getFollowedInstitute(page: String): ApiViewResponse<PaginatedFollowedInstituteDto> {
        return httpClient.get {
            url {
                headers {
                    append(HttpHeaders.Authorization, "Token ${tokenManager.token.value}")
                }
                takeFrom(BASE_URL)
                encodedPath += "${MainService.HOME}/followed"
                parameters.append("page",page)
            }
            contentType(ContentType.Application.Json)
        }.body()

    }

    override suspend fun getInstitutePost(id:Int,page: String): ApiViewResponse<PaginatedCommunityPostDTO> {
        return httpClient.get {
            url {
                headers {
                    append(HttpHeaders.Authorization, "Token ${tokenManager.token.value}")
                }
                takeFrom(BASE_URL)
                encodedPath += "${MainService.GETPOST}ins/${id}"
                parameters.append("page",page)
            }
            contentType(ContentType.Application.Json)
        }.body()
    }

    override suspend fun getVideoComment(id: Int,page: String): ApiViewResponse<PaginatedVideoCommentsDTO> {
        return httpClient.get {
            url {
                headers {
                    append(HttpHeaders.Authorization, "Token ${tokenManager.token.value}")
                }
                takeFrom(BASE_URL)
                encodedPath += "${MainService.GETVIDEOCOMMENT}/${id}"
                parameters.append("page",page)
            }
            contentType(ContentType.Application.Json)
        }.body()
    }

    override suspend fun commentVideo(id: Int,comment: String): ApiViewResponse<VideoCommentDTO> {
        return httpClient.post {
            url {
                headers {
                    append(
                        HttpHeaders.Authorization,
                        "Token ${tokenManager.token.value}"
                    )
                }

                takeFrom(BASE_URL)
                encodedPath += MainService.ADDVIDEOCOMMENT
            }
            contentType(ContentType.Application.Json)
            setBody(AddVideoCommentDTO(videoId = id, comment = comment))
        }.body()
    }

    override suspend fun getVideoLikes(id: Int): ApiViewResponse<VideoLikeCountDTO> {
        return httpClient.get {
            url {
                headers {
                    append(
                        HttpHeaders.Authorization,
                        "Token ${tokenManager.token.value}"
                    )
                }

                takeFrom(BASE_URL)
                encodedPath += "${MainService.VIDEOLIKE}s/${id}/"
            }
            contentType(ContentType.Application.Json)
        }.body()
    }

    override suspend fun likeVideo(id: Int): ApiViewResponse<Boolean> {
        return httpClient.post {
            url {
                headers {
                    append(
                        HttpHeaders.Authorization,
                        "Token ${tokenManager.token.value}"
                    )
                }

                takeFrom(BASE_URL)
                encodedPath += MainService.VIDEOLIKE
            }
            contentType(ContentType.Application.Json)
            setBody(AddVideoLike(videoId = id))
        }.body()
    }

    override suspend fun increaseVideoView(id: Int): ApiViewResponse<Int> {
        return httpClient.post {
            url {
                headers {
                    append(
                        HttpHeaders.Authorization,
                        "Token ${tokenManager.token.value}"
                    )
                }

                takeFrom(BASE_URL)
                encodedPath += MainService.VIDEOVIEW
            }
            contentType(ContentType.Application.Json)
            setBody(AddVideoLike(videoId = id))
        }.body()
    }

    override suspend fun getBanners(): ApiViewResponse<List<BannerDTO>> {
        return httpClient.get {
            url {
                headers {
                    append(HttpHeaders.Authorization, "Token ${tokenManager.token.value}")
                }
                takeFrom(BASE_URL)
                encodedPath += MainService.BANNER
            }
            contentType(ContentType.Application.Json)
        }.body()
    }

    override suspend fun getSearchSuggestion(query:String): ApiViewResponse<List<InstituteDto>> {
        return httpClient.get {
            url {
                headers {
                    append(HttpHeaders.Authorization, "Token ${tokenManager.token.value}")
                }
                takeFrom(BASE_URL)
                encodedPath += "${MainService.HOME}/search/"
                parameters.append("query",query)
            }
            contentType(ContentType.Application.Json)
        }.body()
    }

    override suspend fun attemptAnswer(
        testSeriesId:Int,
        result:String
    ): ApiViewResponse<AttemptAnswer> {
        return httpClient.post {
            url {
                headers {
                    append(
                        HttpHeaders.Authorization,
                        "Token ${tokenManager.token.value}"
                    )
                }

                takeFrom(BASE_URL)
                encodedPath += MainService.TESTSERIESATTEMPT
            }
            contentType(ContentType.Application.Json)
            setBody(
                AttemptSolutionRequestDTO(
                    testSeries = TestSeriesRequest(id = testSeriesId),
                    result = result
                )
            )
        }.body()
    }

    override suspend fun submitTest(
        testSeriesId: Int
    ): ApiViewResponse<AttemptAnswer> {
        return httpClient.post {
            url {
                headers {
                    append(
                        HttpHeaders.Authorization,
                        "Token ${tokenManager.token.value}"
                    )
                }

                takeFrom(BASE_URL)
                encodedPath += MainService.TESTSERIESSUBMIT
            }
            setBody(
                SubmitTestSeriesRequestDTO(testSeriesId)
            )
            contentType(ContentType.Application.Json)
        }.body()
    }

    override suspend fun getResult(
        testSeriesId: Int
    ): ApiViewResponse<TestResultDTO> {
        return httpClient.post {
            url {
                headers {
                    append(
                        HttpHeaders.Authorization,
                        "Token ${tokenManager.token.value}"
                    )
                }

                takeFrom(BASE_URL)
                encodedPath += MainService.TESTRESULT
            }
            setBody(
                SubmitTestSeriesRequestDTO(testSeriesId)
            )
            contentType(ContentType.Application.Json)
        }.body()
    }

    override suspend fun getTestLeaderBoard(testSeriesId: Int,page:String): ApiViewResponse<PaginatedTestSeriesLeaderboard> {
        return httpClient.get {
            url {
                headers {
                    append(
                        HttpHeaders.Authorization,
                        "Token ${tokenManager.token.value}"
                    )
                }

                takeFrom(BASE_URL)
                encodedPath += "${MainService.TESTLEADERBOARD}/${testSeriesId}"
                parameters.append("page",page)
            }
            contentType(ContentType.Application.Json)
        }.body()
    }

    override suspend fun getCommunityPost(page:String): ApiViewResponse<PaginatedCommunityPostDTO> {
        return httpClient.get {
            url {
                headers {
                    append(
                        HttpHeaders.Authorization,
                        "Token ${tokenManager.token.value}"
                    )
                }

                takeFrom(BASE_URL)
                encodedPath += MainService.GETPOST
                parameters.append("page",page)
            }
            contentType(ContentType.Application.Json)
        }.body()
    }

    override suspend fun getCommunityComments(id:Long,page: String): ApiViewResponse<PaginatedCommunityCommentDTO> {
        return httpClient.get {
            url {
                headers {
                    append(
                        HttpHeaders.Authorization,
                        "Token ${tokenManager.token.value}"
                    )
                }

                takeFrom(BASE_URL)
                encodedPath += "${MainService.GETPOSTCOMMENT}/${id}"
                parameters.append("page",page)
            }
            contentType(ContentType.Application.Json)
        }.body()
    }

    override suspend fun addPostComment(id:Int,comment:String): ApiViewResponse<CommunityCommentDTO> {
        return httpClient.post {
            url {
                headers {
                    append(
                        HttpHeaders.Authorization,
                        "Token ${tokenManager.token.value}"
                    )
                }

                takeFrom(BASE_URL)
                encodedPath += MainService.POSTCOMMENT
            }
            contentType(ContentType.Application.Json)
            setBody(AddPostCommentDTO(postId = id, comment = comment))
        }.body()
    }

    override suspend fun loginUser(phone: String): ApiViewResponse<LoginResponseDTO> {
        return httpClient.post {
            url {
                takeFrom(BASE_URL)
                encodedPath += MainService.LOGINUSER
            }
            contentType(ContentType.Application.Json)
            setBody(LoginRequestDTO(phone=phone))
        }.body()
    }

    override suspend fun verifyOtp(phone: String, otp: String): ApiViewResponse<OtpResponseDTO> {
        return httpClient.post{
            url {
                takeFrom(BASE_URL)
                encodedPath += MainService.OTP
            }
            contentType(ContentType.Application.Json)
            setBody(OtpRequestDTO(phone=phone,otp=otp))
        }.body()
    }

    override suspend fun signupUser(email: String, name: String): ApiViewResponse<UserDto> {
        return httpClient.post{
            url {
                headers {
                    append(
                        HttpHeaders.Authorization,
                        "Token ${tokenManager.token.value}"
                    )
                }
                takeFrom(BASE_URL)
                encodedPath += MainService.SIGNUP
            }
            contentType(ContentType.Application.Json)
            setBody(SignUpRequestDTO(email=email,name = name))
        }.body()
    }

    override suspend fun updateUser(
        name: String?,
        fcmToken: String?,
        image: PlatformFile?
    ): ApiViewResponse<UserDto> {
        return httpClient.patch {
            url {
                headers {
                    append(HttpHeaders.Authorization, "Token ${tokenManager.token.value}")
                }
                takeFrom(USER_URL)
            }

            val fileBytes = image?.let { file ->
                withContext(Dispatchers.IO) { file.readBytes() }
            }
            setBody(
                MultiPartFormDataContent(
                    formData {
                        name?.let {
                            append("name", it)
                        }
                        fcmToken?.let {
                            append("fcm_token", it)
                        }
                        if (fileBytes != null && image != null) {
                            append(
                                "image",
                                fileBytes,
                                Headers.build {
                                    append(HttpHeaders.ContentDisposition, "form-data; name=\"image\"; filename=\"${image.name}\"")
                                    append(HttpHeaders.ContentType, image.extension)
                                }
                            )
                        }
                    }
                )
            )
        }.body()
    }

    override suspend fun getFreeTest(page: String): ApiViewResponse<PaginatedFreeTestDto> {
        return httpClient.get {
            url {
                headers {
                    append(
                        HttpHeaders.Authorization,
                        "Token ${tokenManager.token.value}"
                    )
                }
                takeFrom(BASE_URL)
                encodedPath += "${MainService.HOME}/testSeries?page=${page}"
            }
            contentType(ContentType.Application.Json)
        }.body()
    }

    override suspend fun purchaseCourse(id:Int): ApiViewResponse<OrderResponseDto> {
        return httpClient.get {
            url {
                headers {
                    append(
                        HttpHeaders.Authorization,
                        "Token ${tokenManager.token.value}"
                    )
                }
                takeFrom(BASE_URL)
                encodedPath += "${MainService.COURSE}/purchase/${id}"
            }
            contentType(ContentType.Application.Json)
        }.body()
    }

    override suspend fun getCourse(id:Int): ApiViewResponse<CourseDataDTO> {
        return httpClient.get {
            url {
                headers {
                    append(
                        HttpHeaders.Authorization,
                        "Token ${tokenManager.token.value}"
                    )
                }
                takeFrom(BASE_URL)
                encodedPath += "${MainService.COURSE}/${id}"
            }
            contentType(ContentType.Application.Json)
        }.body()
    }

    override suspend fun getCourseVideos(id: Int,page: String): ApiViewResponse<PaginatedCourseVideoDto> {
        return httpClient.get {
            url {
                headers {
                    append(
                        HttpHeaders.Authorization,
                        "Token ${tokenManager.token.value}"
                    )
                }
                takeFrom(BASE_URL)
                encodedPath += "${MainService.COURSE}/${id}/videos?page=${page}"
            }
            contentType(ContentType.Application.Json)
        }.body()
    }

    override suspend fun getCourseTestSeries(id: Int,page: String): ApiViewResponse<PaginatedCourseTestSeriesDto> {
        return httpClient.get {
            url {
                headers {
                    append(
                        HttpHeaders.Authorization,
                        "Token ${tokenManager.token.value}"
                    )
                }
                takeFrom(BASE_URL)
                encodedPath += "${MainService.COURSE}/${id}/testSeries?page=${page}"
            }
            contentType(ContentType.Application.Json)
        }.body()
    }

    override suspend fun getCourseDocuments(id: Int,page: String): ApiViewResponse<PaginatedCourseDocumentDto> {
        return httpClient.get {
            url {
                headers {
                    append(
                        HttpHeaders.Authorization,
                        "Token ${tokenManager.token.value}"
                    )
                }
                takeFrom(BASE_URL)
                encodedPath += "${MainService.COURSE}/${id}/documents?page=${page}"
            }
            contentType(ContentType.Application.Json)
        }.body()
    }

    override suspend fun getTestSeries(id: Int,testSeriesId: Int): ApiViewResponse<TestSeriesDTO> {
        return httpClient.get {
            url {
                headers {
                    append(
                        HttpHeaders.Authorization,
                        "Token ${tokenManager.token.value}"
                    )
                }
                takeFrom(BASE_URL)
                encodedPath += "${MainService.COURSE}/${id}/testSeries/${testSeriesId}"
            }
            contentType(ContentType.Application.Json)
        }.body()
    }

    override suspend fun getEnrolledCourse(page: String): ApiViewResponse<PaginatedCourseDTO> {
        return httpClient.get {
            url {
                headers {
                    append(
                        HttpHeaders.Authorization,
                        "Token ${tokenManager.token.value}"
                    )
                }
                takeFrom(BASE_URL)
                encodedPath += "${MainService.COURSE}/enrolled"
                parameters.append("page",page)
            }
            contentType(ContentType.Application.Json)
        }.body()
    }

    override suspend fun getCourseSchedules(
        id: Int,
        page: String
    ): ApiViewResponse<PaginatedSchedule> {
        return httpClient.get {
            url {
                headers {
                    append(
                        HttpHeaders.Authorization,
                        "Token ${tokenManager.token.value}"
                    )
                }
                takeFrom(BASE_URL)
                encodedPath += "${MainService.COURSE}/schedule/${id}"
                parameters.append("page",page)
            }
            contentType(ContentType.Application.Json)
        }.body()
    }
}