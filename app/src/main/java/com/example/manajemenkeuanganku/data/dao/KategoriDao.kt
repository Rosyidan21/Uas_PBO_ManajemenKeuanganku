package com.example.manajemenkeuanganku.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.manajemenkeuanganku.data.entity.Kategori
import kotlinx.coroutines.flow.Flow

@Dao
interface KategoriDao {

    // =================== CREATE ===================
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(kategori: Kategori)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(kategori: List<Kategori>)

    // =================== UPDATE ===================
    @Update
    suspend fun update(kategori: Kategori)

    // =================== DELETE ===================
    @Delete
    suspend fun delete(kategori: Kategori)

    @Query("DELETE FROM kategori WHERE id = :id")
    suspend fun deleteById(id: Int)

    // =================== READ ===================
    @Query("SELECT * FROM kategori ORDER BY nama ASC")
    fun getSemuaKategori(): Flow<List<Kategori>>

    @Query("SELECT * FROM kategori WHERE tipe = :tipe")
    fun getKategoriByTipe(tipe: String): Flow<List<Kategori>>

    @Query("SELECT * FROM kategori WHERE id = :id")
    suspend fun getKategoriById(id: Int): Kategori?
}
