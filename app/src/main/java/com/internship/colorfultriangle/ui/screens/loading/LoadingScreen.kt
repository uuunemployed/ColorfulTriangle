package com.internship.colorfultriangle.ui.screens.loading

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.internship.colorfultriangle.ui.theme.*
import com.internship.colorfultriangle.R

@Composable
fun LoadingScreen(onFinished: () -> Unit) {
    var isStarted by remember { mutableStateOf(false) }

    val progress by animateFloatAsState(
        targetValue = if (isStarted) 1f else 0f,
        animationSpec = tween(durationMillis = 2000),
        finishedListener = { onFinished() } 
    )

    LaunchedEffect(Unit) {
        isStarted = true
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.main_background),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.weight(2f))

            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = null,
                modifier = Modifier.fillMaxWidth(0.6f)
            )

            Spacer(modifier = Modifier.weight(1.5f))

            Box(
                modifier = Modifier
                    .fillMaxWidth(0.5f)
                    .height(30.dp)
                    .background(ProgressBarBg, RoundedCornerShape(15.dp))
                    .border(2.dp, GameBorder, RoundedCornerShape(15.dp)),
                contentAlignment = Alignment.Center
            ) {
                val flowers = listOf(
                    R.drawable.flower_yellow,
                    R.drawable.flower_pink,
                    R.drawable.flower_blue,
                    R.drawable.flower_orange,
                    R.drawable.flower_purple,
                    R.drawable.flower_white
                )

                Row(
                    modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    for (index in flowers.indices) {
                        val showAt = (index + 1) / 6f

                        Image(
                            painter = painterResource(id = flowers[index]),
                            contentDescription = null,
                            modifier = Modifier
                                .size(20.dp)
                                .alpha(if (progress >= showAt) 1f else 0.3f)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.weight(2.5f))
        }
    }
}

@Preview(showBackground = true, widthDp = 412, heightDp = 917)
@Composable
fun LoadingScreenPreview() {
    ColorfulTriangleTheme {
        LoadingScreen(
            onFinished = {}
        )
    }
}