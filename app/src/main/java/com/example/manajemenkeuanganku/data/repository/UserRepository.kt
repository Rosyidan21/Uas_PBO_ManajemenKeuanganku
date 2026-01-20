package com.example.manajemenkeuanganku.data.repository

import androidx.lifecycle.LiveData
import com.example.manajemenkeuanganku.data.dao.UserDao
import com.example.manajemenkeuanganku.data.entity.User

class UserRepository(private val userDao: UserDao) {

    // ambil user tersimpan (misalnya untuk auto login)
    fun getUser(): LiveData<User?> {
        return userDao.getUser()
    }

    // register user
    suspend fun register(user: User) {
        userDao.insert(user)
    }

    // insert / update user
    suspend fun insert(user: User) {
        userDao.insert(user)
    }

    // LOGIN (INI YANG DIBENARKAN)
    suspend fun login(username: String, password: String): User? {
        return userDao.login(username, password)
    }
}
