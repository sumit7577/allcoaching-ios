package org.student.allcoaching.business.interactors.main

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.student.allcoaching.business.core.DataState
import org.student.allcoaching.business.core.NetworkState
import org.student.allcoaching.business.core.ProgressBarState
import org.student.allcoaching.business.core.UIComponent
import org.student.allcoaching.data.network.MainService
import org.student.allcoaching.data.network.common.ApiViewResponse
import org.student.allcoaching.data.network.common.ErrorResponse
import org.student.allcoaching.data.network.main.responses.OrderResponseDto
import org.student.allcoaching.data.network.main.responses.PaginatedCourseDocumentDto
import org.student.allcoaching.data.network.main.responses.PaginatedCourseTestSeriesDto
import org.student.allcoaching.data.network.main.responses.PaginatedCourseVideoDto
import org.student.allcoaching.data.network.main.responses.PaginatedInstituteDto

class GetCourseDocumentsInteractor (private val service: MainService){
    fun execute(id:Int,page:String): Flow<DataState<PaginatedCourseDocumentDto>> = flow {
        try {
            emit(DataState.Loading(progressBarState = ProgressBarState.FullScreenLoading))

            val apiResponse = service.getCourseDocuments(id,page)

            if(apiResponse.status == false){
                emit(
                    DataState.Response(
                        uiComponent = UIComponent.None(
                            message = apiResponse.error
                        )
                    )
                )
            }

            emit(DataState.NetworkStatus(NetworkState.Good))
            emit(
                DataState.Data(
                    data = apiResponse.result,
                    status = apiResponse.status
                )
            )

        }
        catch (e: Exception) {
            e.printStackTrace()
            print("exception ${e.message}")
            emit(DataState.NetworkStatus(NetworkState.Failed))
            //emit(handleUseCaseException(e))

        } finally {
            emit(DataState.Loading(progressBarState = ProgressBarState.Idle))
        }
    }
}