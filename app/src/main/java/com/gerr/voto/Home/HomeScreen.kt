package com.gerr.voto.Home

import android.graphics.Bitmap
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.gerr.voto.ViewModell.VotoViewModel
import org.json.JSONObject

@Composable
fun HomeScreen(navController: NavController) {
    val viewModel : VotoViewModel = viewModel()
    val listProduct by viewModel.listProduct.collectAsState()
    var category by remember { mutableStateOf("") }
    var search by remember { mutableStateOf("") }

    LaunchedEffect(key1 = true) {
        viewModel.getAllProduct()
    }
    Box(modifier = Modifier.fillMaxWidth()){

        Column(modifier = Modifier
            .fillMaxSize()
            .padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = "All Products",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Start,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 15.dp)
            )
            Row {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Category",
                        fontSize = 15.sp,
                        textAlign = TextAlign.Start,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 15.dp)
                    )
                    OutlinedTextField(
                        value = category,
                        onValueChange = {
                            category = it
                        }
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Search",
                        fontSize = 15.sp,
                        textAlign = TextAlign.Start,
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 15.dp)
                    )
                    OutlinedTextField(
                        value = search,
                        onValueChange = {
                            search = it
                        }
                    )
                }
            }
            Spacer(modifier = Modifier.height(10.dp))

            LazyVerticalGrid(columns = GridCells.Fixed(2)) {
                items(listProduct.length()){
                    val camera = listProduct.getJSONObject(it)
                    val id = camera.optInt("id", 0)
                    ProductUi(
                        data = camera,
                        onClick = {
                            navController.navigate("detail/$id")
                    })
                }

            }
        }
    }
}

@Composable
fun ProductUi(data: JSONObject, onClick : () -> Unit){
    val viewModel : VotoViewModel = viewModel()
    var imageBitmap by remember {mutableStateOf<Bitmap?>(null)}
    val imagePath = data.getString("photo")

    LaunchedEffect(imagePath) {
        viewModel.getImage(imagePath){
            imageBitmap = it
        }
    }
    
    Column(modifier = Modifier
        .height(350.dp)
        .padding(8.dp)
        .clip(RoundedCornerShape(12.dp))
        .background(Color.DarkGray)
        .clickable {
            onClick()
        }
    ){
        imageBitmap?.let {
            Image(bitmap = it.asImageBitmap(), contentDescription = null)
        }
        Column(modifier = Modifier.padding(20.dp)) {
            Text(
                text = data.getString("name"),
                fontSize = 12.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                text = data.getString("resolution"),
                fontSize = 10.sp,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(20.dp))
            Text(
                text = data.getInt("price").toString(),
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth()
            )
        }

    }
}