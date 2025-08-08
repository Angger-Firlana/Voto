package com.gerr.voto.Navigation

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.gerr.voto.Cart.CartScreen
import com.gerr.voto.Cart.Checkout
import com.gerr.voto.History.HistoryScreen
import com.gerr.voto.Home.DetailProduct
import com.gerr.voto.Home.HomeScreen
import com.gerr.voto.R
import com.gerr.voto.Roulette.RouletteScreen
import com.gerr.voto.login.LoginPage

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation(navController: NavHostController = rememberNavController()) {
    val context = LocalContext.current
    var startDestination by remember{mutableStateOf("login")}
    var showBar by remember {
        mutableStateOf(false)
    }
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            if (showBar){
                TopAppBar(
                    title = { Image(painter = painterResource(id = R.drawable.logo_small), contentDescription = null, modifier = Modifier.size(20.dp)) },
                    actions = {
                        IconButton(onClick = { navController.navigate("roulette") }) {
                            Icon(imageVector = Icons.Default.Star, contentDescription = null)
                        }
                        IconButton(onClick = { navController.navigate("cart") }) {
                            Icon(imageVector = Icons.Default.ShoppingCart, contentDescription = null)
                        }
                        IconButton(onClick = { navController.navigate("history") }) {
                            Icon(imageVector = Icons.Default.Menu, contentDescription = null)
                        }


                    }
                )
            }

        }
    ) { innerPadding ->
        NavHost(navController = navController, startDestination = startDestination, modifier = Modifier.padding(innerPadding)) {
            composable("login"){
                showBar = false
                LoginPage(navController)
            }
            composable("home"){
                showBar = true
                HomeScreen(navController = navController)
            }
            composable("detail/{cameraId}"){ backStackEntry ->
                showBar = false
                val cameraId = backStackEntry.arguments?.getString("cameraId")?: "0"
                DetailProduct(cameraId = cameraId.toInt(), navController = navController)

            }
            composable("cart"){
                showBar = false
                CartScreen(navController = navController)
            }

            composable("checkout/{totalPrice}"){
                showBar = false
                val totalPrice = it.arguments?.getString("totalPrice")?: ""
                Checkout(navController = navController, totalPrice = totalPrice.toInt())
            }

            composable("history"){
                showBar = false
                HistoryScreen(navController = navController)
            }
            composable("roulette"){
                showBar = false
                RouletteScreen(navController = navController)
            }
        }
    }
}