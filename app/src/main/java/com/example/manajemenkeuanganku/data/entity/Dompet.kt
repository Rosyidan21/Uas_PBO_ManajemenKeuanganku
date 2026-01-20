package com.example.manajemenkeuanganku.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "dompet")
data class Dompet(
    @PrimaryKey(autoGenerate = true)
    val idDompet: Int = 0,
    val userId: Int,
    val namaDompet: String,
    val saldo: Double
)
