package com.example.myapplication.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.data.MockShoppingRepository
import com.example.myapplication.domain.AddItemUseCase
import com.example.myapplication.domain.GetItemUseCase
import com.example.myapplication.domain.ShoppingItem
import com.example.myapplication.ui.theme.MyApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Inicialização manual das dependências (Pode ser substituído por Hilt/Koin futuramente)
        val repository = MockShoppingRepository()
        val getItemsUseCase = GetItemUseCase(repository)
        val addItemUseCase = AddItemUseCase(repository)
        val viewModel = ShoppingViewModel(getItemsUseCase, addItemUseCase)

        setContent {
            MyApplicationTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ShoppingScreen(
                        viewModel = viewModel,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun ShoppingScreen(viewModel: ShoppingViewModel, modifier: Modifier = Modifier) {
    val uiState by viewModel.uiState.collectAsState()
    var itemName by remember { mutableStateOf("") }
    var itemQty by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Lista de Compras",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(bottom = 16.dp)
        )

        // Formulário para adicionar item
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.fillMaxWidth()
        ) {
            TextField(
                value = itemName,
                onValueChange = { itemName = it },
                label = { Text("Item") },
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            TextField(
                value = itemQty,
                onValueChange = { itemQty = it },
                label = { Text("Qtd") },
                modifier = Modifier.width(80.dp)
            )
        }

        Button(
            onClick = {
                val qty = itemQty.toIntOrNull() ?: 1
                viewModel.addNewItem(itemName, qty)
                itemName = ""
                itemQty = ""
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp)
        ) {
            Text("Adicionar Item")
        }

        HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

        // Lista de itens
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(uiState.items) { item ->
                ShoppingItemRow(item)
            }
        }
    }
}

@Composable
fun ShoppingItemRow(item: ShoppingItem) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(text = item.name, style = MaterialTheme.typography.bodyLarge)
            Text(
                text = "Quantidade: ${item.quantity}",
                style = MaterialTheme.typography.bodySmall
            )
        }
        if (item.isChecked) {
            Text(text = "✓", color = MaterialTheme.colorScheme.primary)
        }
    }
}
