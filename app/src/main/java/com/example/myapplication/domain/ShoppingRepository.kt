package com.example.myapplication.domain

interface ShoppingRepository {

    fun getItems(): List<ShoppingItem>
    fun addItem(name: String, qty: Int)
    fun toggleCheck(id: Int)

}