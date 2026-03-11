package com.internship.colorfultriangle.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.internship.colorfultriangle.R

@Composable
fun BackButton(onClick: () -> Unit, modifier: Modifier = Modifier) {
    GameHeaderBox(
        modifier = modifier,
        onClick = onClick
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_arrow),
            contentDescription = "Back",
            modifier = Modifier.size(width = 15.3.dp, height = 21.5.dp),
            contentScale = ContentScale.Fit
        )
    }
}
