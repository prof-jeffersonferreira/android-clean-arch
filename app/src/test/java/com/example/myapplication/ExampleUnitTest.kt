package com.example.myapplication

import com.example.myapplication.data.MockShoppingRepository
import org.junit.Test

import org.junit.Assert.*

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
    @Test
    fun testRepo() {
        val repo = MockShoppingRepository()

        println("--- Adicionando Itens ---")
        repo.addItem("Banana", 6)
        repo.addItem("Arroz", 1)
        repo.addItem("Macarrão", 3)

        repo.toggleCheck(2)

        val list = repo.getItems()
        list.forEach {
            println("${it.name}: ${it.isChecked}")
        }

        println("\n Camada de dados OK!")

    }
}