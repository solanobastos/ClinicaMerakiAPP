package com.example.clinicamerakiapp.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(
    name = "preferencias"
)

private val ULTIMA_ABA = stringPreferencesKey("ultima_aba")

fun lerUltimaAba(context: Context): Flow<String> {
    return context.dataStore.data.map { preferencias ->
        preferencias[ULTIMA_ABA] ?: "home"
    }
}

suspend fun salvarUltimaAba(
    context: Context,
    rota: String
) {
    context.dataStore.edit { preferencias ->
        preferencias[ULTIMA_ABA] = rota
    }
}