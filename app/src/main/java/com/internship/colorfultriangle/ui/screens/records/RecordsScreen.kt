package com.internship.colorfultriangle.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.internship.colorfultriangle.R
import com.internship.colorfultriangle.data.AppDatabase
import com.internship.colorfultriangle.data.Repository
import com.internship.colorfultriangle.ui.components.GameText
import com.internship.colorfultriangle.ui.components.Header
import com.internship.colorfultriangle.ui.screens.records.RecordsViewModel
import com.internship.colorfultriangle.ui.screens.records.RecordsViewModelFactory
import androidx.compose.foundation.lazy.items
import androidx.compose.ui.Alignment
import com.internship.colorfultriangle.ui.screens.records.RecordRow
import com.internship.colorfultriangle.ui.theme.ColorfulTriangleTheme

@Composable
fun RecordsScreen(onBack: () -> Unit) {
    val context = LocalContext.current

    val database = remember { AppDatabase.getDatabase(context) }
    val repository = remember { Repository(database.recordDao()) }
    val viewModel: RecordsViewModel = viewModel (
        factory = RecordsViewModelFactory(repository)
    )

    val allRecords by viewModel.recordsState.collectAsState()
    val isEmpty = allRecords.isEmpty()

    Box(modifier = Modifier.fillMaxSize()) {
        Image(
            painter = painterResource(
                id =  R.drawable.records_background
            ),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(68.dp))

            Header(title = stringResource(id = R.string.records), onBack = onBack)

            Spacer(modifier = Modifier.height(20.dp))

            if (isEmpty) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    GameText(
                        text = stringResource(id = R.string.no_records_yet),
                        fontSize = 40.sp
                    )

                    Column(
                        modifier = Modifier.fillMaxSize(),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Bottom
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.chicken_character),
                            contentDescription = null,
                            modifier = Modifier
                                .height(284.dp)
                                .fillMaxWidth(219.64f / 412f)
                                .padding(bottom = 103.dp),
                            contentScale = ContentScale.Fit
                        )
                    }
                }
            } else {
                val topThree = allRecords.take(3)
                val rest = allRecords.takeLast(3)
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(topThree) { record ->
                        RecordRow(record)
                    }
                    items(rest) { record ->
                        RecordRow(record, isBgBlue = true)
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 412, heightDp = 917)
@Composable
fun RecordsScreenPreview() {
    ColorfulTriangleTheme {
        RecordsScreen(onBack = {})
    }
}