package com.example.manajemenkeuanganku.data.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.example.manajemenkeuanganku.data.entity.CategoryTotal
import com.example.manajemenkeuanganku.data.entity.Transaksi

@Dao
interface TransaksiDao {

    // =================== READ ===================
    @Query("SELECT * FROM transaksi ORDER BY tanggal DESC")
    fun getAllTransaksi(): LiveData<List<Transaksi>>

    // DIBUTUHKAN UNTUK FITUR EDIT
    @Query("SELECT * FROM transaksi WHERE id = :id")
    suspend fun getTransactionById(id: Int): Transaksi?

    // =================== CREATE ===================
    @Insert
    suspend fun insert(transaksi: Transaksi)

    // =================== UPDATE ===================
    @Update
    suspend fun update(transaksi: Transaksi)

    // =================== DELETE ===================
    @Delete
    suspend fun delete(transaksi: Transaksi)

    // Alternatif delete, lebih praktis jika cuma punya ID
    @Query("DELETE FROM transaksi WHERE id = :id")
    suspend fun deleteById(id: Int)


    // =================== RINGKASAN TOTAL ===================
    @Query("SELECT SUM(jumlah) FROM transaksi WHERE tipe = 'PEMASUKAN'")
    suspend fun totalPemasukan(): Long?

    @Query("SELECT SUM(jumlah) FROM transaksi WHERE tipe = 'PENGELUARAN'")
    suspend fun totalPengeluaran(): Long?


    // =================== RINGKASAN BERDASARKAN TANGGAL (UNTUK HALAMAN RINGKASAN) ===================
    @Query("SELECT * FROM transaksi WHERE tanggal BETWEEN :startDate AND :endDate ORDER BY tanggal DESC")
    suspend fun getTransactionsByDateRange(startDate: Long, endDate: Long): List<Transaksi>

    @Query("SELECT SUM(jumlah) FROM transaksi WHERE tipe = 'PEMASUKAN' AND tanggal BETWEEN :startDate AND :endDate")
    suspend fun totalPemasukanByDateRange(startDate: Long, endDate: Long): Long?

    @Query("SELECT SUM(jumlah) FROM transaksi WHERE tipe = 'PENGELUARAN' AND tanggal BETWEEN :startDate AND :endDate")
    suspend fun totalPengeluaranByDateRange(startDate: Long, endDate: Long): Long?


    // =================== RINGKASAN BERDASARKAN KATEGORI (UNTUK DIAGRAM LINGKARAN) ===================
    @Query(
        "SELECT k.nama AS kategoriNama, SUM(t.jumlah) AS totalJumlah " +
                "FROM transaksi t " +
                "INNER JOIN kategori k ON t.kategoriId = k.id " +
                "WHERE t.tipe = 'PENGELUARAN' AND t.tanggal BETWEEN :startDate AND :endDate " +
                "GROUP BY kategoriNama"
    )
    suspend fun getExpensesGroupedByCategory(startDate: Long, endDate: Long): List<CategoryTotal>

}