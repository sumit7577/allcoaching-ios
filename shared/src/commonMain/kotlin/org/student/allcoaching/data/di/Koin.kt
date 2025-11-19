package org.student.allcoaching.data.di

import kotlinx.serialization.json.Json
import org.koin.compose.viewmodel.dsl.viewModel
import org.koin.dsl.module
import org.student.allcoaching.SharedViewModel
import org.student.allcoaching.TokenManager
import org.student.allcoaching.business.core.AppDataStore
import org.student.allcoaching.business.core.AppDataStoreManager
import org.student.allcoaching.business.core.KtorHttpClient
import org.student.allcoaching.business.interactors.main.GetHomeInteractor
import org.student.allcoaching.business.interactors.main.GetInstituteInteractor
import org.student.allcoaching.common.Context
import org.student.allcoaching.data.network.MainService
import org.student.allcoaching.data.network.MainServiceImpl
import org.student.allcoaching.ui.main.home.viewModel.HomeViewModel
import org.student.allcoaching.ui.main.institute.viewModel.InstituteViewModel
import org.student.allcoaching.ui.main.video.viewModel.VideoViewModel
import org.koin.compose.viewmodel.dsl.viewModelOf
import org.student.allcoaching.business.interactors.main.AttemptAnwerInteractor
import org.student.allcoaching.business.interactors.main.CoursePurchaseInteractor
import org.student.allcoaching.business.interactors.main.FreeTestInteractors
import org.student.allcoaching.business.interactors.main.GetCommunityPostCommentInteractor
import org.student.allcoaching.business.interactors.main.GetCommunityPostsInteractor
import org.student.allcoaching.business.interactors.main.GetCourseDocumentsInteractor
import org.student.allcoaching.business.interactors.main.GetCourseInteractor
import org.student.allcoaching.business.interactors.main.GetCourseSchedulesInteractor
import org.student.allcoaching.business.interactors.main.GetCourseTestSeriesInteractor
import org.student.allcoaching.business.interactors.main.GetCourseVideosInteractor
import org.student.allcoaching.business.interactors.main.GetEnrolledCourseInteractor
import org.student.allcoaching.business.interactors.main.GetFollowedInstituteInteractor
import org.student.allcoaching.business.interactors.main.GetInsPostInteractor
import org.student.allcoaching.business.interactors.main.GetTestSeriesInteractor
import org.student.allcoaching.business.interactors.main.GetTestSeriesLeaderBoardInteractor
import org.student.allcoaching.business.interactors.main.GetVideoCommentInteractor
import org.student.allcoaching.business.interactors.main.HomeBannerInteractor
import org.student.allcoaching.business.interactors.main.InsCategoriesInteractor
import org.student.allcoaching.business.interactors.main.InsToggleFollowInteractor
import org.student.allcoaching.business.interactors.main.LikeVideoInteractor
import org.student.allcoaching.business.interactors.main.PostCommunityCommentInteractor
import org.student.allcoaching.business.interactors.main.PostVideoCommentInteractor
import org.student.allcoaching.business.interactors.main.SearchInsInteractor
import org.student.allcoaching.business.interactors.main.SubmitTestSeriesInteractor
import org.student.allcoaching.business.interactors.main.TestSeriesResultInteractor
import org.student.allcoaching.business.interactors.main.VideoLikeCounterInteractor
import org.student.allcoaching.business.interactors.main.VideoViewsInteractor
import org.student.allcoaching.business.interactors.main.splash.LoginInteractor
import org.student.allcoaching.business.interactors.main.splash.OtpInteractor
import org.student.allcoaching.business.interactors.main.splash.SignUpInteractor
import org.student.allcoaching.business.interactors.main.splash.UpdateUserInteractor
import org.student.allcoaching.ui.main.testseries.viewModel.TestSeriesViewModel
import org.student.allcoaching.ui.main.TestAnalysis.viewModel.TestAnalysisViewModel
import org.student.allcoaching.ui.main.community.viewModel.CommunityViewModel
import org.student.allcoaching.ui.main.course.viewModel.CourseViewModel
import org.student.allcoaching.ui.main.educators.viewModel.EducatorsViewModel
import org.student.allcoaching.ui.main.enrollment.viewModel.EnrollmentViewModel
import org.student.allcoaching.ui.main.freeTest.viewModel.FreeTestViewModel
import org.student.allcoaching.ui.main.profile.viewModel.EditProfileViewModel
import org.student.allcoaching.ui.splash.viewModel.LoginViewModel
import kotlin.math.sin

fun appModule(context: Context) = module {
    single { Json { isLenient = true; ignoreUnknownKeys = true } }
    single {
        KtorHttpClient.httpClient(get())
    }
    single<MainService> { MainServiceImpl(get(),get()) }
    single<AppDataStore> { AppDataStoreManager(context) }
    factory { SharedViewModel(get()) }
    factory { HomeViewModel(get(),get(),get()) }
    single { InstituteViewModel(get(),get(),get(),get(),get(),get(),get(),get(),get(),get(),get()) }
    single { CourseViewModel(get(),get(),get(),get(),get(),get(),get()) }
    viewModelOf(::VideoViewModel)
    viewModelOf(::CommunityViewModel)
    viewModelOf(::EditProfileViewModel)
    single { EnrollmentViewModel(get()) }
    single { EducatorsViewModel(get()) }
    single { LoginViewModel(get(),get(),get(),get()) }
    single { TestSeriesViewModel(get(),get(),get()) }
    single { TestAnalysisViewModel(get(),get()) }
    single { TokenManager(get()) }
    single { GetHomeInteractor(get(),get()) }
    single { GetInstituteInteractor(get()) }
    single { InsToggleFollowInteractor(get()) }
    single { GetInsPostInteractor(get()) }
    single { AttemptAnwerInteractor(get(),get()) }
    single { SubmitTestSeriesInteractor(get(),get()) }
    single { TestSeriesResultInteractor(get(),get()) }
    single { GetCommunityPostsInteractor(get()) }
    single { GetCommunityPostCommentInteractor(get()) }
    single { PostCommunityCommentInteractor(get()) }
    single { LoginInteractor(get()) }
    single { OtpInteractor(get()) }
    single { InsCategoriesInteractor(get()) }
    single { HomeBannerInteractor(get()) }
    single { SearchInsInteractor(get()) }
    single { GetVideoCommentInteractor(get()) }
    single { PostVideoCommentInteractor(get()) }
    single { SignUpInteractor(get()) }
    single { VideoLikeCounterInteractor(get()) }
    single { LikeVideoInteractor(get()) }
    single { VideoViewsInteractor(get()) }
    single { CoursePurchaseInteractor(get()) }
    single { GetCourseInteractor(get()) }
    single { GetTestSeriesLeaderBoardInteractor(get()) }
    single { GetEnrolledCourseInteractor(get()) }
    single { GetFollowedInstituteInteractor(get()) }
    single { GetCourseSchedulesInteractor(get()) }
    single { GetCourseVideosInteractor(get()) }
    single { GetCourseTestSeriesInteractor(get()) }
    single { GetCourseDocumentsInteractor(get()) }
    single { GetTestSeriesInteractor(get()) }
    single { UpdateUserInteractor(get()) }
    single{ FreeTestInteractors(get()) }
    single{ FreeTestViewModel(get(),get()) }
}