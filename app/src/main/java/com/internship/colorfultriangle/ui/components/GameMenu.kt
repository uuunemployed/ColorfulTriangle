package com.internship.colorfultriangle.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.internship.colorfultriangle.ui.theme.MenuBgOverlay
import com.internship.colorfultriangle.R
import com.internship.colorfultriangle.ui.theme.ColorfulTriangleTheme

@Composable
fun GameMenu(
    title: String,
    subtitle: String? = null,
    primaryButtonText: String? = null,
    onPrimaryClick: () -> Unit,
    secondaryButtonText: String,
    onSecondaryClick: () -> Unit,
    isTopButton: Boolean = false,
    isPausedMenu: Boolean = false,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MenuBgOverlay)
            .clickable(enabled = true, onClick = { })
            .padding(horizontal = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(65.dp))

        Box(modifier = Modifier.fillMaxWidth().height(50.dp)) {
            if (isTopButton) {
                BackButton(
                    onClick = onPrimaryClick,
                    modifier = Modifier.align(Alignment.CenterStart).size(50.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(190.dp))

        GameText(text = title, fontSize = 70.sp, uppercase = true)


        Spacer(modifier = Modifier.height(25.dp))

        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(17.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            if (primaryButtonText != null) {
                GameButton(
                    text = primaryButtonText,
                    onClick = onPrimaryClick,
                    modifier = Modifier.fillMaxWidth(184f/412f),
                    type = ButtonType.PURPLE
                )
            } else {
                GameHeaderBox(modifier = Modifier.fillMaxWidth(184f/412f).height(61.dp)) {
                    subtitle?.let { GameText(text = it, fontSize = 24.sp) }
                }
            }

            GameButton(
                text = secondaryButtonText,
                onClick = onSecondaryClick,
                modifier = Modifier.fillMaxWidth(184f/412f),
                type = if (isPausedMenu) ButtonType.ORANGE else ButtonType.BLUE
            )
        }

        Spacer(modifier = Modifier.weight(1f))
    }
}

@Preview(showBackground = true, widthDp = 412, heightDp = 917)
@Composable
fun GameMenuPreview() {
    ColorfulTriangleTheme {
        GameMenu(
            title = "Game Over",
            subtitle = "3",
            onPrimaryClick = {},
            secondaryButtonText = "Play Again",
            onSecondaryClick = { },
            isTopButton = true,
            isPausedMenu = false
        )
    }
}