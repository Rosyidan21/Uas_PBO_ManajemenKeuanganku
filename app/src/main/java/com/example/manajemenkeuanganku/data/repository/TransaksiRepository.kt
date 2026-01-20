package com.example.manajemenkeuanganku.data.repository

import androidx.lifecycle.LiveData
import com.example.manajemenkeuanganku.data.dao.TransaksiDao
import com.example.manajemenkeuanganku.data.entity.Transaksi

class TransaksiRepository(private val transaksiDao: TransaksiDao) {

    // ===== READ =====
    fun getAllTransaksi(): LiveData<List<Transaksi>> {
        return transaksiDao.getAllTransaksi()
    }

    suspend fun getTransactionById(id: Int): Transaksi? {
        return transaksiDao.getTransactionById(id)
    }

    // ===== CREATE =====
    suspend fun insert(transaksi: Transaksi) {
        transaksiDao.insert(transaksi)
    }

    // ===== UPDATE (HANYA SATU) =====
    suspend fun update(transaksi: Transaksi) {
        transaksiDao.update(transaksi)
    }

    // ===== DELETE =====
    suspend fun delete(transaksi: Transaksi) {
        transaksiDao.delete(transaksi)
    }

    // ===== RINGKASAN =====
    suspend fun totalPemasukan(): Long {
        return transaksiDao.totalPemasukan() ?: 0L
    }

    suspend fun totalPengeluaran(): Long {
        return transaksiDao.totalPengeluaran() ?: 0L
    }
}