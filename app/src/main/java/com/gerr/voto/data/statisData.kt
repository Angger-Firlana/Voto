package com.gerr.voto.data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue

class User(
    val name: String,
    val username: String,
    val email: String,
    val phoneNumber: String,
    val address: String,
    val votoken: Int
)

data class Cart(
    val cameraId: Int,
    val name: String,

    val price: Int,
    val photo: String,
    val sellerShop: String,

) {
    var isChecked by mutableStateOf(false)
    var qty by mutableStateOf(1)
    // Fungsi untuk menghitung subtotal
    fun subTotal(): Int {
        return qty * price
    }
}
