package com.example.manajemenkeuanganku.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.manajemenkeuanganku.data.database.AppDatabase
import com.example.manajemenkeuanganku.data.entity.User
import com.example.manajemenkeuanganku.data.repository.UserRepository
import kotlinx.coroutines.launch

class UserViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: UserRepository

    // untuk observe user yang tersimpan
    val user: LiveData<User?>

    init {
        val userDao = AppDatabase.getDatabase(application).userDao()
        repository = UserRepository(userDao)
        user = repository.getUser()
    }

    // REGISTER / INSERT USER
    fun register(user: User) {
        viewModelScope.launch {
            repository.insert(user)
        }
    }

    // LOGIN (callback result)
    fun login(
        username: String,
        password: String,
        onResult: (User?) -> Unit
    ) {
        viewModelScope.launch {
            val result = repository.login(username, password)
            onResult(result)
        }
    }
}
