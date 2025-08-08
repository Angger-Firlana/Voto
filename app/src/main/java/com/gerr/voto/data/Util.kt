package com.gerr.voto.data

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf

object Util {
    val token = mutableStateOf("")
    val user = mutableStateOf<User?>(null)
    var cart = mutableStateListOf<Cart>(

    )
}