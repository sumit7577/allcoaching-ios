package org.student.allcoaching.business.util

fun createThumbnailUrl(guid:String,fileName:String):String{
    val BASE_URL = "https://vz-e7cc5ae7-8d3.b-cdn.net/"
    return "${BASE_URL}${guid}/${fileName}"
}