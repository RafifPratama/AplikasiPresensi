package com.example.presensiapp.ui.screens.presensi

import com.example.presensiapp.data.local.DateData

sealed interface PresensiUiStete {
    object Loading : PresensiUiStete
    data class Success(val data: DateData) : PresensiUiStete
    data class Error(val errorMessage: String)
}