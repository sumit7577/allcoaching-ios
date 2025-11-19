package org.student.allcoaching

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform