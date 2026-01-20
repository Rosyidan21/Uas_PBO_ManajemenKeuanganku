package com.example.manajemenkeuanganku.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.manajemenkeuanganku.data.entity.Dompet

@Dao
interface DompetDao {

    @Query("SELECT * FROM dompet WHERE userId = :userId")
    fun getDompetByUser (userId: Int): LiveData<List<Dompet>>

    @Insert
    suspend fun insert(dompet: Dompet)

    @Delete
    suspend fun delete(dompet: Dompet)

    @Update
    suspend fun update(dompet: Dompet)
}
