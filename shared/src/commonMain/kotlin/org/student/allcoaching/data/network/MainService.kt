package org.student.allcoaching.data.network

import allcoaching_student.composeapp.generated.resources.Res
import io.github.vinceglb.filekit.PlatformFile
import io.github.vinceglb.filekit.dialogs.FileKitType
import org.student.allcoaching.data.network.common.ApiViewResponse
import org.student.allcoaching.data.network.main.responses.AttemptAnswer
import org.student.allcoaching.data.network.main.responses.BannerDTO
import org.student.allcoaching.data.network.main.responses.Category
import org.student.allcoaching.data.network.main.responses.CommunityCommentDTO
import org.student.allcoaching.data.network.main.responses.CourseDataDTO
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
import org.student.allcoaching.data.network.main.responses.PostsDTO
import org.student.allcoaching.data.network.main.responses.TestResultDTO
import org.student.allcoaching.data.network.main.responses.TestSeriesDTO
import org.student.allcoaching.data.network.main.responses.UserDto
import org.student.allcoaching.data.network.main.responses.VideoCommentDTO
import org.student.allcoaching.data.network.main.responses.VideoLikeCountDTO
import org.student.allcoaching.data.network.splash.request.OtpRequestDTO
import org.student.allcoaching.data.network.splash.response.LoginResponseDTO
import org.student.allcoaching.data.network.splash.response.OtpResponseDTO


interface MainService {
    companion object{
        const val HOME = "institute"
        const val BANNER = "institute/banner"
        const val CATEGORIES = "institute/categories"
        const val TESTSERIESATTEMPT = "testSeries/attempt"
        const val TESTSERIESSUBMIT = "testSeries/submit"
        const val TESTRESULT = "testSeries/result"
        const val TESTLEADERBOARD = "testSeries/leaderboard"
        const val GETPOST = "posts/"
        const val GETPOSTCOMMENT = "posts/comments"
        const val POSTCOMMENT = "posts/comment"
        const val LOGINUSER = "user/login"
        const val OTP = "user/verify"
        const val SIGNUP = "user/verify/signup"
        const val GETVIDEOCOMMENT = "videos/comments"
        const val ADDVIDEOCOMMENT = "videos/comment"
        const val VIDEOLIKE = "videos/like"
        const val VIDEOVIEW = "videos/views"
        const val COURSE = "course"
    }

    suspend fun getHome():ApiViewResponse<List<HomeDTO>>

    suspend fun getBanners():ApiViewResponse<List<BannerDTO>>

    suspend fun getSearchSuggestion(query:String):ApiViewResponse<List<InstituteDto>>

    suspend fun getInstitute(id: Long) :ApiViewResponse<PaginatedInstituteDto>

    suspend fun getInsCategories():ApiViewResponse<List<Category>>

    suspend fun toggleInsFollow(id:Int):ApiViewResponse<InstituteFollowDTO>

    suspend fun getFollowedInstitute(page: String):ApiViewResponse<PaginatedFollowedInstituteDto>

    suspend fun getInstitutePost(id:Int,page: String):ApiViewResponse<PaginatedCommunityPostDTO>

    suspend fun getVideoComment(id:Int,page: String):ApiViewResponse<PaginatedVideoCommentsDTO>

    suspend fun commentVideo(id:Int,comment: String):ApiViewResponse<VideoCommentDTO>

    suspend fun getVideoLikes(id:Int):ApiViewResponse<VideoLikeCountDTO>

    suspend fun likeVideo(id:Int):ApiViewResponse<Boolean>

    suspend fun purchaseCourse(id:Int):ApiViewResponse<OrderResponseDto>

    suspend fun getCourse(id:Int): ApiViewResponse<CourseDataDTO>

    suspend fun getCourseVideos(id:Int,page: String): ApiViewResponse<PaginatedCourseVideoDto>

    suspend fun getCourseTestSeries(id:Int,page: String): ApiViewResponse<PaginatedCourseTestSeriesDto>

    suspend fun getCourseDocuments(id:Int,page: String): ApiViewResponse<PaginatedCourseDocumentDto>

    suspend fun getTestSeries(id:Int,testSeriesId: Int): ApiViewResponse<TestSeriesDTO>

    suspend fun getEnrolledCourse(page:String):ApiViewResponse<PaginatedCourseDTO>

    suspend fun getCourseSchedules(id:Int,page: String):ApiViewResponse<PaginatedSchedule>

    suspend fun increaseVideoView(id:Int):ApiViewResponse<Int>

    suspend fun attemptAnswer(testSeriesId:Int,result:String):ApiViewResponse<AttemptAnswer>
    
    suspend fun submitTest(testSeriesId: Int):ApiViewResponse<AttemptAnswer>

    suspend fun getResult(testSeriesId: Int):ApiViewResponse<TestResultDTO>

    suspend fun getTestLeaderBoard(testSeriesId: Int,page:String):ApiViewResponse<PaginatedTestSeriesLeaderboard>

    suspend fun getCommunityPost(page:String):ApiViewResponse<PaginatedCommunityPostDTO>

    suspend fun getCommunityComments(id:Long,page: String):ApiViewResponse<PaginatedCommunityCommentDTO>

    suspend fun addPostComment(id:Int,comment:String):ApiViewResponse<CommunityCommentDTO>

    suspend fun loginUser(phone:String):ApiViewResponse<LoginResponseDTO>

    suspend fun verifyOtp(phone:String,otp:String):ApiViewResponse<OtpResponseDTO>

    suspend fun signupUser(email:String,name:String):ApiViewResponse<UserDto>

    suspend fun updateUser(name:String?,fcmToken:String?,image: PlatformFile?):ApiViewResponse<UserDto>

    suspend fun getFreeTest(page:String):ApiViewResponse<PaginatedFreeTestDto>
}