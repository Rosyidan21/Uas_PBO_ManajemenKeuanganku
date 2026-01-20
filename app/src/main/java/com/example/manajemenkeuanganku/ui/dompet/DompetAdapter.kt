package com.example.manajemenkeuanganku.ui.dompet

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.manajemenkeuanganku.R
import com.example.manajemenkeuanganku.data.entity.Dompet
import java.text.NumberFormat
import java.util.Locale

class DompetAdapter(
    private val listDompet: List<Dompet>
) : RecyclerView.Adapter<DompetAdapter.DompetViewHolder>() {

    inner class DompetViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNamaDompet: TextView = itemView.findViewById(R.id.tvNamaDompet)
        val tvSaldo: TextView = itemView.findViewById(R.id.tvSaldo)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): DompetViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_dompet, parent, false)
        return DompetViewHolder(view)
    }

    override fun onBindViewHolder(holder: DompetViewHolder, position: Int) {
        val dompet = listDompet[position]

        holder.tvNamaDompet.text = dompet.namaDompet
        holder.tvSaldo.text = formatRupiah(dompet.saldo)
    }

    override fun getItemCount(): Int = listDompet.size

    private fun formatRupiah(nominal: Double): String {
        val localeID = Locale("in", "ID")
        val format = NumberFormat.getCurrencyInstance(localeID)
        return format.format(nominal)
    }
}
