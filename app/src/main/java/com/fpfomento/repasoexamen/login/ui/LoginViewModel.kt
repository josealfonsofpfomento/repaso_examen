package com.fpfomento.repasoexamen.login.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor() : ViewModel() {

    private val _loginState = MutableStateFlow(LoginState())
    val loginState: StateFlow<LoginState> = _loginState.asStateFlow()

    fun onLoginChanged(email: String, password: String) {
        Log.d("LoginViewModel", "onLoginChanged: $email, $password")
        _loginState.value = _loginState.value.copy(
            permissionsList = listOf(
                "Write",
                "Read"
            )
        )
    }
}

data class LoginState(
    val email: String = "",
    val password: String = "",
    val permissionsList: List<String> = emptyList()
)
