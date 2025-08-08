package com.gerr.voto.Roulette

import android.annotation.SuppressLint
import android.widget.Toast
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.gerr.voto.R
import com.gerr.voto.ViewModell.VotoViewModel
import com.gerr.voto.data.Util
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.roundToInt

@Composable
fun RouletteScreen(navController: NavController) {
    val context = LocalContext.current
    val viewModel: VotoViewModel = viewModel()
    var needleRotation by remember { mutableStateOf(0f) }
    var isSpinning by remember { mutableStateOf(false) }
    var tokenUser by remember { mutableStateOf(Util.user.value?.votoken ?: 0) }

    LaunchedEffect(Unit) {
        viewModel.getDataMe(token = Util.token.value)
    }

    val rewards = listOf(
        "+3000 Votoken",
        "Jackpot!",
        "+2500 Votoken",
        "Draw again",
        "+1500 Votoken",
        "Try again next time"
    )

    val segmentAngle = 360f / rewards.size

    val coroutineScope = rememberCoroutineScope()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Column {
            Text(
                text = "Back",
                fontSize = 15.sp,
                fontWeight = FontWeight.Light,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { navController.popBackStack() }
            )

            Text(
                text = "LuckySpin",
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 20.dp)
            )
            Text(
                text = "Your token:",
                fontSize = 14.sp,
                modifier = Modifier.fillMaxWidth()
            )
            Text(
                text = tokenUser.toString(),
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(40.dp))

            val animatedRotation = remember { Animatable(needleRotation) }

            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable(enabled = !isSpinning) {
                        tokenUser-= 2200
                        coroutineScope.launch {
                            isSpinning = true
                            val baseRotation = 1080f
                            val randomIndex = rewards.indices.random()
                            val finalRotation = baseRotation + (segmentAngle * randomIndex) + (segmentAngle / 2)
                            val newRotation = needleRotation + finalRotation

                            animatedRotation.animateTo(
                                targetValue = newRotation,
                                animationSpec = tween(durationMillis = 3000)
                            )
                            needleRotation = newRotation

                            val reward = when {
                                newRotation % 360f in (0f..segmentAngle) -> "+3000 Votoken"
                                newRotation % 360f in (segmentAngle..(segmentAngle * 2)) -> "Jackpot!"
                                newRotation % 360f in ((segmentAngle * 2)..(segmentAngle * 3)) -> "+2500 Votoken"
                                newRotation % 360f in ((segmentAngle * 3)..(segmentAngle * 4)) -> "Draw again"
                                newRotation % 360f in ((segmentAngle * 4)..(segmentAngle * 5)) -> "+1500 Votoken"
                                else -> "Try again next time"
                            }

                            val token = when (reward) {
                                "+3000 Votoken" -> 3000
                                "Jackpot!" -> (15000..30000).random()
                                "+2500 Votoken" -> 2500
                                "Draw again" -> 2200
                                "+1500 Votoken" -> 1500
                                else -> 0
                            }

                            tokenUser += token
                            viewModel.updateToken(tokenUser)

                            Toast.makeText(context, "You won: $reward", Toast.LENGTH_LONG).show()
                            isSpinning = false
                        }
                    }
            ) {
                Image(
                    painter = painterResource(R.drawable.roulette_wheel),
                    contentDescription = "Roulette Wheel",
                    modifier = Modifier.size(300.dp)
                )

                Box(
                    modifier = Modifier
                        .size(300.dp)
                        .graphicsLayer(
                            rotationZ = animatedRotation.value
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(R.drawable.roulette_needle),
                        contentDescription = "Roulette Needle",
                        modifier = Modifier
                            .size(120.dp)

                            .offset(y = (-39.6).dp)
                    )
                }
            }
        }
    }
}





