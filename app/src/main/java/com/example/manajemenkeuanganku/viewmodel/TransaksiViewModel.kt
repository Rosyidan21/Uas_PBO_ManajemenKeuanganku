package com.example.manajemenkeuanganku.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.manajemenkeuanganku.data.database.AppDatabase
import com.example.manajemenkeuanganku.data.entity.Kategori // <-- TAMBAHKAN INI
import com.example.manajemenkeuanganku.data.entity.Transaksi
import com.example.manajemenkeuanganku.data.repository.TransaksiRepository
import kotlinx.coroutines.flow.Flow // <-- TAMBAHKAN INI
import kotlinx.coroutines.launch

class TransaksiViewModel(application: Application) : AndroidViewModel(application) {

    private val transaksiDao = AppDatabase.getDatabase(application).transaksiDao()
    private val repository: TransaksiRepository = TransaksiRepository(transaksiDao)
    private val kategoriDao = AppDatabase.getDatabase(application).kategoriDao() // <-- TAMBAHKAN INI

    val semuaTransaksi: LiveData<List<Transaksi>> = repository.getAllTransaksi()

    suspend fun getTransactionById(id: Int): Transaksi? {
        return repository.getTransactionById(id)
    }

    fun tambah(transaksi: Transaksi) {
        viewModelScope.launch {
            repository.insert(transaksi)
        }
    }

    fun hapus(transaksi: Transaksi) {
        viewModelScope.launch {
            repository.delete(transaksi)
        }
    }

    suspend fun getTotalPemasukan(): Long {
        return repository.totalPemasukan()
    }

    suspend fun getTotalPengeluaran(): Long {
        return repository.totalPengeluaran()
    }

    fun update(transaksi: Transaksi) {
        viewModelScope.launch {
            repository.update(transaksi)
        }
    }

    // Method yang baru ditambahkan
    fun getKategoriByTipe(tipe: String): Flow<List<Kategori>> {
        return kategoriDao.getKategoriByTipe(tipe)
    }
}