package com.internship.colorfultriangle.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.internship.colorfultriangle.ui.theme.ColorfulTriangleTheme
import com.internship.colorfultriangle.ui.theme.GameBorder
import com.internship.colorfultriangle.ui.theme.HeaderGradientEnd
import com.internship.colorfultriangle.ui.theme.HeaderGradientStart


@Composable
fun GameHeaderBox(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    content: @Composable () -> Unit
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(4.dp))
            .then(
                if (onClick != null) Modifier.clickable { onClick() }
                else Modifier
            )
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        HeaderGradientEnd,
                        HeaderGradientStart
                    )
                ),
                shape = RoundedCornerShape(4.dp)
            )
            .border(1.dp, color = GameBorder, shape = RoundedCornerShape(4.dp)),
        contentAlignment = Alignment.Center
    ) {
        content()
    }
}

@Preview(showBackground = true, widthDp = 150, heightDp = 50)
@Composable
fun GameScreenPreview() {
    ColorfulTriangleTheme {
        GameHeaderBox(
            modifier  = Modifier.size(24.dp),
            onClick = {},
            content = {}
        )
    }
}