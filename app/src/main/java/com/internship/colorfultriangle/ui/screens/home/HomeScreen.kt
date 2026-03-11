package com.internship.colorfultriangle.ui.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.internship.colorfultriangle.R
import com.internship.colorfultriangle.ui.components.ButtonType
import com.internship.colorfultriangle.ui.components.GameButton
import com.internship.colorfultriangle.ui.theme.ColorfulTriangleTheme

@Composable
fun HomeScreen(
    onStartClick: () -> Unit,
    onRecordsClick: () -> Unit,
    onPrivacyClick: () -> Unit
) {
    Box {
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
            Spacer(modifier = Modifier.height(186.dp))

            Image(
                painter = painterResource(id = R.drawable.logo),
                contentDescription = stringResource(id = R.string.logo),
                modifier = Modifier.fillMaxWidth(257f/412f),
                contentScale = ContentScale.FillWidth
            )

            Spacer(Modifier.height(30.dp))

            Column(
                verticalArrangement = Arrangement.spacedBy(29.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.fillMaxWidth(184f/412f)
            ) {
                GameButton(stringResource(id = R.string.start), onClick = onStartClick, type = ButtonType.PURPLE)
                GameButton(stringResource(id = R.string.records), onClick = onRecordsClick, type = ButtonType.ORANGE)
                GameButton(stringResource(id = R.string.privacy_policy), onClick = onPrivacyClick, type = ButtonType.BLUE)
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 412, heightDp = 917)
@Composable
fun HomeScreenPreview() {
    ColorfulTriangleTheme {
        HomeScreen(
            onStartClick = {},
            onRecordsClick = {},
            onPrivacyClick =  {},
            )
    }
}