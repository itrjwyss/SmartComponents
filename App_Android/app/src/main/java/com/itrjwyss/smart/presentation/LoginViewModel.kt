package com.itrjwyss.smart.presentation

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.itrjwyss.smart.SmartApp.Companion.APP_GENERAL_TAG
import com.itrjwyss.smart.data.local.PreferencesHandler
import com.itrjwyss.smart.data.remote.api.AuthApiService
import com.itrjwyss.smart.data.remote.model.request.LoginRequest
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class LoginState {
    data object Loading : LoginState()
    data object Success : LoginState()
    data class Error(val message: String) : LoginState()
}

class LoginViewModel(
    private val preferencesHandler: PreferencesHandler,
    private val authService: AuthApiService
) : ViewModel() {

    private val _uiState = MutableStateFlow<LoginState>(LoginState.Success)
    val uiState: StateFlow<LoginState> = _uiState.asStateFlow()

    fun onLogin(
        email: String,
        password: String,
        onSuccess: () -> Unit
    ) = viewModelScope.launch {
        _uiState.value = LoginState.Loading

        try {
            val response = authService.login(
                LoginRequest(
                    email = email,
                    password = password
                )
            )
            Log.i(APP_GENERAL_TAG,"${response.body()}")
            if (response.isSuccessful) {
                response.body()?.let { baseResponse ->
                    if (baseResponse.success) {
                        val authHeader = response.headers()["Authorization"]
                        if (!authHeader.isNullOrBlank()) {
                            preferencesHandler.saveToken(authHeader)
                        }

                        onSuccess()
                    } else {
                        _uiState.value = LoginState.Error(baseResponse.message)
                    }
                } ?: {
                    _uiState.value = LoginState.Error("Ha ocurrido un error, por favor intente más tarde.")
                }
            } else {
                _uiState.value = LoginState.Error(response.message())
            }
        } catch (e: Exception) {
            _uiState.value = LoginState.Error(e.message ?: "Ha ocurrido un error, por favor intente más tarde.")
        }
    }
}