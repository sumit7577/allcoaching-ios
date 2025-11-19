package org.student.allcoaching.business.interactors.main

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.student.allcoaching.business.core.DataState
import org.student.allcoaching.business.core.NetworkState
import org.student.allcoaching.business.core.ProgressBarState
import org.student.allcoaching.business.core.UIComponent
import org.student.allcoaching.data.network.MainService
import org.student.allcoaching.data.network.common.ErrorResponse
import org.student.allcoaching.data.network.main.responses.PaginatedTestSeriesLeaderboard

class GetTestSeriesLeaderBoardInteractor(
    private val service: MainService
) {
    fun execute(id:Int,page:String): Flow<DataState<PaginatedTestSeriesLeaderboard>> = flow {
        try {

            emit(DataState.Loading(progressBarState = ProgressBarState.FullScreenLoading))

            val apiResponse = service.getTestLeaderBoard(id,page)

            if(apiResponse.status == false){
                emit(
                    DataState.Response(
                        uiComponent = UIComponent.Dialog(
                            alert = ErrorResponse(
                                title="somehtin",
                                message = apiResponse.error
                            )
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