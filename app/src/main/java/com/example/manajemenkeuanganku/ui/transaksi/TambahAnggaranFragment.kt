package com.example.manajemenkeuanganku.ui.transaksi // PERBAIKAN: Package seharusnya 'anggaran'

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
import com.example.manajemenkeuanganku.data.entity.Anggaran
import com.example.manajemenkeuanganku.data.entity.Kategori
import com.example.manajemenkeuanganku.databinding.FragmentTambahAnggaranBinding
import com.example.manajemenkeuanganku.viewmodel.AnggaranViewModel
import com.example.manajemenkeuanganku.viewmodel.TransaksiViewModel
import kotlinx.coroutines.launch
import java.util.*

class TambahAnggaranFragment : Fragment() {

    private var _binding: FragmentTambahAnggaranBinding? = null
    private val binding get() = _binding!!

    private val transaksiViewModel: TransaksiViewModel by viewModels()
    private val anggaranViewModel: AnggaranViewModel by viewModels()

    private var anggaranId: Int? = null
    private lateinit var kategoriAdapter: ArrayAdapter<Kategori>

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTambahAnggaranBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupSpinner()
        checkEditMode()
        binding.btnSimpan.setOnClickListener { simpanAtauUpdateAnggaran() }
    }

    private fun setupSpinner() {
        kategoriAdapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, mutableListOf())
        binding.spinnerKategori.adapter = kategoriAdapter
        loadKategori("PENGELUARAN")
    }

    private fun loadKategori(tipe: String) {
        viewLifecycleOwner.lifecycleScope.launch {
            transaksiViewModel.getKategoriByTipe(tipe).collect { kategoriList ->
                kategoriAdapter.clear()
                kategoriAdapter.addAll(kategoriList)
                kategoriAdapter.notifyDataSetChanged()
            }
        }
    }

    private fun checkEditMode() {
        anggaranId = arguments?.getInt("ANGGARAN_ID")
        if (anggaranId != null) {
            binding.btnSimpan.text = "Update Anggaran"
            viewLifecycleOwner.lifecycleScope.launch {
                anggaranViewModel.getAnggaranById(anggaranId!!)?.let { anggaran ->
                    binding.etJumlah.setText(anggaran.jumlah.toString())
                    binding.etPeriode.setText(anggaran.periode)
                    binding.etKeterangan.setText(anggaran.keterangan)

                    // PERBAIKAN: Gunakan loop untuk mencari posisi kategori
                    var positionToSelect = -1
                    for (i in 0 until kategoriAdapter.count) {
                        val kategori = kategoriAdapter.getItem(i)
                        if (kategori?.id == anggaran.kategoriId) {
                            positionToSelect = i
                            break
                        }
                    }

                    if (positionToSelect != -1) {
                        binding.spinnerKategori.setSelection(positionToSelect)
                    }
                }
            }
        }
    }

    private fun simpanAtauUpdateAnggaran() {
        val jumlahText = binding.etJumlah.text.toString().trim()
        val periode = binding.etPeriode.text.toString().trim()
        val keterangan = binding.etKeterangan.text.toString().trim()

        if (jumlahText.isEmpty() || periode.isEmpty()) {
            Toast.makeText(requireContext(), "Jumlah dan periode tidak boleh kosong", Toast.LENGTH_SHORT).show()
            return
        }

        val jumlah = jumlahText.toLongOrNull()
        if (jumlah == null || jumlah <= 0) {
            Toast.makeText(requireContext(), "Jumlah tidak valid", Toast.LENGTH_SHORT).show()
            return
        }

        val selectedKategori = binding.spinnerKategori.selectedItem as? Kategori
        if (selectedKategori == null) {
            Toast.makeText(requireContext(), "Pilih kategori terlebih dahulu", Toast.LENGTH_SHORT).show()
            return
        }

        if (anggaranId != null) {
            val updatedAnggaran = Anggaran(
                id = anggaranId!!,
                kategoriId = selectedKategori.id,
                jumlah = jumlah,
                periode = periode,
                keterangan = keterangan
            )
            anggaranViewModel.update(updatedAnggaran)
            Toast.makeText(requireContext(), "Anggaran berhasil diupdate", Toast.LENGTH_SHORT).show()
        } else {
            val newAnggaran = Anggaran(
                kategoriId = selectedKategori.id,
                jumlah = jumlah,
                periode = periode,
                keterangan = keterangan
            )
            anggaranViewModel.tambah(newAnggaran)
            Toast.makeText(requireContext(), "Anggaran berhasil disimpan", Toast.LENGTH_SHORT).show()
        }
        parentFragmentManager.popBackStack()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}