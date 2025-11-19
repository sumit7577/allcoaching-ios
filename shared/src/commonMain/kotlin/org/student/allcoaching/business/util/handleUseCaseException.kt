package org.student.allcoaching.business.util

import org.student.allcoaching.business.core.DataState
import org.student.allcoaching.business.core.UIComponent
import org.student.allcoaching.data.network.common.ErrorResponse


fun <T> handleUseCaseException(e: Exception): DataState<T> {

    val splitList: List<String> = e.message?.split("") ?: listOf()


    if (splitList.size<=1) {
        /*  return  DataState.Response<T>(
              uiComponent = UIComponent.Dialog(
                  alert = JAlertResponse(FAILED_NETWORK_TITLE, FAILED_NETWORK)
              )
          )*/
        return DataState.Response(
            uiComponent = UIComponent.None("")
        )
    }


    val title = splitList[1]
    val message = splitList[2]

    e.printStackTrace()


    return DataState.Response(
        uiComponent = UIComponent.Dialog(
            ErrorResponse(
                title = title,
                message = message,
            )
        )
    )
}