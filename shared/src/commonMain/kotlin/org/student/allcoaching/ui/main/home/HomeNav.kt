package org.student.allcoaching.ui.main.home

import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navDeepLink
import androidx.navigation.toRoute
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import org.koin.compose.koinInject
import org.student.allcoaching.navigation.HomeNavigation



fun NavGraphBuilder.homeNavGraph(
    navigator: NavHostController,
    logout: () -> Unit,
    hideBottomBar: (Boolean) -> Unit,
    navigateToProfile: () -> Unit,
    navigateToNotification: () -> Unit,
) {
    composable<HomeNavigation.Home> {
        //val sharedViewModel: SharedViewModel = koinInject()

        // Observe the pinned institute
        //val pinnedId by sharedViewModel.pinnedInstitute.collectAsStateWithLifecycle()
        val hasNavigatedToPinned = remember { mutableStateOf(false) }

        // Navigate to pinned institute screen only once
        LaunchedEffect(Unit) {
            /*if (pinnedId.isNotBlank() && !hasNavigatedToPinned.value) {
                hasNavigatedToPinned.value = true
                navigator.navigate(HomeNavigation.Institute(pinnedId.toLong()))
            }*/
        }
        hideBottomBar(false)
        //val viewModel: HomeViewModel = koinInject()
        HomeScreen()
    }



    /*composable<HomeNavigation.Search> {
        hideBottomBar(true)
        SearchInsScreen() { id, institute ->
            val ins = Json.encodeToString(institute)
            navigator.navigate(HomeNavigation.Institute(id))
        }
    }

    composable<HomeNavigation.Institute>(
        deepLinks = listOf(
            navDeepLink {
                uriPattern = "https://allcoaching.in/institute?Id={Id}"
            }
        )
    ) { backStackEntry ->
        val viewModel: InstituteViewModel = koinInject()
        val freeCourseId = viewModel.state.value.data?.data?.freeCourse?.id
        val argument = backStackEntry.toRoute<HomeNavigation.Institute>()
        val currId = viewModel.state.value.data?.data?.institute?.id
        val id = argument.Id
        LaunchedEffect(id) {
            if (id != null && currId?.toLong() != id) {
                viewModel.onTriggerEvent(InstituteEvent.GetInstitute(id))
            }
            Analytics.logEvent(
                name = "institute_view",
                params = mapOf(
                    "institute_id" to id.toString()
                )
            )
        }
        hideBottomBar(true)
        InstituteScreen(
            state = viewModel.state.value,
            navigateToVideo = { navigator.navigate(HomeNavigation.VideoPlayer(it)) },
            navigateToTest = {
                navigator.navigate(
                    HomeNavigation.TestSeries(
                        it.toLong(),
                        freeCourseId!!
                    )
                )
            },
            navigateToDocs = { navigator.navigate(HomeNavigation.PdfViewer(it)) },
            navigateBack = { navigator.navigateUp() },
            navigateToCourse = { ids, course ->
                val courseString = Json.encodeToString(course)
                navigator.navigate(HomeNavigation.Course(ids, courseString))
            }
        )
    }

    composable<HomeNavigation.Course> { backStackEntry ->
        val viewModel: CourseViewModel = koinInject()
        val insViewModel: InstituteViewModel = koinInject()
        val argument = backStackEntry.toRoute<HomeNavigation.Course>()
        val id = argument.id
        val course = argument.course
        val courseJson = Json.decodeFromString<CourseDto>(course)
        val currId = viewModel.state.value.courseData?.course?.id
        LaunchedEffect(id) {
            if (currId != id) {
                viewModel.onTriggerEvent(CourseEvent.SetCourse(courseJson))
            }
            Analytics.logEvent(
                name = "course_view",
                params = mapOf(
                    "institute_id" to insViewModel.state.value.data?.data?.institute?.id.toString(),
                    "course_id" to id.toString()
                )
            )
        }
        hideBottomBar(true)
        CourseScreen(
            viewModel = viewModel,
            navigateToVideo = { uri, demo ->
                navigator.navigate(
                    HomeNavigation.VideoPlayer(
                        uri,
                        true,
                        demo
                    )
                )
            },
            navigateToTest = {
                navigator.navigate(
                    HomeNavigation.TestSeries(
                        it.toLong(),
                        id
                    )
                )
            },
            navigateToDocs = { navigator.navigate(HomeNavigation.PdfViewer(it)) },
            navigator = navigator
        )
    }

    composable<HomeNavigation.VideoPlayer> { backStackEntry ->
        val courseViewModel: CourseViewModel = koinInject()
        val insViewModel: InstituteViewModel = koinInject()
        val argument = backStackEntry.toRoute<HomeNavigation.VideoPlayer>()
        val uri = argument.uri
        val fromCourse = argument.fromCourse
        val isDemo = argument.isDemo
        hideBottomBar(true)

        LaunchedEffect(Unit){
            Analytics.logEvent(
                name = "video_view",
                params = mapOf(
                    "institute_id" to insViewModel.state.value.data?.data?.institute?.id.toString(),
                    "course_id" to courseViewModel.state.value.course?.id.toString(),
                    "video_uri" to uri
                )
            )
        }

        VideoScreenHandler(selectedTrackId = uri, fromCourse = fromCourse, isDemo = isDemo)
    }

    composable<HomeNavigation.TestSeries> { backStackEntry ->
        val insViewModel: InstituteViewModel = koinInject()
        val argument = backStackEntry.toRoute<HomeNavigation.TestSeries>()
        val id = argument.Id
        val courseId = argument.courseId
        hideBottomBar(true)

        LaunchedEffect(Unit){
            Analytics.logEvent(
                name = "test_view",
                params = mapOf(
                    "institute_id" to insViewModel.state.value.data?.data?.institute?.id.toString(),
                    "course_id" to courseId.toString(),
                    "test_id" to id.toString()
                )
            )
        }

        TestSeriesHandler(id = id, courseId = courseId,navController=navigator) {
            navigator.navigate(HomeNavigation.TestSeriesAnalysis(id))
        }
    }

    composable<HomeNavigation.TestSeriesAnalysis> { backStackEntry ->
        val argument = backStackEntry.toRoute<HomeNavigation.TestSeriesAnalysis>()
        val id = argument.Id
        hideBottomBar(true)
        TestAnalysisScreenHandler(id = id,navController = navigator) { uuid, id ->
            navigator.navigate(HomeNavigation.TestSeriesSolution(uuid, id))
        }
    }

    composable<HomeNavigation.TestSeriesSolution> { backStackEntry ->
        val argument = backStackEntry.toRoute<HomeNavigation.TestSeriesSolution>()
        val id = argument.Id
        val questionUuid = argument.key
        hideBottomBar(true)
        TestSolutionScreenHandler(id=id,questionUuid= questionUuid)
    }

    composable<HomeNavigation.PdfViewer> { backStackEntry ->
        val courseViewModel: CourseViewModel = koinInject()
        val insViewModel: InstituteViewModel = koinInject()

        val argument = backStackEntry.toRoute<HomeNavigation.PdfViewer>()
        val fileDetail = argument.document
        val docJson = Json.decodeFromString<DocumentDto>(fileDetail)
        hideBottomBar(true)

        LaunchedEffect(Unit){
            Analytics.logEvent(
                name = "document_view",
                params = mapOf(
                    "institute_id" to insViewModel.state.value.data?.data?.institute?.id.toString(),
                    "course_id" to courseViewModel.state.value.course?.id.toString(),
                    "document_id" to fileDetail
                )
            )
        }
        PdfViewerScreen(document = docJson)
    }

    */
}