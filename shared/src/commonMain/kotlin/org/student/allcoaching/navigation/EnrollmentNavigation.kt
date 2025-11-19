package org.student.allcoaching.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface EnrollmentNavigation {

    @Serializable
    data object Enrollment : EnrollmentNavigation
}