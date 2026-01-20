package com.example.manajemenkeuanganku.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user")
data class User(
    @PrimaryKey(autoGenerate = true)

    val idUser: Int = 0,
    val username: String,
    val password: String
)
