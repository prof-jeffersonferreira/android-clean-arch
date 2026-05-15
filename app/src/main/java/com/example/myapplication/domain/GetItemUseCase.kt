package com.example.myapplication.domain

class GetItemUseCase(private val repository: ShoppingRepository) {
    operator fun invoke() = repository.getItems()
}