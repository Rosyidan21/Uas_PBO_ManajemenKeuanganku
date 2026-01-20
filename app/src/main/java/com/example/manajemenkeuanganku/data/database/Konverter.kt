package com.example.manajemenkeuanganku.data.database

import androidx.room.TypeConverter
import java.util.Date

class Konverter {

    // Fungsi untuk mengubah Long (timestamp) menjadi Date
    // Dipanggil saat Room membaca data dari database
    @TypeConverter
    fun fromTimestamp(value: Long?): Date? {
        return value?.let { Date(it) }
    }

    // Fungsi untuk mengubah Date menjadi Long (timestamp)
    // Dipanggil saat Room menyimpan data ke database
    @TypeConverter
    fun dateToTimestamp(date: Date?): Long? {
        return date?.time
    }
}