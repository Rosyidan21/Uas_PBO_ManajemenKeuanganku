package com.example.manajemenkeuanganku.ui.dompet

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.manajemenkeuanganku.R

class DompetFragment : Fragment() {

    private lateinit var viewModel: DompetViewModel
    private lateinit var adapter: DompetAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        val view = inflater.inflate(R.layout.fragment_dompet, container, false)

        val rvDompet = view.findViewById<RecyclerView>(R.id.rvDompet)
        val tvTotalSaldo = view.findViewById<TextView>(R.id.tvTotalSaldo)

        adapter = DompetAdapter(emptyList())

        rvDompet.layoutManager = LinearLayoutManager(requireContext())
        rvDompet.adapter = adapter

        viewModel = ViewModelProvider(this)[DompetViewModel::class.java]

        viewModel.semuaDompet.observe(viewLifecycleOwner) { list ->
            adapter = DompetAdapter(list)
            rvDompet.adapter = adapter

            val totalSaldo = list.sumOf { it.saldo }
            tvTotalSaldo.text = "Total Saldo: $totalSaldo"
        }

        return view
    }
}
