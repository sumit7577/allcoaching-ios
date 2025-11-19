package org.student.allcoaching.business.interactors.main

import kotlinx.coroutines.flow.Flow
import org.student.allcoaching.business.core.DataState
import org.student.allcoaching.data.network.MainService
import kotlinx.coroutines.flow.flow
import org.student.allcoaching.business.constants.DataStoreKeys
import org.student.allcoaching.business.core.AppDataStore
import org.student.allcoaching.business.core.NetworkState
import org.student.allcoaching.business.core.ProgressBarState
import org.student.allcoaching.business.core.UIComponent
import org.student.allcoaching.data.network.common.ErrorResponse
import org.student.allcoaching.data.network.main.responses.AttemptAnswer
import org.student.allcoaching.data.network.main.responses.HomeDTO

class AttemptAnwerInteractor(
    private val service: MainService,
    private val appDataStoreManager: AppDataStore
) {

    fun execute(testSeriesId:Int,result:String): Flow<DataState<AttemptAnswer>> = flow {
        try {

            emit(DataState.Loading(progressBarState = ProgressBarState.FullScreenLoading))

            val token = appDataStoreManager.readValue(DataStoreKeys.TOKEN) ?: "2ec58bf5266161cbe8644e6da3046556b00efe5e"

            val apiResponse = service.attemptAnswer(testSeriesId=testSeriesId,result=result)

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