package com.gerr.voto.Home

import android.graphics.Bitmap
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.graphics.painter.BitmapPainter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.gerr.voto.R
import com.gerr.voto.ViewModell.VotoViewModel
import com.gerr.voto.component.toRupiah
import com.gerr.voto.data.Cart

@Composable
fun DetailProduct(cameraId: Int, navController: NavController) {
    val viewModel : VotoViewModel = viewModel()
    val detailCamera by viewModel.detailCamera.collectAsState()
    val imagePath = detailCamera.optString("photo", "")
    var imageBitmap by remember { mutableStateOf<Bitmap?>(null) }
    LaunchedEffect(cameraId) {
        viewModel.getDetailCamera(cameraId)

    }
    LaunchedEffect(imagePath){
        viewModel.getImage(imagePath){
            imageBitmap = it
        }
    }
    Box(modifier = Modifier.fillMaxSize()){
        Column(modifier = Modifier.fillMaxSize().padding(16.dp).verticalScroll(rememberScrollState()), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = "Back", modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp))
            Image(
                painter = imageBitmap?.asImageBitmap()?.let { BitmapPainter(it) }?: painterResource(
                    id = R.drawable.logo_small
                ),
                contentDescription = null,
                modifier = Modifier.padding(vertical = 8.dp)
            )

            Text(
                text = detailCamera.optString("name"),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                text = detailCamera.optString("sellerShop"),
                fontSize = 12.sp,
                lineHeight = 1.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 10.dp)
            )

            Row(modifier = Modifier
                .height(300.dp)
                .verticalScroll(rememberScrollState())
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Sensor",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text(
                        text = detailCamera.optString("sensor", ""),
                        fontSize = 12.sp,
                        lineHeight = 1.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 10.dp)
                    )

                    Text(
                        text = "ISO Range",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text(
                        text = detailCamera.optString("isoRange", ""),
                        fontSize = 12.sp,
                        lineHeight = 1.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 10.dp)
                    )

                    Text(
                        text = "Weight",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text(
                        text = detailCamera.optInt("weight", 0).toString(),
                        fontSize = 12.sp,
                        lineHeight = 1.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 10.dp)
                    )

                    Text(
                        text = "Flash",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text(
                        text = if(detailCamera.optBoolean("flash", false)) "yes" else "no",
                        fontSize = 12.sp,
                        lineHeight = 1.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 10.dp)
                    )



                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Resolution",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text(
                        text = detailCamera.optString("resolution", ""),
                        fontSize = 12.sp,
                        lineHeight = 1.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 10.dp)
                    )

                    Text(
                        text = "Shutter Speed",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text(
                        text = detailCamera.optString("shuterSpeedRange", ""),
                        fontSize = 12.sp,
                        lineHeight = 1.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 10.dp)
                    )

                    Text(
                        text = "Wi-fi",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text(
                        text = if(detailCamera.optBoolean("wiFi", false)) "yes" else "no",
                        fontSize = 12.sp,
                        lineHeight = 1.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 10.dp)
                    )

                    Text(
                        text = "Bluetooth",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text(
                        text = if(detailCamera.optBoolean("bluetooth", false)) "yes" else "no",
                        fontSize = 12.sp,
                        lineHeight = 1.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 10.dp)
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "AutoFocus",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text(
                        text = detailCamera.optString("autoFocusSystem", ""),
                        fontSize = 12.sp,
                        lineHeight = 1.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 10.dp)
                    )

                    Text(
                        text = "Dimensions",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text(
                        text = detailCamera.optString("dimensions", ""),
                        fontSize = 12.sp,
                        lineHeight = 1.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 10.dp)
                    )

                    Text(
                        text = "Touch Screen",
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text(
                        text = if(detailCamera.optBoolean("touchScreen", false)) "yes" else "no",
                        fontSize = 12.sp,
                        lineHeight = 1.sp,
                        fontWeight = FontWeight.Medium,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 10.dp)
                    )
                }
            }

            Text(
                text = detailCamera.optInt("price", 0).toRupiah(),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth()
            )
            Button(
                onClick = {
                    viewModel.addToCart(Cart(cameraId,detailCamera.optString("name", ""), price = detailCamera.optInt("price", 0), photo = imagePath, sellerShop = detailCamera.optString("sellerShop", "") ))
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    contentColor = Color.Black
                ),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text("Add to cart")
            }
        }
    }
}