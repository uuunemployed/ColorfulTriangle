package com.internship.colorfultriangle.ui.screens.records

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.internship.colorfultriangle.data.GameRecord
import com.internship.colorfultriangle.ui.components.GameText
import com.internship.colorfultriangle.ui.screens.RecordsScreen
import com.internship.colorfultriangle.ui.theme.ColorfulTriangleTheme
import com.internship.colorfultriangle.ui.theme.HeaderGradientEnd
import com.internship.colorfultriangle.ui.theme.HeaderGradientStart
import com.internship.colorfultriangle.ui.theme.RecordRowBlueEnd
import com.internship.colorfultriangle.ui.theme.RecordRowBlueStart
import com.internship.colorfultriangle.ui.theme.RecordRowPurpleEnd
import com.internship.colorfultriangle.ui.theme.RecordRowPurpleStart
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun RecordRow(record: GameRecord, isBgBlue: Boolean = false) {
    Row(
        modifier = Modifier
            .fillMaxWidth(312f / 412f)
            .height(60.dp)
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        if (isBgBlue) {
                            RecordRowBlueStart
                        } else RecordRowPurpleStart,
                        if (isBgBlue) {
                            RecordRowBlueEnd
                        } else RecordRowPurpleEnd
                    )
                ),
                shape = RoundedCornerShape(4.dp)
            )
            .padding(horizontal = 20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        GameText(record.date.toDateString(), fontSize = 18.sp)
        GameText("${record.score}", fontSize = 22.sp)
    }
}


private fun Long.toDateString(): String {
    val sdf = SimpleDateFormat("dd.MM", Locale.getDefault())
    return sdf.format(Date(this))
}

@Preview(showBackground = true, widthDp = 412, heightDp = 800)
@Composable
fun RecordRowPreview() {
    ColorfulTriangleTheme {

        val mockRecord = GameRecord(
            id = 1,
            score = 1250,
            date = System.currentTimeMillis()
        )

        Column (
            modifier = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            RecordRow(record = mockRecord, isBgBlue = true)
            RecordRow(record = mockRecord, isBgBlue = false)
        }
    }
}