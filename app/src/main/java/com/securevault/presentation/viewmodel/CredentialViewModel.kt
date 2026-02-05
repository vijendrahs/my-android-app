package com.securevault.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.securevault.data.repository.CredentialRepository
import com.securevault.domain.model.Credential
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CredentialViewModel @Inject constructor(
    private val repository: CredentialRepository
) : ViewModel() {
    
    private val _credentials = MutableStateFlow<List<Credential>>(emptyList())
    val credentials: StateFlow<List<Credential>> = _credentials.asStateFlow()
    
    private val _selectedCredential = MutableStateFlow<Credential?>(null)
    val selectedCredential: StateFlow<Credential?> = _selectedCredential.asStateFlow()
    
    init {
        loadCredentials()
    }
    
    private fun loadCredentials() {
        viewModelScope.launch {
            repository.getAllCredentials().collect { credentialList ->
                _credentials.value = credentialList
            }
        }
    }
    
    fun loadCredential(id: Long) {
        viewModelScope.launch {
            // Clear first to prevent stale data
            _selectedCredential.value = null
            kotlinx.coroutines.delay(50)
            _selectedCredential.value = repository.getCredentialById(id)
        }
    }
    
    fun clearSelectedCredential() {
        _selectedCredential.value = null
    }
    
    fun addCredential(credential: Credential) {
        viewModelScope.launch {
            repository.insertCredential(credential)
        }
    }
    
    fun updateCredential(credential: Credential) {
        viewModelScope.launch {
            repository.updateCredential(credential)
        }
    }
    
    fun deleteCredential(credential: Credential) {
        viewModelScope.launch {
            repository.deleteCredential(credential)
        }
    }
    
    fun searchCredentials(query: String) {
        viewModelScope.launch {
            repository.searchCredentials(query).collect { credentialList ->
                _credentials.value = credentialList
            }
        }
    }
    
    fun toggleFavorite(credential: Credential) {
        viewModelScope.launch {
            repository.toggleFavorite(credential)
        }
    }
    
    fun getFavoriteCredentials() {
        viewModelScope.launch {
            repository.getFavoriteCredentials().collect { credentialList ->
                _credentials.value = credentialList
            }
        }
    }
    
    fun getCredentialsByCategory(category: String) {
        viewModelScope.launch {
            repository.getCredentialsByCategory(category).collect { credentialList ->
                _credentials.value = credentialList
            }
        }
    }
}
