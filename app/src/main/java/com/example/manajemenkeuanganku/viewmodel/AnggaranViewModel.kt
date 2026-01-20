package com.example.manajemenkeuanganku.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.manajemenkeuanganku.data.database.AppDatabase
import com.example.manajemenkeuanganku.data.entity.Anggaran
import com.example.manajemenkeuanganku.data.dao.AnggaranWithKategori
import com.example.manajemenkeuanganku.data.repository.AnggaranRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.launch

class AnggaranViewModel(application: Application) : AndroidViewModel(application) {

    private val anggaranDao = AppDatabase.getDatabase(application).anggaranDao()
    private val repository: AnggaranRepository = AnggaranRepository(anggaranDao)

    val semuaAnggaran: Flow<List<AnggaranWithKategori>> = repository.getAllAnggaran()

    // TAMBAHKAN: LiveData untuk menampung total anggaran
    private val _totalAnggaran = MutableLiveData<Long>()
    val totalAnggaran: LiveData<Long> = _totalAnggaran

    fun tambah(anggaran: Anggaran) {
        viewModelScope.launch {
            repository.insert(anggaran)
            calculateTotalAnggaran() // Hitung ulang total setelah menambah
        }
    }

    fun update(anggaran: Anggaran) {
        viewModelScope.launch {
            repository.update(anggaran)
            calculateTotalAnggaran() // Hitung ulang total setelah mengupdate
        }
    }

    fun hapus(anggaran: Anggaran) {
        viewModelScope.launch {
            repository.delete(anggaran)
            calculateTotalAnggaran() // Hitung ulang total setelah menghapus
        }
    }

    fun hapusById(id: Int) {
        viewModelScope.launch {
            repository.deleteById(id)
            calculateTotalAnggaran() // Hitung ulang total setelah menghapus by ID
        }
    }

    suspend fun getAnggaranById(id: Int): Anggaran? {
        return repository.getAnggaranById(id)
    }

    // TAMBAHKAN: Fungsi untuk menghitung total anggaran dari repository
    fun calculateTotalAnggaran() {
        viewModelScope.launch {
            val total = repository.getTotalAnggaran()
            _totalAnggaran.value = total
        }
    }
}