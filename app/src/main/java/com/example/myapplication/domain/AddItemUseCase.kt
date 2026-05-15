package com.example.myapplication.domain

class AddItemUseCase(private val repository: ShoppingRepository) {
    operator fun invoke(name: String, qty: Int) {
        if(name.isBlank()) return

        repository.addItem(name, qty)
    }
}