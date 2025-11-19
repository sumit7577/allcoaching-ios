package org.student.allcoaching.navigation

import kotlinx.serialization.Serializable


@Serializable
sealed interface HomeNavigation {

    @Serializable
    data object Home : HomeNavigation

    @Serializable
    data object Search : HomeNavigation

    @Serializable
    data class Institute(val Id: Long) : HomeNavigation

    @Serializable
    data class Course(val id:Int, val course:String) : HomeNavigation

    @Serializable
    data class VideoPlayer(val uri:String,val fromCourse: Boolean=false,val isDemo:Boolean= false):HomeNavigation

    @Serializable
    data class TestSeries(val Id:Long,val courseId:Int = 0) : HomeNavigation

    @Serializable
    data class TestSeriesAnalysis(val Id:Long):HomeNavigation

    @Serializable
    data class TestSeriesSolution(val key:String, val Id:Int):HomeNavigation

    @Serializable
    data class PdfViewer(val document:String):HomeNavigation

}