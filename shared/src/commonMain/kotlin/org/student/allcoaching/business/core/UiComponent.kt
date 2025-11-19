package org.student.allcoaching.business.core

import org.student.allcoaching.data.network.common.ErrorResponse

sealed class UIComponent {

    data class Toast(
        val alert:ErrorResponse
    ): UIComponent()

    data class Dialog(
        val alert: ErrorResponse
    ): UIComponent()


    data class ToastSimple(
        val title:String,
    ): UIComponent()

    data class DialogSimple(
        val title:String,
        val description:String
    ): UIComponent()


    data class None(
        val message:String,
    ): UIComponent()


}