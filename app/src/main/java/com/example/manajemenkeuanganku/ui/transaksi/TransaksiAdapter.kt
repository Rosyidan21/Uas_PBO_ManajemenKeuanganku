package com.example.manajemenkeuanganku.ui.transaksi

import android.app.AlertDialog
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.manajemenkeuanganku.data.entity.Transaksi
import com.example.manajemenkeuanganku.databinding.ItemTransaksiBinding
import com.example.manajemenkeuanganku.utils.FormatterUang
import java.text.SimpleDateFormat
import java.util.Locale

class TransaksiAdapter(
    private val onEdit: (Transaksi) -> Unit, // Lambda untuk aksi edit
    private val onDelete: (Transaksi) -> Unit  // Lambda untuk aksi hapus
) : ListAdapter<Transaksi, TransaksiAdapter.ViewHolder>(TransaksiComparator()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemTransaksiBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val data = getItem(position)
        holder.bind(data, onEdit, onDelete)
    }

    class ViewHolder(val binding: ItemTransaksiBinding) : RecyclerView.ViewHolder(binding.root) {

        fun bind(data: Transaksi, onEdit: (Transaksi) -> Unit, onDelete: (Transaksi) -> Unit) {
            binding.tvKeterangan.text = data.keterangan
            binding.tvTipe.text = data.tipe
            binding.tvJumlah.text = "${FormatterUang.formatUang(data.jumlah)}"

            val formatter = SimpleDateFormat("dd MMM yyyy", Locale("id", "ID"))
            binding.tvTanggal.text = formatter.format(data.tanggal)

            // LONG CLICK = TAMPILKAN DIALOG PILIHAN
            binding.root.setOnLongClickListener {
                showOptionsDialog(it.context, data, onEdit, onDelete)
                true
            }
        }

        private fun showOptionsDialog(
            context: android.content.Context,
            transaksi: Transaksi,
            onEdit: (Transaksi) -> Unit,
            onDelete: (Transaksi) -> Unit
        ) {
            val options = arrayOf("Edit", "Hapus")
            val builder = AlertDialog.Builder(context)

            builder.setTitle("Pilih Aksi")
                .setItems(options) { dialog, which ->
                    when (which) {
                        0 -> onEdit(transaksi)   // Pilihan pertama ("Edit")
                        1 -> onDelete(transaksi) // Pilihan kedua ("Hapus")
                    }
                    dialog.dismiss()
                }
                .show()
        }
    }

    class TransaksiComparator : DiffUtil.ItemCallback<Transaksi>() {
        override fun areItemsTheSame(oldItem: Transaksi, newItem: Transaksi): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Transaksi, newItem: Transaksi): Boolean {
            return oldItem == newItem
        }
    }
}