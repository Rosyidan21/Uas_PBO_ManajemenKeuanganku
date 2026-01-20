package com.example.manajemenkeuanganku.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "transaksi")
data class Transaksi(

    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val userId: Int,
    val dompetId: Int,
    val kategoriId: Int,
    val jumlah: Long,
    val tipe: String,        // PEMASUKAN / PENGELUARAN
    val keterangan: String,
    val tanggal: Date
)
