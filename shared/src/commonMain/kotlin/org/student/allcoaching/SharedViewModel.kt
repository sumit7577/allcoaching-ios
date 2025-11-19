package org.student.allcoaching

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.chrisbanes.haze.HazeState
import io.github.vinceglb.filekit.PlatformFile
import kotlinx.coroutines.flow.StateFlow
import org.student.allcoaching.data.network.main.responses.UserDto

class SharedViewModel(
    val tokenManager: TokenManager
) : ViewModel(){
    private var _hazeState: HazeState? = null
    val hazeState: HazeState?
        get() = _hazeState

    fun setHazeState(state: HazeState) {
        if (_hazeState == null) {
            _hazeState = state
        }
    }
    val token: StateFlow<String?> = tokenManager.token

    val user:StateFlow<UserDto?> = tokenManager.currentUser

    val userVerified:StateFlow<String> = tokenManager.userVerified

    fun logoutUser(){
        tokenManager.logout()
    }

    val pinnedInstitute:StateFlow<String> = tokenManager.pinned
}