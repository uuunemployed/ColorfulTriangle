package com.internship.colorfultriangle.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.internship.colorfultriangle.R

enum class ButtonType {
    PURPLE, ORANGE, BLUE
}

@Composable
fun GameButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    type: ButtonType = ButtonType.PURPLE,
    fontSize: TextUnit = 25.sp
) {
    val backgroundResource = when (type) {
        ButtonType.PURPLE -> R.drawable.button_bg_purple
        ButtonType.ORANGE -> R.drawable.button_bg_orange
        ButtonType.BLUE -> R.drawable.button_bg_blue
    }

    Box(
        modifier = modifier
            .height(61.dp)
            .clickable(
                onClick = onClick,
            ),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = backgroundResource),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.FillBounds
        )

        GameText(
            text = text,
            fontSize = fontSize,
            modifier = Modifier.padding(bottom = 4.dp)
        )
    }
}