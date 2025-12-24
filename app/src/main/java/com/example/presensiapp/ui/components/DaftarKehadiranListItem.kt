package com.example.presensiapp.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ItemKehadiran(
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = Color.White),
        shape = RoundedCornerShape(10.dp)
    ) {
        Row(
            modifier = modifier
                .fillMaxWidth()
                .height(120.dp)
        ) {
            Card(
                modifier = modifier
                    .fillMaxWidth(0.05f)
                    .fillMaxHeight(1f),
                shape = RoundedCornerShape(topStart = 10.dp, bottomStart = 10.dp),
                colors = CardDefaults.cardColors(Color(0xFF047BEC))

            ){}

            Column(
                modifier = modifier
                    .fillMaxWidth(0.65f)
                    .padding(top = 10.dp, bottom =10.dp, start = 10.dp)
            ) {
                Text(
                    text = "2 Desember 2025",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    modifier = modifier
                        .padding(bottom = 32.dp)

                )

                Row(
                    modifier = modifier
                        .fillMaxWidth()
                        .padding(bottom = 5.dp)
                ) {
                    Text(
                        text = "Jam Masuk:",
                        fontSize = 14.sp,
                        modifier = modifier
                            .fillMaxWidth(0.5f)

                    )
                    Text(
                        text = "09.00",
                        fontSize = 14.sp,
                        modifier = modifier
                            .fillMaxWidth(0.5f)

                    )
                }

                Row(
                    modifier = modifier
                        .fillMaxWidth()
                        .padding(bottom = 5.dp)
                ) {
                    Text(
                        text = "Jam Keluar:",
                        fontSize = 14.sp,
                        modifier = modifier
                            .fillMaxWidth(0.5f)

                    )
                    Text(
                        text = "16.00",
                        fontSize = 14.sp,
                        modifier = modifier
                            .fillMaxWidth(0.5f)

                    )
                }
            }

            Card(
                modifier = modifier
                    .fillMaxWidth()
                    .padding(top = 10.dp, end = 10.dp),
                shape = RoundedCornerShape(5.dp)

            ) {
                Text(
                    text = "Hadir",
                    fontSize = 16.sp,
                    textAlign = TextAlign.Center,
                    modifier = modifier
                        .fillMaxWidth()
                        .padding(10.dp)

                )
            }
        }
    }
}

@Preview(
    showBackground = true
)
@Composable
fun itemKehadiranPreview (){
    ItemKehadiran()
}