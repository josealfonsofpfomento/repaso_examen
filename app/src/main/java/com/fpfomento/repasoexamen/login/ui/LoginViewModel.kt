package com.fpfomento.repasoexamen.login.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.fpfomento.repasoexamen.login.domain.GetUserUseCase
import com.fpfomento.repasoexamen.login.domain.LoginUserUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUserUseCase: LoginUserUseCase,
) : ViewModel() {

    private val _loginState = MutableStateFlow(LoginState())
    val loginState: StateFlow<LoginState> = _loginState.asStateFlow()

    private val _snackbarMessage = MutableSharedFlow<String>()
    val snackbarMessage: SharedFlow<String> = _snackbarMessage.asSharedFlow()

    private val _navigateToMain = MutableSharedFlow<Unit>()
    val navigateToMain: SharedFlow<Unit> = _navigateToMain.asSharedFlow()

    init {
//        startSnackbarTimer()
    }

    private fun startSnackbarTimer() {
        viewModelScope.launch {
            var count = 0
            while (true) {
                delay(2000)
                count++
                _snackbarMessage.emit("Mensaje #$count - Han pasado ${count * 5}s")
            }
        }
    }

    fun onLoginChanged(email: String, password: String) {
        Log.d("LoginViewModel", "onLoginChanged: $email, $password")
        viewModelScope.launch {
            loginUserUseCase(email, password)
            _loginState.value = _loginState.value.copy(
                permissionsList = listOf(
                    "Write",
                    "Read"
                )
            )
            _navigateToMain.emit(Unit)
        }
    }
}

data class LoginState(
    val email: String = "",
    val password: String = "",
    val permissionsList: List<String> = emptyList()
)
