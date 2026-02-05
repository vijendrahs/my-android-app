package com.securevault.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.securevault.data.repository.DocumentRepository
import com.securevault.domain.model.Document
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DocumentViewModel @Inject constructor(
    private val repository: DocumentRepository
) : ViewModel() {
    
    private val _documents = MutableStateFlow<List<Document>>(emptyList())
    val documents: StateFlow<List<Document>> = _documents.asStateFlow()
    
    private val _selectedDocument = MutableStateFlow<Document?>(null)
    val selectedDocument: StateFlow<Document?> = _selectedDocument.asStateFlow()
    
    init {
        loadDocuments()
    }
    
    private fun loadDocuments() {
        viewModelScope.launch {
            repository.getAllDocuments().collect { documentList ->
                _documents.value = documentList
            }
        }
    }
    
    fun loadDocument(id: Long) {
        viewModelScope.launch {
            // Clear first to prevent stale data
            _selectedDocument.value = null
            kotlinx.coroutines.delay(50)
            _selectedDocument.value = repository.getDocumentById(id)
        }
    }
    
    fun clearSelectedDocument() {
        _selectedDocument.value = null
    }
    
    fun addDocument(document: Document) {
        viewModelScope.launch {
            repository.insertDocument(document)
        }
    }
    
    fun updateDocument(document: Document) {
        viewModelScope.launch {
            repository.updateDocument(document)
        }
    }
    
    fun deleteDocument(document: Document) {
        viewModelScope.launch {
            repository.deleteDocument(document)
        }
    }
    
    fun searchDocuments(query: String) {
        viewModelScope.launch {
            repository.searchDocuments(query).collect { documentList ->
                _documents.value = documentList
            }
        }
    }
}
