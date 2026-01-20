package com.example.manajemenkeuanganku.ui.anggaran

import android.app.AlertDialog
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.manajemenkeuanganku.data.dao.AnggaranWithKategori
import com.example.manajemenkeuanganku.databinding.ItemAnggaranBinding
import com.example.manajemenkeuanganku.utils.FormatterUang

class AnggaranAdapter(
    private val onEdit: (AnggaranWithKategori) -> Unit,
    private val onDelete: (AnggaranWithKategori) -> Unit
) : ListAdapter<AnggaranWithKategori, AnggaranAdapter.AnggaranViewHolder>(AnggaranComparator()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AnggaranViewHolder {
        val binding = ItemAnggaranBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return AnggaranViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AnggaranViewHolder, position: Int) {
        val data = getItem(position)
        holder.bind(data, onEdit, onDelete)
    }

    class AnggaranViewHolder(val binding: ItemAnggaranBinding) : RecyclerView.ViewHolder(binding.root) {

        fun bind(data: AnggaranWithKategori, onEdit: (AnggaranWithKategori) -> Unit, onDelete: (AnggaranWithKategori) -> Unit) {
            binding.tvAnggaranNama.text = data.kategoriNama
            binding.tvAnggaranJumlah.text = "Anggaran: ${FormatterUang.formatUang(data.jumlah)}"
            binding.tvAnggaranPeriode.text = "Periode: ${data.periode}"

            // Logika untuk menampilkan atau menyembunyikan keterangan
            if (data.keterangan.isNotBlank()) {
                binding.tvAnggaranKeterangan.text = "Catatan: ${data.keterangan}"
                binding.tvAnggaranKeterangan.visibility = View.VISIBLE
            } else {
                binding.tvAnggaranKeterangan.visibility = View.GONE
            }

            binding.root.setOnLongClickListener {
                showOptionsDialog(it.context, data, onEdit, onDelete)
                true
            }
        }

        private fun showOptionsDialog(
            context: android.content.Context,
            anggaran: AnggaranWithKategori,
            onEdit: (AnggaranWithKategori) -> Unit,
            onDelete: (AnggaranWithKategori) -> Unit
        ) {
            val options = arrayOf("Edit", "Hapus")
            val builder = AlertDialog.Builder(context)

            builder.setTitle("Pilih Aksi")
                .setItems(options) { dialog, which ->
                    when (which) {
                        0 -> onEdit(anggaran)
                        1 -> onDelete(anggaran)
                    }
                    dialog.dismiss()
                }
                .show()
        }
    }

    class AnggaranComparator : DiffUtil.ItemCallback<AnggaranWithKategori>() {
        override fun areItemsTheSame(oldItem: AnggaranWithKategori, newItem: AnggaranWithKategori): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: AnggaranWithKategori, newItem: AnggaranWithKategori): Boolean {
            return oldItem == newItem
        }
    }
}