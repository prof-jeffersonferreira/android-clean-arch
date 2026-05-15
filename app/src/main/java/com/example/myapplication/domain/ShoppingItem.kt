package com.example.myapplication.domain

data class ShoppingItem(
    val id: Int,
    val name: String,
    val quantity: Int,
    val isChecked: Boolean = false
)
