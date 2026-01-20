package com.example.manajemenkeuanganku.data.repository

import com.example.manajemenkeuanganku.data.dao.KategoriDao
import com.example.manajemenkeuanganku.data.entity.Kategori

class KategoriRepository(private val kategoriDao: KategoriDao) {

    fun getSemuaKategori() =
        kategoriDao.getSemuaKategori()

    fun getKategoriByTipe(tipe: String) =
        kategoriDao.getKategoriByTipe(tipe)

    suspend fun insert(kategori: Kategori) {
        kategoriDao.insert(kategori)
    }

    suspend fun update(kategori: Kategori) {
        kategoriDao.update(kategori)
    }

    suspend fun delete(kategori: Kategori) {
        kategoriDao.delete(kategori)
    }
}
