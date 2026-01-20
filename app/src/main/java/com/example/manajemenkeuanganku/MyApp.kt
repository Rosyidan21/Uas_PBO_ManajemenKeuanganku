package com.example.manajemenkeuanganku

import android.app.Application
import com.example.manajemenkeuanganku.data.database.AppDatabase
import com.example.manajemenkeuanganku.data.repository.TransaksiRepository

class MyApp : Application() {

    // Database dibuat sekali selama aplikasi hidup
    val database: AppDatabase by lazy {
        AppDatabase.getDatabase(this)
    }

    // Repository global (dipakai semua ViewModel)
    val repository: TransaksiRepository by lazy {
        TransaksiRepository(database.transaksiDao())
    }
}
