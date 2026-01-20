package com.example.manajemenkeuanganku.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.manajemenkeuanganku.data.entity.Anggaran
import kotlinx.coroutines.flow.Flow

@Dao
interface AnggaranDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(anggaran: Anggaran)

    @Update
    suspend fun update(anggaran: Anggaran)

    @Delete
    suspend fun delete(anggaran: Anggaran)

    @Query("DELETE FROM anggaran WHERE id = :id")
    suspend fun deleteById(id: Int)

    // PERBAIKAN: Tambahkan 'a.keterangan' di query
    @Query(
        "SELECT a.id, a.kategoriId, a.jumlah, a.periode, a.keterangan, k.nama as kategoriNama " +
                "FROM anggaran a " +
                "INNER JOIN kategori k ON a.kategoriId = k.id " +
                "ORDER BY k.nama ASC"
    )
    fun getAllAnggaranWithKategori(): Flow<List<AnggaranWithKategori>>

    // TAMBAHKAN: Query untuk menghitung total anggaran
    @Query("SELECT SUM(jumlah) FROM anggaran")
    suspend fun getTotalAnggaran(): Long?

    @Query("SELECT * FROM anggaran WHERE id = :id")
    suspend fun getAnggaranById(id: Int): Anggaran?
}

// PERBAIKAN: Tambahkan 'keterangan' di data class
data class AnggaranWithKategori(
    val id: Int,
    val kategoriId: Int,
    val jumlah: Long,
    val periode: String,
    val keterangan: String, // <-- TAMBAHKAN INI
    val kategoriNama: String
)