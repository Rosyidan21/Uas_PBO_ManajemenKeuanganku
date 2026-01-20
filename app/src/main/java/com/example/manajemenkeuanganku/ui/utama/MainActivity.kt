package com.example.manajemenkeuanganku.ui.utama

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.manajemenkeuanganku.ui.transaksi.TambahAnggaranFragment
import com.example.manajemenkeuanganku.R
import com.example.manajemenkeuanganku.ui.anggaran.AnggaranFragment
import com.example.manajemenkeuanganku.ui.autentikasi.LoginActivity
import com.example.manajemenkeuanganku.ui.ringkasan.RingkasanFragment
import com.example.manajemenkeuanganku.ui.transaksi.TambahTransaksiFragment
import com.example.manajemenkeuanganku.ui.transaksi.TransaksiFragment
import com.example.manajemenkeuanganku.viewmodel.TransaksiViewModel
import com.example.manajemenkeuanganku.utils.FormatterUang
import com.google.android.material.floatingactionbutton.FloatingActionButton
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var tvTotalBalance: TextView
    private lateinit var fabTambah: FloatingActionButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // ===== INIT VIEWS =====
        val btnTransaksi: Button = findViewById(R.id.btnTransaksi)
        val btnRingkasan: Button = findViewById(R.id.btnRingkasan)
        val btnAnggaran: Button = findViewById(R.id.btnAnggaran)
        val btnLogout: Button = findViewById(R.id.btnLogout)
        tvTotalBalance = findViewById(R.id.tvTotalBalance)
        fabTambah = findViewById(R.id.fabTambah)

        val transaksiViewModel = ViewModelProvider(this)[TransaksiViewModel::class.java]

        if (savedInstanceState == null) {
            openFragment(TransaksiFragment())
        }

        // ... (kode onClick listener sama seperti sebelumnya) ...
        btnTransaksi.setOnClickListener { openFragment(TransaksiFragment()) }
        btnRingkasan.setOnClickListener { openFragment(RingkasanFragment()) }
        btnAnggaran.setOnClickListener { openFragment(AnggaranFragment()) }
        btnLogout.setOnClickListener { startActivity(Intent(this, LoginActivity::class.java)); finish() }
        fabTambah.setOnClickListener { openFragment(TambahTransaksiFragment()) }

        supportFragmentManager.addOnBackStackChangedListener {
            updateFabVisibility()
        }

        updateFabVisibility() // Panggil di awal
        loadBalance(transaksiViewModel)
    }

    private fun openFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .addToBackStack(null)
            .commit()
    }

    private fun updateFabVisibility() {
        val fragment = supportFragmentManager.findFragmentById(R.id.fragmentContainer)
        fabTambah.visibility = if (fragment is TransaksiFragment || fragment is AnggaranFragment) {
            View.VISIBLE
        } else {
            View.GONE
        }
    }

    private fun loadBalance(viewModel: TransaksiViewModel) {
        // ... (kode loadBalance sama seperti sebelumnya) ...
        CoroutineScope(Dispatchers.IO).launch {
            val totalPemasukan = viewModel.getTotalPemasukan() ?: 0
            val totalPengeluaran = viewModel.getTotalPengeluaran() ?: 0
            val balance = totalPemasukan - totalPengeluaran
            withContext(Dispatchers.Main) {
                tvTotalBalance.text = "${FormatterUang.formatUang(balance)}"
            }
        }

        // ===== FAB ACTION =====
        fabTambah.setOnClickListener {
            // Cek fragment mana yang sedang aktif
            val currentFragment = supportFragmentManager.findFragmentById(R.id.fragmentContainer)

            if (currentFragment is AnggaranFragment) {
                // Jika di halaman Anggaran, buka TambahAnggaranFragment
                openFragment(TambahAnggaranFragment())
            } else {
                // Default, buka TambahTransaksiFragment
                openFragment(TambahTransaksiFragment())
            }
        }
    }
}