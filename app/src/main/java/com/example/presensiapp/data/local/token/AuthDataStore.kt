package com.example.presensiapp.data.local.token

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.presensiapp.data.remote.response.UserData
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "auth_prefs")

class AuthDataStore(private val context: Context) {
    companion object {
        private val USER_ID_KEY = intPreferencesKey("user_id")
        private val NAMA_KEY = stringPreferencesKey("nama")
        private val ENROLL_NUMBER_KEY = stringPreferencesKey("enroll_number")
        private val FOTO_KEY = stringPreferencesKey("foto")
        private val TOKEN_KEY = stringPreferencesKey("token")
    }

    suspend fun saveUserData(userData: UserData) {
        context.dataStore.edit { prefs ->
            prefs[USER_ID_KEY] = userData.user_id
            prefs[NAMA_KEY] = userData.nama
            prefs[ENROLL_NUMBER_KEY] = userData.enroll_number
            prefs[FOTO_KEY] = userData.foto
            prefs[TOKEN_KEY] = userData.token
        }
    }

    val userData: Flow<UserData?> = context.dataStore.data.map { prefs ->
        val userId = prefs[USER_ID_KEY]
        val nama = prefs[NAMA_KEY]
        val enrollNumber = prefs[ENROLL_NUMBER_KEY]
        val foto = prefs[FOTO_KEY]
        val token = prefs[TOKEN_KEY]

        if (userId != null && nama != null && enrollNumber != null &&
            foto != null && token != null) {
            UserData(
                user_id = userId,
                nama = nama,
                enroll_number = enrollNumber,
                foto = foto,
                token = token
            )
        } else null
    }

    suspend fun clearUserData() {
        context.dataStore.edit { it.clear() }
    }
}