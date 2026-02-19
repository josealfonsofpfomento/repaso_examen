package com.fpfomento.repasoexamen.login.domain

import com.fpfomento.repasoexamen.login.data.UserRepository
import javax.inject.Inject

class GetUserUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    operator fun invoke(): Pair<String, String>? {
        return userRepository.getUser()
    }

    suspend fun fromRoom(): Pair<String, String>? {
        return userRepository.getUserRoom()
    }

    fun fromSQLite(): Pair<String, String>? {
        return userRepository.getUserSQLite()
    }
}
