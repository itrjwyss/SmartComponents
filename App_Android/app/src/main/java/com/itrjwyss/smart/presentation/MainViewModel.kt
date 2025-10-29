package com.itrjwyss.smart.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.itrjwyss.smart.data.local.PreferencesHandler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed class MainState {
    data object Loading : MainState()
    data object Authenticated : MainState()
    data object Unauthenticated : MainState()
}

class MainViewModel(
    private val preferencesHandler: PreferencesHandler
) : ViewModel() {

    private val _state = MutableStateFlow<MainState>(MainState.Loading)
    val state: StateFlow<MainState> = _state.asStateFlow()

    init {
        checkAuthentication()
    }

    private fun checkAuthentication() {
        viewModelScope.launch {
//            preferencesHandler.getToken().collect { token ->
//                _state.value = if (token != null) {
                    MainState.Authenticated
//
//            }
        }
    }
}
