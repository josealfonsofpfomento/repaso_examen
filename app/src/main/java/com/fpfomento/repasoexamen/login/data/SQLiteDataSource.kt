package com.fpfomento.repasoexamen.login.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class SQLiteDataSource @Inject constructor(
    @ApplicationContext context: Context
) : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            "CREATE TABLE $TABLE_USERS (" +
                    "$COL_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "$COL_EMAIL TEXT NOT NULL, " +
                    "$COL_PASSWORD TEXT NOT NULL)"
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_USERS")
        onCreate(db)
    }

    fun saveUser(email: String, password: String) {
        writableDatabase.use { db ->
            db.delete(TABLE_USERS, null, null)
            val values = ContentValues().apply {
                put(COL_EMAIL, email)
                put(COL_PASSWORD, password)
            }
            db.insert(TABLE_USERS, null, values)
        }
    }

    fun getUser(): Pair<String, String>? {
        readableDatabase.use { db ->
            val cursor = db.rawQuery(
                "SELECT $COL_EMAIL, $COL_PASSWORD FROM $TABLE_USERS LIMIT 1",
                null
            )
            cursor.use {
                if (it.moveToFirst()) {
                    val email = it.getString(it.getColumnIndexOrThrow(COL_EMAIL))
                    val password = it.getString(it.getColumnIndexOrThrow(COL_PASSWORD))
                    return email to password
                }
            }
        }
        return null
    }

    private companion object {
        const val DATABASE_NAME = "repaso_examen_sqlite.db"
        const val DATABASE_VERSION = 1
        const val TABLE_USERS = "users"
        const val COL_ID = "id"
        const val COL_EMAIL = "email"
        const val COL_PASSWORD = "password"
    }
}
