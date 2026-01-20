package com.example.manajemenkeuanganku.ui.anggaran

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import com.example.manajemenkeuanganku.R
import com.example.manajemenkeuanganku.ui.transaksi.TambahAnggaranFragment
import com.example.manajemenkeuanganku.data.dao.AnggaranWithKategori
import com.example.manajemenkeuanganku.databinding.FragmentAnggaranBinding
import com.example.manajemenkeuanganku.utils.FormatterUang
import com.example.manajemenkeuanganku.viewmodel.AnggaranViewModel
import kotlinx.coroutines.launch

class AnggaranFragment : Fragment() {

    private var _binding: FragmentAnggaranBinding? = null
    private val binding get() = _binding!!

    private val viewModel: AnggaranViewModel by viewModels()
    private lateinit var anggaranAdapter: AnggaranAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAnggaranBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        observeData()
    }

    private fun setupRecyclerView() {
        anggaranAdapter = AnggaranAdapter(
            onEdit = { anggaran ->
                navigateToEdit(anggaran.id)
            },
            onDelete = { anggaran ->
                viewModel.hapusById(anggaran.id)
                Toast.makeText(requireContext(), "Anggaran dihapus", Toast.LENGTH_SHORT).show()
            }
        )

        binding.rvAnggaran.apply {
            layoutManager = androidx.recyclerview.widget.LinearLayoutManager(requireContext())
            adapter = anggaranAdapter
        }
    }

    private fun navigateToEdit(anggaranId: Int) {
        val bundle = Bundle()
        bundle.putInt("ANGGARAN_ID", anggaranId)

        val fragment = TambahAnggaranFragment()
        fragment.arguments = bundle

        parentFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .addToBackStack(null)
            .commit()
    }

    private fun observeData() {
        // Observasi daftar anggaran
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.semuaAnggaran.collect { data ->
                if (data.isEmpty()) {
                    binding.rvAnggaran.visibility = View.GONE
                    binding.tvEmptyAnggaran.visibility = View.VISIBLE
                } else {
                    binding.rvAnggaran.visibility = View.VISIBLE
                    binding.tvEmptyAnggaran.visibility = View.GONE
                    anggaranAdapter.submitList(data)
                }
            }
        }

        // Observasi total anggaran
        viewModel.totalAnggaran.observe(viewLifecycleOwner) { total ->
            binding.tvTotalAnggaran.text = "${FormatterUang.formatUang(total)}"
        }

        // Panggil sekali saat pertama kali dimuat untuk menghitung total awal
        viewModel.calculateTotalAnggaran()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}