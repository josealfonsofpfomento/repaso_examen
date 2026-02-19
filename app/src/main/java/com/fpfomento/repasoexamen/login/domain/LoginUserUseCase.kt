package com.fpfomento.repasoexamen.login.domain

import com.fpfomento.repasoexamen.login.data.UserRepository
import javax.inject.Inject

class LoginUserUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    operator fun invoke(email: String, password: String) {
        userRepository.saveUser(email, password)
    }
}
