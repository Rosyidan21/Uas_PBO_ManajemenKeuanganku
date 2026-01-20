package com.example.manajemenkeuanganku.data.repository

import com.example.manajemenkeuanganku.data.dao.TransaksiDao
import com.example.manajemenkeuanganku.data.entity.CategoryTotal

class RingkasanRepository(private val transaksiDao: TransaksiDao) {

    suspend fun getTotalPemasukan(startDate: Long, endDate: Long): Long {
        return transaksiDao.totalPemasukanByDateRange(startDate, endDate) ?: 0L
    }

    suspend fun getTotalPengeluaran(startDate: Long, endDate: Long): Long {
        return transaksiDao.totalPengeluaranByDateRange(startDate, endDate) ?: 0L
    }

    suspend fun getExpensesGroupedByCategory(startDate: Long, endDate: Long): List<CategoryTotal> {
        return transaksiDao.getExpensesGroupedByCategory(startDate, endDate)
    }
}