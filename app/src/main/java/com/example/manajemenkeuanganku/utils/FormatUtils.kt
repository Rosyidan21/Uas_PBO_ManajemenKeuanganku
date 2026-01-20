package com.example.manajemenkeuanganku.utils

import java.text.NumberFormat
import java.util.Locale

fun rupiah(nominal: Long): String {
    val localeID = Locale("in", "ID")
    val format = NumberFormat.getCurrencyInstance(localeID)
    return format.format(nominal)
}
