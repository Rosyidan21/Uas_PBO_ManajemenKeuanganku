package com.example.manajemenkeuanganku.ui.ringkasan

import android.graphics.Color
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.example.manajemenkeuanganku.R
import com.example.manajemenkeuanganku.data.entity.CategoryTotal // <-- PASTIKAN IMPORT INI ADA
import com.example.manajemenkeuanganku.databinding.FragmentRingkasanBinding
import com.example.manajemenkeuanganku.utils.FormatterUang
import com.example.manajemenkeuanganku.viewmodel.RingkasanViewModel
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.formatter.PercentFormatter
import java.util.*

class RingkasanFragment : Fragment() {

    private var _binding: FragmentRingkasanBinding? = null
    private val binding get() = _binding!!

    private val viewModel: RingkasanViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRingkasanBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupSpinner()
        observeViewModel()
    }

    private fun setupSpinner() {
        val filterOptions = arrayOf("Bulan Ini", "Bulan Kemarin", "3 Bulan Terakhir", "Semua")
        val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_spinner_dropdown_item, filterOptions)
        binding.spinnerFilter.adapter = adapter

        binding.spinnerFilter.onItemSelectedListener = object : android.widget.AdapterView.OnItemSelectedListener {
            override fun onItemSelected(parent: android.widget.AdapterView<*>?, view: View?, position: Int, id: Long) {
                loadDataForFilter(position)
            }
            override fun onNothingSelected(parent: android.widget.AdapterView<*>?) {}
        }

        loadDataForFilter(3)
    }

    private fun loadDataForFilter(position: Int) {
        val calendar = Calendar.getInstance()
        val (startDate, endDate) = when (position) {
            0 -> { // Bulan Ini
                calendar.set(Calendar.DAY_OF_MONTH, 1)
                Pair(calendar.timeInMillis, System.currentTimeMillis())
            }
            1 -> { // Bulan Kemarin
                calendar.add(Calendar.MONTH, -1)
                calendar.set(Calendar.DAY_OF_MONTH, 1)
                val startLastMonth = calendar.timeInMillis
                calendar.add(Calendar.MONTH, 1)
                calendar.set(Calendar.DAY_OF_MONTH, 1)
                calendar.add(Calendar.MILLISECOND, -1)
                Pair(startLastMonth, calendar.timeInMillis)
            }
            2 -> { // 3 Bulan Terakhir
                calendar.add(Calendar.MONTH, -3)
                Pair(calendar.timeInMillis, System.currentTimeMillis())
            }
            else -> { // Semua
                Pair(0L, System.currentTimeMillis())
            }
        }
        viewModel.loadRingkasanData(startDate, endDate)
    }

    private fun observeViewModel() {
        viewModel.totalPemasukan.observe(viewLifecycleOwner) {
            binding.tvTotalPemasukan.text = FormatterUang.formatUang(it)
        }

        viewModel.totalPengeluaran.observe(viewLifecycleOwner) {
            binding.tvTotalPengeluaran.text = FormatterUang.formatUang(it)
        }

        viewModel.categoryExpenses.observe(viewLifecycleOwner) { expenses ->
            setupPieChart(expenses)
        }
    }

    private fun setupPieChart(data: List<CategoryTotal>) { // Sekarang CategoryTotal dikenali
        if (data.isEmpty()) {
            binding.pieChart.clear()
            return
        }

        val pieEntries = data.map {
            // Sekarang 'it' dikenali sebagai CategoryTotal, dan propertinya bisa diakses
            PieEntry(it.totalJumlah.toFloat(), it.kategoriNama)
        }

        val pieDataSet = PieDataSet(pieEntries, "Kategori Pengeluaran").apply {
            colors = listOf(
                Color.rgb(255, 102, 0), Color.rgb(255, 153, 0), Color.rgb(255, 204, 0),
                Color.rgb(178, 255, 102), Color.rgb(102, 178, 255), Color.rgb(255, 102, 178),
                Color.rgb(102, 255, 178)
            )
            valueTextColor = Color.BLACK
            valueTextSize = 12f
        }

        val pieData = PieData(pieDataSet).apply {
            setDrawValues(true)
            setValueFormatter(PercentFormatter(binding.pieChart))
        }

        binding.pieChart.apply {
            this.data = pieData
            description.isEnabled = false
            isDrawHoleEnabled = true
            setUsePercentValues(true)
            legend.isEnabled = true
            legend.textColor = Color.BLACK
            centerText = "Pengeluaran"
            setCenterTextSize(16f)
            invalidate()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}