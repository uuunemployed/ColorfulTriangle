package com.internship.colorfultriangle.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.internship.colorfultriangle.R
import com.internship.colorfultriangle.ui.theme.ColorfulTriangleTheme

@Composable
fun Header(title: String, onBack: () -> Unit, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth(1f),
        contentAlignment = Alignment.Center
    ) {
        BackButton(
            onClick = onBack,
            modifier = Modifier.align(Alignment.CenterStart).size(43.dp)
        )

        GameText(
            text = title,
            fontSize = 40.sp,
            modifier = Modifier.align(Alignment.Center)
        )
    }
}

@Preview(showBackground = true, widthDp = 412, heightDp = 800)
@Composable
fun HeaderPreview() {
    ColorfulTriangleTheme {
        Header (title = "Records", onBack = {})
    }
}