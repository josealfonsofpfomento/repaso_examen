package com.fpfomento.repasoexamen.login.data

import android.content.SharedPreferences
import javax.inject.Inject
import androidx.core.content.edit

class SharedPreferencesDataSource @Inject constructor(
    private val sharedPreferences: SharedPreferences
) {
    fun saveUser(email: String, password: String) {
        sharedPreferences.edit {
            putString(KEY_EMAIL, email).putString(KEY_PASSWORD, password)
        }
    }

    fun getUser(): Pair<String, String>? {
        val email = sharedPreferences.getString(KEY_EMAIL, null)
        val password = sharedPreferences.getString(KEY_PASSWORD, null)
        return if (email != null && password != null) email to password else null
    }

    private companion object {
        const val KEY_EMAIL = "user_email"
        const val KEY_PASSWORD = "user_password"
    }
}
