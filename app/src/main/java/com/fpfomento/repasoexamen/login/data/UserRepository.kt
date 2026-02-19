package com.fpfomento.repasoexamen.login.data

import javax.inject.Inject

class UserRepository @Inject constructor(
    private val sharedPreferencesDataSource: SharedPreferencesDataSource,
    private val roomDataSource: RoomDataSource,
    private val sqliteDataSource: SQLiteDataSource
) {
    fun saveUser(email: String, password: String) {
        sharedPreferencesDataSource.saveUser(email, password)
        sqliteDataSource.saveUser(email, password)
    }

    suspend fun saveUserRoom(email: String, password: String) {
        roomDataSource.saveUser(email, password)
    }

    fun getUser(): Pair<String, String>? {
        return sharedPreferencesDataSource.getUser()
    }

    suspend fun getUserRoom(): Pair<String, String>? {
        return roomDataSource.getUser()
    }

    fun getUserSQLite(): Pair<String, String>? {
        return sqliteDataSource.getUser()
    }
}
