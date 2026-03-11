package com.internship.colorfultriangle.ui.screens.game

import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.internship.colorfultriangle.ui.components.GameHeaderBox
import com.internship.colorfultriangle.ui.components.GameMenu
import com.internship.colorfultriangle.ui.components.GameText
import com.internship.colorfultriangle.ui.theme.White
import com.internship.colorfultriangle.R
import com.internship.colorfultriangle.ui.theme.ColorfulTriangleTheme


private const val TRIANGLE_WIDTH = 162f
private const val TRIANGLE_HEIGHT = 140f
private const val BOTTOM_PADDING = 38f

@Composable
fun GameHero(
    rotationAngle: Float,
    onRotate: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(bottom = BOTTOM_PADDING.dp),
        contentAlignment = Alignment.BottomCenter
    ) {
        val animatedRotation by animateFloatAsState(
            targetValue = rotationAngle,
            animationSpec = spring(stiffness = Spring.StiffnessLow),
            label = "TriangleRotation"
        )
        Box(
            modifier = Modifier
                .size(width = TRIANGLE_WIDTH.dp, height = TRIANGLE_HEIGHT.dp)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null
                ) { onRotate() },
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.chicken_triangle),
                contentDescription = null,
                modifier = Modifier
                    .fillMaxSize()
                    .graphicsLayer {
                        rotationZ = animatedRotation
                        transformOrigin = TransformOrigin(0.5f, 0.667f)
                    }
            )
        }
    }
}

@Composable
fun GameTopUI(
    lives: Int,
    score: Int,
    onPauseClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
    ) {
        Column(
            modifier = Modifier.fillMaxSize()
        ) {
            Spacer(modifier = Modifier.weight(0.68f))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 25.dp, end = 11.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                GameHeaderBox(
                    modifier = Modifier.size(43.dp),
                    onClick = onPauseClick
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.ic_pause),
                        contentDescription = "Pause",
                        modifier = Modifier.size(21.dp, 25.dp),
                        contentScale = ContentScale.Fit
                    )
                }

                Spacer(modifier = Modifier.weight(47f / 412f))

                Row(
                    modifier = Modifier.weight(1f),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.End
                ) {
                    Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                        repeat(3) { i ->
                            Image(
                                painter = painterResource(
                                    id = if (i < lives) R.drawable.ic_heart_red
                                    else R.drawable.ic_heart_gray
                                ),
                                contentDescription = null,
                                modifier = Modifier.size(40.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.weight(36f / 412f))

                    GameHeaderBox(
                        modifier = Modifier
                            .width(100.dp)
                            .height(43.dp)
                    ) {
                        GameText(
                            text = "$score",
                            fontSize = 28.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.weight(10f))
        }
    }
}


@Preview(showBackground = true, widthDp = 412, heightDp = 800)
@Composable
fun GameTopUIPreview() {
    ColorfulTriangleTheme {
            GameTopUI(3, 76) {  }
    }
}