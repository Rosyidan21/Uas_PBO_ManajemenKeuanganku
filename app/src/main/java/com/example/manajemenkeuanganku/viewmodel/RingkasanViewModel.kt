package com.example.manajemenkeuanganku.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.example.manajemenkeuanganku.data.database.AppDatabase
import com.example.manajemenkeuanganku.data.entity.CategoryTotal
import com.example.manajemenkeuanganku.data.repository.RingkasanRepository
import kotlinx.coroutines.launch

class RingkasanViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: RingkasanRepository =
        RingkasanRepository(AppDatabase.getDatabase(application).transaksiDao())

    private val _totalPemasukan = MutableLiveData<Long>()
    val totalPemasukan: LiveData<Long> = _totalPemasukan

    private val _totalPengeluaran = MutableLiveData<Long>()
    val totalPengeluaran: LiveData<Long> = _totalPengeluaran

    private val _categoryExpenses = MutableLiveData<List<CategoryTotal>>()
    val categoryExpenses: LiveData<List<CategoryTotal>> = _categoryExpenses

    fun loadRingkasanData(startDate: Long, endDate: Long) {
        viewModelScope.launch {
            _totalPemasukan.value = repository.getTotalPemasukan(startDate, endDate)
            _totalPengeluaran.value = repository.getTotalPengeluaran(startDate, endDate)
            _categoryExpenses.value = repository.getExpensesGroupedByCategory(startDate, endDate)
        }
    }
}