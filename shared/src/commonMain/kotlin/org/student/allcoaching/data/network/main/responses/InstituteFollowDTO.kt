package org.student.allcoaching.data.network.main.responses

import kotlinx.serialization.Serializable

@Serializable
data class InstituteFollowDTO(
    val followed:Boolean = false
)