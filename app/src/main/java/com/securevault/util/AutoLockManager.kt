package com.securevault.util

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "settings")

class AutoLockManager(private val context: Context) {
    
    companion object {
        private val AUTO_LOCK_TIMEOUT_KEY = intPreferencesKey("auto_lock_timeout")
        private val LAST_ACTIVE_TIME_KEY = longPreferencesKey("last_active_time")
        
        const val TIMEOUT_IMMEDIATE = 0
        const val TIMEOUT_30_SECONDS = 30
        const val TIMEOUT_1_MINUTE = 60
        const val TIMEOUT_5_MINUTES = 300
        const val TIMEOUT_15_MINUTES = 900
        const val TIMEOUT_NEVER = -1
    }
    
    val autoLockTimeout: Flow<Int> = context.dataStore.data.map { preferences ->
        preferences[AUTO_LOCK_TIMEOUT_KEY] ?: TIMEOUT_1_MINUTE
    }
    
    suspend fun setAutoLockTimeout(seconds: Int) {
        context.dataStore.edit { preferences ->
            preferences[AUTO_LOCK_TIMEOUT_KEY] = seconds
        }
    }
    
    suspend fun updateLastActiveTime() {
        context.dataStore.edit { preferences ->
            preferences[LAST_ACTIVE_TIME_KEY] = System.currentTimeMillis()
        }
    }
    
    suspend fun shouldLock(): Boolean {
        val timeout = context.dataStore.data.map { it[AUTO_LOCK_TIMEOUT_KEY] ?: TIMEOUT_1_MINUTE }.first()
        if (timeout == TIMEOUT_NEVER) return false
        if (timeout == TIMEOUT_IMMEDIATE) return true
        
        val lastActiveTime = context.dataStore.data.map { it[LAST_ACTIVE_TIME_KEY] ?: 0L }.first()
        val currentTime = System.currentTimeMillis()
        val elapsedSeconds = (currentTime - lastActiveTime) / 1000
        
        return elapsedSeconds >= timeout
    }
}
