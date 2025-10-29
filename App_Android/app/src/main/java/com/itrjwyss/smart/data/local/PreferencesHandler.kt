package com.itrjwyss.smart.data.local

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.Preferences.Key
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.map

class PreferencesHandler(
    private val dataStore: DataStore<Preferences>
) {

    companion object {
        private const val PREFIX = "smart_components_"
        private val TOKEN_KEY = stringPreferencesKey( "${PREFIX}token")
    }

    // Token
    suspend fun saveToken(value: String) = dataStore.setData(TOKEN_KEY, value)

    fun getToken() = dataStore.mapData(TOKEN_KEY)

    suspend fun removeToken() = dataStore.removeData(TOKEN_KEY)
}

suspend fun <T> DataStore<Preferences>.setData(
    key: Key<T>,
    value: T
) = edit { preferences ->
    preferences[key] = value
}

fun <T> DataStore<Preferences>.mapData(key: Key<T>) = data.map { preferences ->
    preferences[key]
}

suspend fun <T> DataStore<Preferences>.removeData(key: Key<T>) = edit { preferences ->
    preferences.remove(key)
}
