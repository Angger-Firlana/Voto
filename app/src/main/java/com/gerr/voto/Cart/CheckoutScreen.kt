package com.gerr.voto.Cart

import android.graphics.Bitmap
import android.widget.Toast
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.gerr.voto.ViewModell.VotoViewModel
import com.gerr.voto.component.toRupiah
import com.gerr.voto.data.Util

@Composable
fun Checkout(navController: NavController, totalPrice : Int) {
    val context = LocalContext.current
    val viewModel: VotoViewModel = viewModel()
    val deliveryFee = 30000
    val postState by viewModel.postState.collectAsState()
    var recipientName by remember { mutableStateOf("") }
    var recipientPhoneNumber by remember { mutableStateOf("") }
    var recipientAddress by remember { mutableStateOf("") }
    var isCheckedInformation by remember { mutableStateOf(false) }
    val cartChecked = Util.cart.filter { it.isChecked }

    LaunchedEffect(postState) {
        postState?.let {
            if(it){
                Toast.makeText(context, "Checkout Success", Toast.LENGTH_SHORT).show()
            }else{
                Toast.makeText(context, "Checkout failed please check and try again", Toast.LENGTH_SHORT).show()
            }
        }
    }

    if(isCheckedInformation){
        recipientName = Util.user.value?.name.toString()
        recipientPhoneNumber = Util.user.value?.phoneNumber.toString()
        recipientAddress = Util.user.value?.address.toString()
    }else{
        recipientName = ""
        recipientAddress = ""
        recipientPhoneNumber = ""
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
                    .clickable {
                        navController.popBackStack()
                    }
            )

            Text(
                text = "Checkout",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 20.dp)
            )

            Text(
                text = "Recipient Name:",
                modifier = Modifier.fillMaxWidth()
            )


            OutlinedTextField(
                value = recipientName,
                onValueChange = {
                    recipientName = it
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp)
            )


            Text(
                text = "Recipient Phone Number:",
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = recipientPhoneNumber,
                onValueChange = {
                    recipientPhoneNumber = it
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp)
            )



            Text(
                text = "Recipient Address:",
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = recipientAddress,
                onValueChange = {
                    recipientAddress = it
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp)
            )
            
            Row(modifier = Modifier.padding(bottom = 15.dp)) {
                Checkbox(
                    checked = isCheckedInformation,
                    onCheckedChange = {
                        isCheckedInformation = it
                    }
                )
                Text(text = "Use my information as receipent")
            }

            Row {
                Text(
                    text = "Subtotal :",
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Start
                )
                Text(
                    text = totalPrice.toRupiah(),
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Start
                )
            }
            Row {
                Text(
                    text = "Delivery Fee :",
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Start
                )
                Text(
                    text = deliveryFee.toRupiah(),
                    modifier = Modifier.weight(1f),
                    textAlign = TextAlign.Start
                )
            }
            Canvas(modifier = Modifier
                .fillMaxWidth()
                .height(1.dp)
                .padding(vertical = 8.dp)) {
                drawLine(
                    color = Color.DarkGray,
                    start = Offset(0f, size.height / 2), // Titik mulai di sisi kiri dan tengah vertikal
                    end = Offset(size.width, size.height / 2), // Titik akhir di sisi kanan dan tengah vertikal
                    strokeWidth = 2f,
                    pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 10f), 0f) // Pola garis putus-putus
                )
            }

            Text(
                text = "Total: ${totalPrice.toRupiah()} ",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 20.dp)
            )

            Button(
                onClick = {
                   viewModel.postTransaction(recipientName, recipientPhoneNumber,recipientAddress,totalPrice,cartChecked)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(58.dp)
                    .padding(6.dp),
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
