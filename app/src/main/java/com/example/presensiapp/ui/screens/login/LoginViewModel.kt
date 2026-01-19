package com.example.presensiapp.ui.screens.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.presensiapp.data.local.token.AuthDataStore
import com.example.presensiapp.data.remote.response.LoginResponse
import com.example.presensiapp.data.remote.retrofit.ApiConfig
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class LoginViewModel(private val authDataStore: AuthDataStore) : ViewModel() {
    private val _loginState = MutableStateFlow<LoginState>(LoginState.Idle)
    val loginState = _loginState.asStateFlow()

    fun login(username: String, password: String) {
        viewModelScope.launch {
            _loginState.value = LoginState.Loading
            try {
                val response = ApiConfig.getApiService().login(
                    username = username,
                    password = password
                )

                if (response.success) {
                    authDataStore.saveUserData(response.data)
                    _loginState.value = LoginState.Success
                } else {
                    _loginState.value = LoginState.Error("Login Gagal")
                }
            } catch (e: Exception) {
                _loginState.value = LoginState.Error(e.message ?: "Terjadi Kesalahan")
            }
        }
    }

    fun resetState() {
        _loginState.value = LoginState.Idle
    }
}