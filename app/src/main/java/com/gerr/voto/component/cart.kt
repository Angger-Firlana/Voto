package com.gerr.voto.component

import com.gerr.voto.data.Cart
import com.gerr.voto.data.Util

fun checkAllProductsFromSeller(sellerShop: String, isChecked: Boolean) {
    Util.cart.forEach { cart ->
        if (cart.sellerShop == sellerShop) {
            cart.isChecked = isChecked
        }
    }
}

fun getGroupedCart(): Map<String, List<Cart>> {
    return Util.cart.groupBy { it.sellerShop }
}

fun getSelectedItems(): List<Cart>{
    return Util.cart.filter {it.isChecked}
}
