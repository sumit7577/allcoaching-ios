package org.student.allcoaching

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import org.student.allcoaching.business.constants.DataStoreKeys
import org.student.allcoaching.business.core.AppDataStore
import org.student.allcoaching.business.core.AppDataStoreManager
import org.student.allcoaching.common.getData
import org.student.allcoaching.data.network.main.responses.UserDto

class TokenManager(
    val appDataStoreManager: AppDataStore
) {
    private val _token = MutableStateFlow<String?>(null)
    val token: StateFlow<String?> = _token

    private val _currentUser = MutableStateFlow<UserDto?>(null)
    val currentUser: StateFlow<UserDto?> = _currentUser

    private val _userVerified = MutableStateFlow("false")
    val userVerified :StateFlow<String> = _userVerified

    private val _pinned = MutableStateFlow("")
    val pinned :StateFlow<String> = _pinned

    init {
        CoroutineScope(Dispatchers.IO).launch {
            _token.value = appDataStoreManager.readValue(DataStoreKeys.TOKEN)
            val userJson = appDataStoreManager.readValue(DataStoreKeys.USER)
            _currentUser.value = if (userJson.isNullOrBlank()) null else Json.decodeFromString(userJson)
            _userVerified.value = appDataStoreManager.readValue(DataStoreKeys.VERIFIED).toString()
            _pinned.value = appDataStoreManager.readValue(DataStoreKeys.PINNED).toString()
        }
    }

    suspend fun saveToken(token: String) {
        appDataStoreManager.setValue(DataStoreKeys.TOKEN, token)
        _token.value = token
    }

    suspend fun saveCurrentUser(user: UserDto) {
        val userJson = Json.encodeToString(user)
        appDataStoreManager.setValue(DataStoreKeys.USER, userJson)
        _currentUser.value = user
    }

    suspend fun updateUserVerified(value:Boolean){
        appDataStoreManager.setValue(DataStoreKeys.VERIFIED, value.toString())
        _userVerified.value = value.toString()
    }

    fun logout(){
        CoroutineScope(Dispatchers.IO).launch {
            appDataStoreManager.setValue(DataStoreKeys.TOKEN, "")
            appDataStoreManager.setValue(DataStoreKeys.USER, "")
            appDataStoreManager.setValue(DataStoreKeys.VERIFIED, "false")

            _token.value = null
            _currentUser.value = null
            _userVerified.value = "false"
        }
    }

    suspend fun pinInstitute(id:String){
        appDataStoreManager.setValue(DataStoreKeys.PINNED,id)
        _pinned.value = id
    }
}