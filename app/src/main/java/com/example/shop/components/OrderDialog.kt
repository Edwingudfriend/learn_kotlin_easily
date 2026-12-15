package com.example.shop.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.shop.models.Goods
import com.example.shop.models.Order

/** Form to place a new order, or edit a pending one when [initial] has an id. */
@Composable
fun OrderDialog(initial: Order, goods: List<Goods>, onDismiss: () -> Unit, onSave: (Order) -> Unit) {
    val isNew = initial.id == 0L
    var goodsId by remember { mutableStateOf(initial.goodsId) }
    var supplier by remember { mutableStateOf(initial.supplier) }
    var quantity by remember { mutableStateOf(if (isNew) "" else initial.quantity.toString()) }
    var menuOpen by remember { mutableStateOf(false) }

    val quantityValue = quantity.toIntOrNull()
    val valid = supplier.isNotBlank() && quantityValue != null && quantityValue > 0

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (isNew) "Order goods" else "Edit order") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Column {
                    OutlinedButton(onClick = { menuOpen = true }, modifier = Modifier.fillMaxWidth()) {
                        Text(goods.firstOrNull { it.id == goodsId }?.name ?: "Choose goods")
                    }
                    DropdownMenu(expanded = menuOpen, onDismissRequest = { menuOpen = false }) {
                        goods.forEach { item ->
                            DropdownMenuItem(
                                text = { Text(item.name) },
                                onClick = {
                                    goodsId = item.id
                                    menuOpen = false
                                },
                            )
                        }
                    }
                }
                TextInput("Supplier", supplier) { supplier = it }
                TextInput("Quantity", quantity, number = true) { quantity = it }
            }
        },
        confirmButton = {
            TextButton(
                enabled = valid,
                onClick = {
                    onSave(
                        initial.copy(goodsId = goodsId, supplier = supplier.trim(), quantity = quantityValue!!),
                    )
                },
            ) { Text("Save") }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } },
    )
}
