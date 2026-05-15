package com.example.myapplication.ui

import androidx.lifecycle.ViewModel
import com.example.myapplication.domain.AddItemUseCase
import com.example.myapplication.domain.GetItemUseCase
import com.example.myapplication.domain.ShoppingItem
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class ShoppingUiState(
    val items: List<ShoppingItem> = emptyList()
)

class ShoppingViewModel(
    private val getItemsUseCase: GetItemUseCase,
    private val addItemUseCase: AddItemUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow(ShoppingUiState())
    val uiState = _uiState.asStateFlow()

    init {
        loadItems()
    }

    fun loadItems() {
        _uiState.update {
            it.copy(items = getItemsUseCase())
        }
    }

    fun addNewItem(name: String, qty: Int) {
        addItemUseCase(name, qty)
        loadItems()
    }
}
