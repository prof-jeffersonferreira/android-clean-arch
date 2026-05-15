package com.example.myapplication.data

import com.example.myapplication.domain.ShoppingItem
import com.example.myapplication.domain.ShoppingRepository

class MockShoppingRepository : ShoppingRepository {

    private val items = mutableListOf<ShoppingItem>(
        ShoppingItem(1, "Pão", 2),
        ShoppingItem(2, "Leite", 1),
        ShoppingItem(3, "Café", 1, isChecked = true)
    )

    override fun getItems(): List<ShoppingItem> = items.toList()

    override fun addItem(name: String, qty: Int) {
        items.add(ShoppingItem(items.size + 1, name = name, quantity = qty))
    }

    override fun toggleCheck(id: Int) {
        val index = items.indexOfFirst { it.id == id }
        if(index != -1) {
            val item = items[index]
            items[index] = item.copy(isChecked = !item.isChecked)
        }
    }

}