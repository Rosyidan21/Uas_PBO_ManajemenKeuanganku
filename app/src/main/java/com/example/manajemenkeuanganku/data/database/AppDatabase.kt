package com.example.manajemenkeuanganku.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.manajemenkeuanganku.data.dao.*
import com.example.manajemenkeuanganku.data.entity.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        User::class,
        Transaksi::class,
        Dompet::class,
        Anggaran::class,
        Kategori::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Konverter::class)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun transaksiDao(): TransaksiDao
    abstract fun dompetDao(): DompetDao
    abstract fun anggaranDao(): AnggaranDao
    abstract fun kategoriDao(): KategoriDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            INSTANCE?.let { return it }

            return synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "manajemen_keuangan.db"
                )
                    .addCallback(DatabaseCallback())
                    .fallbackToDestructiveMigration()
                    .build()

                INSTANCE = instance
                instance
            }
        }

        // PERBAIKAN: PINDAHKAN FUNGSI INI KE DALAM COMPANION OBJECT
        private fun populateDatabase(db: SupportSQLiteDatabase) {
            val kategoriDefault = arrayOf(
                "INSERT INTO kategori (nama, tipe) VALUES ('Makanan & Minuman', 'PENGELUARAN')",
                "INSERT INTO kategori (nama, tipe) VALUES ('Transportasi', 'PENGELUARAN')",
                "INSERT INTO kategori (nama, tipe) VALUES ('Belanja', 'PENGELUARAN')",
                "INSERT INTO kategori (nama, tipe) VALUES ('Hiburan', 'PENGELUARAN')",
                "INSERT INTO kategori (nama, tipe) VALUES ('Tagihan & Utilitas', 'PENGELUARAN')",
                "INSERT INTO kategori (nama, tipe) VALUES ('Bayar Utang', 'PENGELUARAN')",
                "INSERT INTO kategori (nama, tipe) VALUES ('Gaji', 'PEMASUKAN')",
                "INSERT INTO kategori (nama, tipe) VALUES ('Hadiah', 'PEMASUKAN')"
            )

            kategoriDefault.forEach { query ->
                db.execSQL(query)
            }
        }
    }

    // Kelas callback tetap di luar companion object
    private class DatabaseCallback : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            // Sekarang bisa memanggil populateDatabase karena ada di companion object
            CoroutineScope(Dispatchers.IO).launch {
                populateDatabase(db)
            }
        }
    }
}