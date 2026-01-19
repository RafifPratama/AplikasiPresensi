package com.example.presensiapp.ui.screens.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.presensiapp.data.local.token.AuthDataStore

class LoginViewModelFactory(private val authDataStore: AuthDataStore) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(LoginViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return LoginViewModel(authDataStore) as T
        }
        return super.create(modelClass)
    }

}