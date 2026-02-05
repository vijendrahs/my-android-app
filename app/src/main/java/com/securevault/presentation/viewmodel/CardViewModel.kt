package com.securevault.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.securevault.data.repository.VaultRepository
import com.securevault.domain.model.CreditCard
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CardViewModel @Inject constructor(
    private val repository: VaultRepository
) : ViewModel() {
    
    private val _cards = MutableStateFlow<List<CreditCard>>(emptyList())
    val cards: StateFlow<List<CreditCard>> = _cards.asStateFlow()
    
    private val _selectedCard = MutableStateFlow<CreditCard?>(null)
    val selectedCard: StateFlow<CreditCard?> = _selectedCard.asStateFlow()
    
    init {
        loadCards()
    }
    
    private fun loadCards() {
        viewModelScope.launch {
            repository.getAllCards().collect { cardList ->
                _cards.value = cardList
            }
        }
    }
    
    fun loadCard(id: Long) {
        viewModelScope.launch {
            // Clear selected card immediately to prevent stale data
            _selectedCard.value = null
            // Small delay to ensure UI sees the null state
            kotlinx.coroutines.delay(50)
            _selectedCard.value = repository.getCardById(id)
        }
    }
    
    fun clearSelectedCard() {
        _selectedCard.value = null
    }
    
    fun addCard(card: CreditCard) {
        viewModelScope.launch {
            repository.insertCard(card)
        }
    }
    
    fun updateCard(card: CreditCard) {
        viewModelScope.launch {
            repository.updateCard(card)
        }
    }
    
    fun deleteCard(card: CreditCard) {
        viewModelScope.launch {
            repository.deleteCard(card)
        }
    }
    
    fun searchCards(query: String) {
        viewModelScope.launch {
            repository.searchCards(query).collect { cardList ->
                _cards.value = cardList
            }
        }
    }
    
    fun toggleFavorite(cardId: Long) {
        viewModelScope.launch {
            repository.toggleFavorite(cardId)
            // If this is the currently selected card, reload it to reflect the change
            if (_selectedCard.value?.id == cardId) {
                // Small delay to ensure database write completes
                kotlinx.coroutines.delay(50)
                _selectedCard.value = repository.getCardById(cardId)
            }
        }
    }
    
    fun getFavoriteCards() {
        viewModelScope.launch {
            repository.getFavoriteCards().collect { cardList ->
                _cards.value = cardList
            }
        }
    }
    
    fun getCardsByCategory(category: String) {
        viewModelScope.launch {
            repository.getCardsByCategory(category).collect { cardList ->
                _cards.value = cardList
            }
        }
    }
}
