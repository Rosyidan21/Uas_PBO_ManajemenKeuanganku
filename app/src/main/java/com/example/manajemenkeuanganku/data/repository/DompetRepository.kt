package com.example.manajemenkeuanganku.data.repository

import com.example.manajemenkeuanganku.data.dao.DompetDao
import com.example.manajemenkeuanganku.data.entity.Dompet

class DompetRepository(private val dao: DompetDao) {

    fun getDompetByUser(userId: Int) = dao.getDompetByUser(userId)

    suspend fun insert(dompet: Dompet) = dao.insert(dompet)

    suspend fun delete(dompet: Dompet) = dao.delete(dompet)

    suspend fun update(dompet: Dompet) = dao.update(dompet)
}
