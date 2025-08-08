package com.gerr.voto.component

import java.text.NumberFormat
import java.util.Locale

fun Int.toRupiah(): String{
    val formatter = NumberFormat.getCurrencyInstance(Locale("in", "ID"))
    return formatter.format(this)
}