package com.example.manajemenkeuanganku.utils

import java.text.NumberFormat
import java.util.Locale

object FormatterUang {
    fun formatUang(amount: Long): String {
        val localeID = Locale("in", "ID")
        val formatRupiah = NumberFormat.getCurrencyInstance(localeID)
        return formatRupiah.format(amount).replace("Rp", "Rp ").replace(",00", "")
    }
}