package com.fpfomento.repasoexamen.login.data

import javax.inject.Inject

class UserRepository @Inject constructor(
    private val dataSource: SharedPreferencesDataSource
) {
    fun saveUser(email: String, password: String) {
        dataSource.saveUser(email, password)
    }

    fun getUser(): Pair<String, String>? {
        return dataSource.getUser()
    }
}
