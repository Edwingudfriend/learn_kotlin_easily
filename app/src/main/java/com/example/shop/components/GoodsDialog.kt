package com.example.shop.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.unit.dp
import com.example.shop.models.Goods

/** Form to add a new item, or edit an existing one when [initial] has an id. */
@Composable
fun GoodsDialog(initial: Goods, onDismiss: () -> Unit, onSave: (Goods) -> Unit) {
    val isNew = initial.id == 0L
    var name by remember { mutableStateOf(initial.name) }
    var price by remember { mutableStateOf(if (isNew) "" else initial.price.toString()) }
    var stock by remember { mutableStateOf(if (isNew) "" else initial.stock.toString()) }

    val priceValue = price.toLongOrNull()
    val stockValue = stock.toIntOrNull()
    val valid = name.isNotBlank() && priceValue != null && priceValue >= 0 &&
        stockValue != null && stockValue >= 0

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (isNew) "Add goods" else "Edit goods") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                TextInput("Name", name) { name = it }
                TextInput("Price", price, number = true) { price = it }
                TextInput("In stock", stock, number = true) { stock = it }
            }
        },
        confirmButton = {
            TextButton(
                enabled = valid,
                onClick = {
                    onSave(initial.copy(name = name.trim(), price = priceValue!!, stock = stockValue!!))
                },
            ) { Text("Save") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } },
    )
}
