package com.example.manajemenkeuanganku.ui.transaksi

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.example.manajemenkeuanganku.R
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.manajemenkeuanganku.databinding.FragmentTransaksiBinding
import com.example.manajemenkeuanganku.viewmodel.TransaksiViewModel

class TransaksiFragment : Fragment() {

    private var _binding: FragmentTransaksiBinding? = null
    private val binding get() = _binding!!

    private val viewModel: TransaksiViewModel by viewModels()
    private lateinit var transaksiAdapter: TransaksiAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTransaksiBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        observeData()
    }

    private fun setupRecyclerView() {
        // PERBAIKAN: Berikan dua lambda (onEdit dan onDelete) ke adapter
        transaksiAdapter = TransaksiAdapter(
            onEdit = { transaksi ->
                navigateToEdit(transaksi.id)
            },
            onDelete = { transaksi ->
                // Panggil fungsi hapus di ViewModel
                viewModel.hapus(transaksi)
                Toast.makeText(requireContext(), "Transaksi dihapus", Toast.LENGTH_SHORT).show()
            }
        )

        binding.rvTransaksi.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = transaksiAdapter
        }
    }

    private fun navigateToEdit(transactionId: Int) {
        val bundle = Bundle()
        bundle.putInt("TRANSACTION_ID", transactionId)

        val fragment = TambahTransaksiFragment()
        fragment.arguments = bundle

        parentFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .addToBackStack(null)
            .commit()
    }

    private fun observeData() {
        viewModel.semuaTransaksi.observe(viewLifecycleOwner) { data ->
            transaksiAdapter.submitList(data)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}