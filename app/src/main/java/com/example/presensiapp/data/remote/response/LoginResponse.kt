package com.example.presensiapp.data.remote.response

import android.os.Parcelable
import com.google.gson.annotations.SerializedName
import kotlinx.android.parcel.Parcelize


data class LoginResponse(
    val success: Boolean,
    val data: UserData
)

data class UserData(
    val user_id: Int,

    val nama: String,

    val enroll_number: String,

    val foto: String,

    val token: String
)