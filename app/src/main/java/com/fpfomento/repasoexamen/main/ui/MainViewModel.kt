package com.fpfomento.repasoexamen.main.ui

import androidx.lifecycle.ViewModel
import com.fpfomento.repasoexamen.login.domain.GetUserUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val getUserUseCase: GetUserUseCase
) : ViewModel() {

    private val _userEmail = MutableStateFlow("")
    val userEmail: StateFlow<String> = _userEmail.asStateFlow()

    init {
        loadUser()
    }

    private fun loadUser() {
        val saved = getUserUseCase()
        if (saved != null) {
            _userEmail.value = saved.first
        }
    }
}
