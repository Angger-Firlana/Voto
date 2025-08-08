package com.gerr.voto.Cart

import android.graphics.Bitmap
import android.widget.CheckBox
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.gerr.voto.ViewModell.VotoViewModel
import com.gerr.voto.component.checkAllProductsFromSeller
import com.gerr.voto.component.toRupiah
import com.gerr.voto.data.Cart
import com.gerr.voto.data.Util

@Composable
fun CartScreen(navController: NavController) {
    val viewModel: VotoViewModel = viewModel()
    val groupedCart = Util.cart.groupBy { it.sellerShop }
    var totalPrice by remember {
        mutableStateOf(0)
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState())
        ) {
            // Back Button
            Text(
                text = "Back",
                fontSize = 15.sp,
                fontWeight = FontWeight.Light,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 15.dp)
            )

            // Cart Title
            Text(
                text = "Cart",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth()
            )

            // Grouped by Seller
            groupedCart.forEach { (sellerShop, cartItems) ->
                // Seller checkbox
                var sellerChecked by remember { mutableStateOf(cartItems.all { it.isChecked }) }

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(top = 8.dp)
                ) {
                    Checkbox(
                        checked = sellerChecked,
                        onCheckedChange = { isChecked ->
                            sellerChecked = isChecked
                            cartItems.forEach { it.isChecked = isChecked }
                        }
                    )
                    Text(
                        sellerShop,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                }



                // Individual Cart Items
                cartItems.filter { it.qty > 0 }.forEach { cart ->
                    var imageBitmap by remember { mutableStateOf<Bitmap?>(null) }
                    LaunchedEffect(cart.photo) {
                        viewModel.getImage(cart.photo) {
                            imageBitmap = it
                        }
                    }

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.padding(vertical = 2.dp, horizontal = 4.dp)
                    ) {
                        Checkbox(
                            checked = cart.isChecked,
                            onCheckedChange = { isChecked ->
                                cart.isChecked = isChecked
                                sellerChecked = cartItems.all{it.isChecked}
                            },
                            modifier = Modifier.weight(1f)
                        )
                        imageBitmap?.let {
                            Image(
                                bitmap = it.asImageBitmap(),
                                contentDescription = null,
                                modifier = Modifier.weight(2f)
                            )
                        }
                        Column(
                            modifier = Modifier
                                .weight(3f)
                                .padding(start = 8.dp)
                        ) {
                            Text(
                                text = cart.name,
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp
                            )
                            Row(
                                modifier = Modifier.padding(vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Button(
                                    onClick = {
                                        viewModel.decreaseQtyCart(cart.cameraId)
                                    },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(text = "-")
                                }
                                Text(
                                    text = cart.qty.toString(),
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.weight(1f)
                                )
                                Button(
                                    onClick = {
                                        viewModel.plusQtyCart(cart.cameraId)
                                    },
                                    modifier = Modifier.weight(1f)
                                ) {
                                    Text(text = "+")
                                }
                            }
                        }
                    }
                    Text(
                        text = cart.subTotal().toRupiah(),
                        fontSize = 20.sp,
                        textAlign = TextAlign.End,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.fillMaxWidth()
                    )
                }


            }

            val cartChecked = Util.cart.filter { it.isChecked }
            totalPrice = cartChecked.sumOf { it.subTotal() }

            Text(
                text = "Total : ${totalPrice.toRupiah()}",
                fontSize = 25.sp,
                textAlign = TextAlign.End,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth().padding(top = 20.dp)
            )
            Button(
                onClick = {
                    navController.navigate("checkout/$totalPrice")
                },
                modifier = Modifier.fillMaxWidth().height(58.dp).padding(6.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = Color.Black
                ),
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("Checkout")
            }
        }
    }
}
