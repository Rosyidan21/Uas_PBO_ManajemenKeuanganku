package com.example.manajemenkeuanganku.data.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "anggaran")
data class Anggaran(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    @ColumnInfo(name = "kategoriId")
    val kategoriId: Int,

    @ColumnInfo(name = "jumlah")
    val jumlah: Long,

    @ColumnInfo(name = "periode")
    val periode: String,

    @ColumnInfo(name = "keterangan")
    val keterangan: String = "" // Tambahkan kolom keterangan, default kosong
)