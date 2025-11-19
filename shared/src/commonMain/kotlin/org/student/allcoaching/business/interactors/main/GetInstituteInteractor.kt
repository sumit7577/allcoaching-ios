package org.student.allcoaching.business.interactors.main

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import org.student.allcoaching.business.constants.DataStoreKeys
import org.student.allcoaching.business.core.AppDataStore
import org.student.allcoaching.business.core.DataState
import org.student.allcoaching.business.core.NetworkState
import org.student.allcoaching.business.core.ProgressBarState
import org.student.allcoaching.business.core.UIComponent
import org.student.allcoaching.data.network.MainService
import org.student.allcoaching.data.network.common.ErrorResponse
import org.student.allcoaching.data.network.main.responses.HomeDTO
import org.student.allcoaching.data.network.main.responses.PaginatedInstituteDto

class GetInstituteInteractor(private val service: MainService) {

    fun execute(id:Long): Flow<DataState<PaginatedInstituteDto>> = flow {
        try {

            emit(DataState.Loading(progressBarState = ProgressBarState.FullScreenLoading))

            val apiResponse = service.getInstitute(id)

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