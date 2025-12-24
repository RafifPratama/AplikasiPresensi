package com.example.presensiapp.ui.screens.home

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.presensiapp.R

@Composable
fun HomeScreen(
    onCheckPresensi: () -> Unit,
    onToDaftarKehadrian: () -> Unit,
    onToPengajuanIzin: () -> Unit,
    onLogoutSuccess:() -> Unit,
    homeViewModel: HomeViewModel = viewModel()
){
    val uiState by homeViewModel.uiState.collectAsState()

    HomeContent(
        uiState,
        onCheckPresensi
    )
}

@Composable
fun HomeContent(
    uiState: UiState,
    onCheckPresensi: () -> Unit,
    modifier: Modifier = Modifier,
){
    val scrollState = rememberScrollState()


    Box(modifier = modifier
        .fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = R.drawable.homebg),
            contentDescription = null,
            modifier = modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(20.dp)
                .verticalScroll(scrollState)
        ) {
            Row(
                modifier = modifier
                    .fillMaxWidth()
                    .height(64.dp)
                    .padding(bottom = 20.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Image(
                    painter = painterResource(id = R.drawable.logokemendesa),
                    contentDescription = null,

                    )

                Image(
                    painter = painterResource(id = R.drawable.logokemendesa),
                    contentDescription = null,
                    contentScale = ContentScale.Fit,
                )
            }

            Card(
                modifier = modifier
                    .fillMaxWidth(),
                colors = CardDefaults.cardColors(Color.White),
                shape = RoundedCornerShape(8.dp)
            ) {
                Row(
                    modifier = modifier
                        .fillMaxWidth()
                        .padding(10.dp, 5.dp),
                    verticalAlignment = Alignment.CenterVertically,

                    ) {
                    Image(
                        painter = painterResource(id = R.drawable.iconcalender),
                        contentDescription = null,
                        modifier = modifier.height(30.dp)
                    )

                    Text(
                        text = "Isi kehadiran hari ini",
                        fontWeight = FontWeight.SemiBold,
                        textAlign = TextAlign.Start,
                        fontSize = 20.sp,
                        modifier = modifier
                            .fillMaxWidth(0.8f)
                            .padding(start = 5.dp)

                    )

                    Button(
                        onClick = {
                            onCheckPresensi()
                        },
                        colors = ButtonDefaults.buttonColors(Color.Red),
                        shape = RoundedCornerShape(8.dp),
                        modifier = modifier
                            .width(60.dp)
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.preview),
                            contentDescription = null,
                            contentScale = ContentScale.Fit,
                        )
                    }

                }
            }

            Card(
                modifier = modifier
                    .fillMaxWidth()
                    .padding(top = 20.dp),
                colors = CardDefaults.cardColors(Color.White),
                shape = RoundedCornerShape(8.dp)
            ) {
                Column(
                    modifier = modifier
                        .fillMaxWidth()
                        .padding(10.dp)
                ) {
                    when (uiState) {
                        UiState.Loading -> {
                            CircularProgressIndicator()
                        }

                        is UiState.Success -> {
                            val dateData = (uiState as UiState.Success).data

                            Text(
                                text = dateData.currentDay,
                                fontSize = 32.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF047BEC)
                            )

                            Text(
                                text = dateData.currentDate,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 20.sp,
                                modifier = modifier
                                    .padding(bottom = 20.dp)
                            )
                        }

                        is UiState.Error -> {
                            val errorMessage = (uiState as UiState.Error).errorMessage

                            Text(
                                text = errorMessage,
                                fontSize = 32.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = Color(0xFF047BEC)
                            )

                            Text(
                                text = errorMessage,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 20.sp,
                                modifier = modifier
                                    .padding(bottom = 20.dp)
                            )
                        }

                    }

                    Row(
                        modifier = modifier
                            .fillMaxWidth()
                    ) {
                        Text(
                            text = "Masuk",
                            fontSize = 14.sp,
                            modifier = modifier
                                .fillMaxWidth(0.5f)
                                .padding(end = 5.dp)
                        )

                        Text(
                            text = "Keluar",
                            fontSize = 14.sp,
                            modifier = modifier
                                .fillMaxWidth(1f)
                                .padding(start = 5.dp)
                        )
                    }

                    Row(
                        modifier = modifier
                            .fillMaxWidth()
                    ) {
                        Card(
                            modifier = modifier
                                .fillMaxWidth(0.5f)
                                .padding(end = 5.dp),
                            colors = CardDefaults.cardColors(Color.Gray),
                            shape = RoundedCornerShape(0.dp)
                        ) {
                            Text(
                                text = "09.00",
                                fontSize = 26.sp,
                                color = Color.White
                            )
                        }

                        Card(
                            modifier = modifier
                                .fillMaxWidth(1f)
                                .padding(start = 5.dp),
                            colors = CardDefaults.cardColors(Color.Gray),
                            shape = RoundedCornerShape(0.dp)
                        ) {
                            Text(
                                text = "16.00",
                                fontSize = 26.sp,
                                color = Color.White
                            )
                        }
                    }
                }
            }

            Card(
                modifier = modifier
                    .fillMaxWidth()
                    .padding(top = 20.dp),
                colors = CardDefaults.cardColors(Color.White),
                shape = RoundedCornerShape(8.dp)
            ) {
                Row(
                    modifier = modifier
                        .fillMaxWidth()
                        .padding(15.dp)
                ) {
                    Column(
                        modifier = modifier
                            .fillMaxWidth(0.33f),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text(
                            text = "80%",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 44.sp,
                            textAlign = TextAlign.Center,
                            modifier = modifier
                                .fillMaxWidth()
                                .padding(bottom = 10.dp),
                            color = Color(0xFF047BEC)
                        )

                        Text(
                            text = "Kehadiran",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 20.sp,
                            textAlign = TextAlign.Center,
                            modifier = modifier
                                .fillMaxWidth(),
                            maxLines = 1,
                            color = Color(0xFF047BEC)
                        )
                    }

                    Column(
                        modifier = modifier
                            .fillMaxWidth(0.5f),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text(
                            text = "2",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 44.sp,
                            textAlign = TextAlign.Center,
                            modifier = modifier
                                .fillMaxWidth()
                                .padding(bottom = 10.dp),
                            color = Color.Red
                        )

                        Text(
                            text = "Tidak Hadir",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 20.sp,
                            textAlign = TextAlign.Center,
                            modifier = modifier
                                .fillMaxWidth(),
                            maxLines = 2,
                            color = Color.Red
                        )
                    }

                    Column(
                        modifier = modifier
                            .fillMaxWidth(1f),
                        horizontalAlignment = Alignment.CenterHorizontally,
                    ) {
                        Text(
                            text = "10",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 44.sp,
                            textAlign = TextAlign.Center,
                            modifier = modifier
                                .fillMaxWidth()
                                .padding(bottom = 10.dp),
                            color = Color.Black
                        )

                        Text(
                            text = "Hari Kerja",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 20.sp,
                            textAlign = TextAlign.Center,
                            modifier = modifier
                                .fillMaxWidth(),
                            maxLines = 2,
                            color = Color.Black
                        )
                    }
                }
            }

            Button(
                onClick = {
                },
                modifier = modifier
                    .fillMaxWidth()
                    .padding(top = 20.dp),
                colors = ButtonDefaults.buttonColors(Color.White),
                shape = RoundedCornerShape(8.dp)
            ) {
                Row(
                    modifier = modifier
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(R.drawable.task),
                        contentDescription = null,
                        contentScale = ContentScale.Fit,
                        modifier = modifier
                            .fillMaxWidth(0.2f)
                    )

                    Text(
                        text = "Daftar Kehadiran",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 20.sp,
                        modifier = modifier
                            .fillMaxWidth(1f)
                            .padding(start = 10.dp),
                        color = Color(0xFF047BEC)
                    )
                }
            }

            Button(
                onClick = {},
                modifier = modifier
                    .fillMaxWidth()
                    .padding(top = 20.dp),
                colors = ButtonDefaults.buttonColors(Color.White),
                shape = RoundedCornerShape(8.dp)
            ) {
                Row(
                    modifier = modifier
                        .fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Image(
                        painter = painterResource(R.drawable.form),
                        contentDescription = null,
                        contentScale = ContentScale.Fit,
                        modifier = modifier
                            .fillMaxWidth(0.2f)
                    )

                    Text(
                        text = "Pengajuan Izin atau Dinas",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 20.sp,
                        modifier = modifier
                            .fillMaxWidth(1f)
                            .padding(start = 10.dp),
                        color = Color(0xFF047BEC)
                    )
                }
            }
        }
    }
}