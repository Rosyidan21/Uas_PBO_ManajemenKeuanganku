package com.example.manajemenkeuanganku.ui.transaksi

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.example.manajemenkeuanganku.R
import com.example.manajemenkeuanganku.data.entity.Kategori // <-- PASTIKAN IMPORT INI ADA
import com.example.manajemenkeuanganku.data.entity.Transaksi
import com.example.manajemenkeuanganku.databinding.FragmentTambahTransaksiBinding
import com.example.manajemenkeuanganku.viewmodel.TransaksiViewModel
import kotlinx.coroutines.flow.collect // <-- PASTIKAN IMPORT INI ADA
import kotlinx.coroutines.launch
import java.util.Date

class TambahTransaksiFragment : Fragment() {

    private var _binding: FragmentTambahTransaksiBinding? = null
    private val binding get() = _binding!!
    private val viewModel: TransaksiViewModel by viewModels()

    private var transactionId: Int? = null
    private lateinit var kategoriAdapter: ArrayAdapter<Kategori>

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTambahTransaksiBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupSpinners()
        checkEditMode()
        binding.btnSimpan.setOnClickListener { simpanAtauUpdateTransaksi() }
    }

    private fun setupSpinners() {
        val tipeTransaksi = arrayOf("PENGELUARAN", "PEMASUKAN")
        val tipeAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, tipeTransaksi)
        binding.spinnerTipe.adapter = tipeAdapter

        kategoriAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, mutableListOf())
        binding.spinnerKategori.adapter = kategoriAdapter

        binding.spinnerTipe.onItemSelectedListener = object : android.widget.AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: android.widget.AdapterView<*>?, view: View?, position: Int, id: Long) {
                val selectedTipe = parent?.getItemAtPosition(position).toString()
                loadKategori(selectedTipe)
            }
            override fun onNothingSelected(parent: android.widget.AdapterView<*>?) {}
        }

        loadKategori("PENGELUARAN")
    }

    private fun loadKategori(tipe: String) {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.getKategoriByTipe(tipe).collect { kategoriList ->
                kategoriAdapter.clear()
                kategoriAdapter.addAll(kategoriList)
                kategoriAdapter.notifyDataSetChanged()
            }
        }
    }

    private fun checkEditMode() {
        transactionId = arguments?.getInt("TRANSACTION_ID")
        if (transactionId != null) {
            binding.btnSimpan.text = "Update Transaksi"
            lifecycleScope.launch {
                val transaction = viewModel.getTransactionById(transactionId!!)
                transaction?.let {
                    binding.etJumlah.setText(it.jumlah.toString())
                    binding.etKeterangan.setText(it.keterangan)

                    val tipeArray = arrayOf("PENGELUARAN", "PEMASUKAN")
                    val tipePosition = tipeArray.indexOf(it.tipe)
                    binding.spinnerTipe.setSelection(tipePosition)
                    // Untuk mode edit, kita biarkan user memilih kategori lagi untuk kesederhanaan
                }
            }
        }
    }

    private fun simpanAtauUpdateTransaksi() {
        val jumlahText = binding.etJumlah.text.toString().trim()
        val keterangan = binding.etKeterangan.text.toString().trim()

        if (jumlahText.isEmpty()) {
            Toast.makeText(requireContext(), "Jumlah tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        val jumlah = jumlahText.toLongOrNull()
        if (jumlah == null || jumlah <= 0) {
            Toast.makeText(requireContext(), "Jumlah tidak valid", Toast.LENGTH_SHORT).show()
            return
        }

        val selectedTipe = binding.spinnerTipe.selectedItem.toString()
        val selectedKategori = binding.spinnerKategori.selectedItem as? Kategori

        if (selectedKategori == null) {
            Toast.makeText(requireContext(), "Pilih kategori terlebih dahulu", Toast.LENGTH_SHORT).show()
            return
        }

        if (transactionId != null) {
            val updatedTransaksi = Transaksi(
                id = transactionId!!, userId = 1, dompetId = 1,
                kategoriId = selectedKategori.id,
                jumlah = jumlah, tipe = selectedTipe,
                keterangan = keterangan, tanggal = Date()
            )
            viewModel.update(updatedTransaksi)
            Toast.makeText(requireContext(), "Transaksi berhasil diupdate", Toast.LENGTH_SHORT).show()
        } else {
            val newTransaksi = Transaksi(
                userId = 1, dompetId = 1,
                kategoriId = selectedKategori.id,
                jumlah = jumlah, tipe = selectedTipe,
                keterangan = keterangan, tanggal = Date()
            )
            viewModel.tambah(newTransaksi)
            Toast.makeText(requireContext(), "Transaksi berhasil disimpan", Toast.LENGTH_SHORT).show()
        }
        parentFragmentManager.popBackStack()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}