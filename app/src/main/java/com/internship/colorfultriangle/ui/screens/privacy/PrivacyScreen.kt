package com.internship.colorfultriangle.ui.screens.privacy

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.internship.colorfultriangle.R
import com.internship.colorfultriangle.ui.components.Header
import com.internship.colorfultriangle.ui.screens.RecordsScreen
import com.internship.colorfultriangle.ui.theme.ColorfulTriangleTheme
import com.internship.colorfultriangle.ui.theme.MenuBgOverlay


@Composable
fun PrivacyScreen(onBack: () -> Unit) {
    Box(
        modifier = Modifier.fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = R.drawable.game_bg),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(MenuBgOverlay)
        )


        Column (modifier = Modifier.fillMaxSize()) {
            Spacer(modifier = Modifier.height(68.dp))

            Header(
                title = stringResource(id = R.string.privacy_policy),
                onBack = onBack,
                modifier = Modifier.padding(horizontal = 20.dp)
            )
        }
    }
}

@Preview(showBackground = true, widthDp = 412, heightDp = 800)
@Composable
fun PrivacyScreenPreview() {
    ColorfulTriangleTheme {
        PrivacyScreen(onBack = {})
    }
}