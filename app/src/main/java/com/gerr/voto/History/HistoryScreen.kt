package com.gerr.voto.History

import android.util.Log
import androidx.compose.foundation.Canvas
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
import androidx.compose.foundation.lazy.LazyColumn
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.gerr.voto.ViewModell.VotoViewModel
import com.gerr.voto.component.toRupiah
import org.json.JSONArray
import org.json.JSONObject

@Composable
fun HistoryScreen(navController: NavController) {
    val viewModel : VotoViewModel = viewModel()
    val listHistory by viewModel.listHistory.collectAsState()

    LaunchedEffect(key1 = true) {
        viewModel.getHistory()
    }
    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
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
                text = "Order History",
                fontSize = 25.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 20.dp)
            )

            LazyColumn {
                items(listHistory.length()){
                    HistoryCard(data = listHistory.getJSONObject(it))
                }
            }
        }
    }
}

@Composable
fun HistoryCard(data: JSONObject){
    val items = data.optJSONArray("transactions")?: JSONArray()
    Column(modifier = Modifier
        .padding(16.dp)
        .clip(RoundedCornerShape(0.dp))
        .background(color = Color.DarkGray)
        .padding(16.dp)
    ) {
        Text(
            text = data.optString("id"),
            fontSize = 15.sp,
            modifier = Modifier.fillMaxWidth()
        )
        Text(
            text = "Status: ${data.optString("status")}",
            fontSize = 15.sp,
            modifier = Modifier.fillMaxWidth()
        )

        if(items.length() > 0){
            for (i in 0 until items.length()){
                val dataItems = items.getJSONObject(i)
                Log.d("dataItems", items.getJSONObject(i).toString())
                val name = dataItems.getString("name")
                val subTotal = dataItems.getInt("subtotal")
                val qty = dataItems.getInt("qty")

                Row(modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column {
                        Text(
                            text = name,
                            fontSize = 15.sp
                        )
                        Text(
                            text = "x$qty",
                            fontSize = 15.sp
                        )
                    }
                    Spacer(modifier = Modifier.weight(1f))
                    Text(
                        text = subTotal.toRupiah(),
                        fontSize = 15.sp,
                    )

                }
            }
        }
        Text(
            text = "Total: ${data.optInt("totalPrice", 0).toRupiah()}",
            fontSize = 20.sp,
            modifier = Modifier.fillMaxWidth(),
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.End
        )

    }
}