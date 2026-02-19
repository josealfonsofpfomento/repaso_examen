package com.fpfomento.repasoexamen.login.data

import javax.inject.Inject

class RoomDataSource @Inject constructor(
    private val userDao: UserDao
) {
    suspend fun saveUser(email: String, password: String) {
        userDao.insertUser(UserEntity(email = email, password = password))
    }

    suspend fun getUser(): Pair<String, String>? {
        val user = userDao.getLastUser()
        return if (user != null) user.email to user.password else null
    }
}
