package com.example.manajemenkeuanganku.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "kategori")
data class Kategori(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    @ColumnInfo(name = "nama")
    val nama: String,

    val tipe: String
) {
    // TAMBAHKAN INI: Agar Spinner tahu harus menampilkan apa
    override fun toString(): String {
        return nama
    }
}