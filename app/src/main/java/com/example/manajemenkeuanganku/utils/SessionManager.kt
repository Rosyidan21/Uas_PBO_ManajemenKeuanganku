package com.example.manajemenkeuanganku.utils

import android.content.Context
import android.content.SharedPreferences

class SessionManager(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("user_session", Context.MODE_PRIVATE)

    fun saveUser(userId: Int, username: String) {
        prefs.edit()
            .putInt("user_id", userId)
            .putString("username", username)
            .apply()
    }

    fun getUserId(): Int {
        return prefs.getInt("user_id", -1)
    }

    fun getUsername(): String? {
        return prefs.getString("username", null)
    }

    fun logout() {
        prefs.edit().clear().apply()
    }
}
