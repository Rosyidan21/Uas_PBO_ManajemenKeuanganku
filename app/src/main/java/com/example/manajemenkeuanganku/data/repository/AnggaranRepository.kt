package com.example.manajemenkeuanganku.data.repository

import com.example.manajemenkeuanganku.data.dao.AnggaranDao
import com.example.manajemenkeuanganku.data.dao.AnggaranWithKategori // <-- PERBAIKAN IMPORT INI
import com.example.manajemenkeuanganku.data.entity.Anggaran
import kotlinx.coroutines.flow.Flow

class AnggaranRepository(private val anggaranDao: AnggaranDao) {

    fun getAllAnggaran(): Flow<List<AnggaranWithKategori>> {
        return anggaranDao.getAllAnggaranWithKategori()
    }

    suspend fun insert(anggaran: Anggaran) {
        anggaranDao.insert(anggaran)
    }

    suspend fun update(anggaran: Anggaran) {
        anggaranDao.update(anggaran)
    }

    suspend fun delete(anggaran: Anggaran) {
        anggaranDao.delete(anggaran)
    }

    suspend fun deleteById(id: Int) {
        anggaranDao.deleteById(id)
    }

    suspend fun getAnggaranById(id: Int): Anggaran? {
        return anggaranDao.getAnggaranById(id)
    }

    suspend fun getTotalAnggaran(): Long {
        return anggaranDao.getTotalAnggaran() ?: 0L
    }
}