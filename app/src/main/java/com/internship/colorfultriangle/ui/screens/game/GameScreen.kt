package com.internship.colorfultriangle.ui.screens

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LifecycleEventEffect
import androidx.lifecycle.viewmodel.compose.viewModel
import com.internship.colorfultriangle.data.AppDatabase
import com.internship.colorfultriangle.data.Repository
import com.internship.colorfultriangle.ui.screens.game.*
import com.internship.colorfultriangle.ui.theme.*
import com.internship.colorfultriangle.R
import com.internship.colorfultriangle.ui.components.GameMenu
import com.internship.colorfultriangle.ui.screens.privacy.PrivacyScreen

@Composable
fun GameScreen(onExit: () -> Unit) {
    val context = LocalContext.current
    val repository = remember { Repository(AppDatabase.getDatabase(context).recordDao()) }
    val viewModel: GameViewModel = viewModel(factory = GameViewModelFactory(repository))

    val config = LocalConfiguration.current
    val screenHeight = config.screenHeightDp.toFloat()
    val screenWidth = config.screenWidthDp.toFloat()

    val yPosition = remember { Animatable(-50f) }
    var currentColorIndex by remember { mutableIntStateOf((0..2).random()) }
    var currentRotation by remember { mutableFloatStateOf(0f) }
    var hasCheckedCollision by remember { mutableStateOf(false) }

    val gameColors = listOf(StripPurple, StripYelow, StripBlue)
    val vertexY = screenHeight - 180f

    LaunchedEffect(viewModel.isPlaying) {
        if (viewModel.isPlaying) {
            while (viewModel.isPlaying) {
                hasCheckedCollision = false
                currentColorIndex = (0..2).random()
                currentRotation = (-15..15).random().toFloat()

                val duration = (2500 - (viewModel.score * 50)).coerceAtLeast(1200)

                yPosition.animateTo(
                    targetValue = screenHeight + 50f,
                    animationSpec = tween(duration, easing = LinearEasing)
                ) {
                    if (!hasCheckedCollision && value >= vertexY) {
                        hasCheckedCollision = true
                        viewModel.handleCollision(currentColorIndex)
                    }
                }
                yPosition.snapTo(-50f)
            }
        } else {
            yPosition.stop()
        }
    }

    LaunchedEffect(viewModel.isGameOver) {
        if (viewModel.isGameOver) viewModel.saveFinalScore()
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(id = R.drawable.game_bg),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .offset(y = yPosition.value.dp)
                .requiredWidth((screenWidth + 100).dp)
                .height(12.dp)
                .graphicsLayer { rotationZ = currentRotation }
                .background(gameColors[currentColorIndex])
                .align(Alignment.TopCenter)
        )

        GameTopUI(viewModel.lives, viewModel.score) { viewModel.isPaused = true }

        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.BottomCenter) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                GameHero(viewModel.rotationAngle) { viewModel.rotate() }
                Spacer(modifier = Modifier.height(40.dp)) 
            }
        }

        if (viewModel.isPaused && !viewModel.isGameOver) {
            GameMenu(
                title = stringResource(R.string.pause),
                primaryButtonText = stringResource(R.string.resume),
                onPrimaryClick = { viewModel.isPaused = false },
                secondaryButtonText = stringResource(R.string.exit),
                onSecondaryClick = onExit,
                isPausedMenu = true
            )
        }

        if (viewModel.isGameOver) {
            GameMenu(
                title = stringResource(R.string.game_over),
                subtitle = "Score: ${viewModel.score}",
                onPrimaryClick = onExit,
                secondaryButtonText = stringResource(R.string.play_again),
                onSecondaryClick = { viewModel.resetGame() },
                isTopButton = true
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 412, heightDp = 800)
@Composable
fun GameScreenPreview() {
    ColorfulTriangleTheme {
        GameScreen(onExit = { })
    }
}