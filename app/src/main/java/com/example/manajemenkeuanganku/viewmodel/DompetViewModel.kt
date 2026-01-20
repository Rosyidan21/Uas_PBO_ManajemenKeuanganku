package com.example.manajemenkeuanganku.ui.dompet

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import com.example.manajemenkeuanganku.data.database.AppDatabase
import com.example.manajemenkeuanganku.data.entity.Dompet
import com.example.manajemenkeuanganku.data.session.UserSession

class DompetViewModel(application: Application) : AndroidViewModel(application) {

    private val dompetDao =
        AppDatabase.getDatabase(application).dompetDao()

    val semuaDompet: LiveData<List<Dompet>> =
        dompetDao.getDompetByUser(
            UserSession.getUserId()
        )
}
