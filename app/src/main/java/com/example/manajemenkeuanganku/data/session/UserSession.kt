package com.example.manajemenkeuanganku.data.session

object UserSession {

    private var userId: Int = -1
    private var username: String? = null

    fun setUser(
        userId: Int,
        username: String?
    ) {
        this.userId = userId
        this.username = username
    }

    fun getUserId(): Int {
        if (userId == -1) {
            throw IllegalStateException("User belum login")
        }
        return userId
    }

    fun logout() {
        userId = -1
        username = null
    }
}
