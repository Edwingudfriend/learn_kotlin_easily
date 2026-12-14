package com.example.shop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme { ShopScreen() }
        }
    }
}

@Composable
fun ShopScreen(vm: ShopViewModel = viewModel()) {
    val goods by vm.goods.collectAsState()
    val orders by vm.orders.collectAsState()

    var tab by rememberSaveable { mutableIntStateOf(0) }
    var goodsForm by remember { mutableStateOf<Goods?>(null) }
    var orderForm by remember { mutableStateOf<Order?>(null) }
    var goodsToDelete by remember { mutableStateOf<Goods?>(null) }

    Scaffold(
        floatingActionButton = {
            // An order needs at least one item to exist first.
            if (tab == 0 || goods.isNotEmpty()) {
                FloatingActionButton(
                    onClick = {
                        if (tab == 0) {
                            goodsForm = Goods(name = "", price = 0, stock = 0)
                        } else {
                            orderForm = Order(goodsId = goods.first().id, supplier = "", quantity = 0)
                        }
                    },
                ) {
                    Text("+", style = MaterialTheme.typography.headlineMedium)
                }
            }
        },
    ) { padding ->
        Column(Modifier.padding(padding).fillMaxSize()) {
            TabRow(selectedTabIndex = tab) {
                listOf("Goods", "Orders").forEachIndexed { index, title ->
                    Tab(selected = tab == index, onClick = { tab = index }, text = { Text(title) })
                }
            }

            LazyColumn(
                contentPadding = PaddingValues(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 88.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                if (tab == 0) {
                    if (goods.isEmpty()) item { Text("No goods yet. Tap + to add one.") }
                    items(goods, key = { it.id }) { item ->
                        ItemCard(title = item.name, detail = "Price: ${item.price}  |  In stock: ${item.stock}") {
                            TextButton(onClick = { goodsForm = item }) { Text("Edit") }
                            TextButton(onClick = { goodsToDelete = item }) { Text("Delete") }
                        }
                    }
                } else {
                    if (orders.isEmpty()) {
                        item {
                            Text(if (goods.isEmpty()) "Add goods before ordering." else "No orders yet. Tap + to order.")
                        }
                    }
                    items(orders, key = { it.id }) { order ->
                        val status = if (order.received) "Received" else "Pending"
                        ItemCard(
                            title = "${order.goodsName} x ${order.quantity}",
                            detail = "Supplier: ${order.supplier}  |  $status",
                        ) {
                            if (!order.received) {
                                TextButton(onClick = { vm.receiveOrder(order) }) { Text("Receive") }
                                TextButton(
                                    onClick = {
                                        orderForm = Order(order.id, order.goodsId, order.supplier, order.quantity)
                                    },
                                ) { Text("Edit") }
                            }
                            TextButton(onClick = { vm.deleteOrder(order.id) }) { Text("Delete") }
                        }
                    }
                }
            }
        }
    }

    goodsForm?.let { item ->
        GoodsDialog(
            initial = item,
            onDismiss = { goodsForm = null },
            onSave = {
                vm.saveGoods(it)
                goodsForm = null
            },
        )
    }

    orderForm?.let { order ->
        OrderDialog(
            initial = order,
            goods = goods,
            onDismiss = { orderForm = null },
            onSave = {
                vm.saveOrder(it)
                orderForm = null
            },
        )
    }

    goodsToDelete?.let { item ->
        AlertDialog(
            onDismissRequest = { goodsToDelete = null },
            title = { Text("Delete ${item.name}?") },
            text = { Text("Its orders will be deleted too.") },
            confirmButton = {
                TextButton(
                    onClick = {
                        vm.deleteGoods(item)
                        goodsToDelete = null
                    },
                ) { Text("Delete") }
            },
            dismissButton = {
                TextButton(onClick = { goodsToDelete = null }) { Text("Cancel") }
            },
        )
    }
}

@Composable
fun ItemCard(title: String, detail: String, actions: @Composable () -> Unit) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(start = 16.dp, top = 16.dp, end = 16.dp, bottom = 8.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium)
            Text(detail, style = MaterialTheme.typography.bodyMedium)
            Row { actions() }
        }
    }
}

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

@Composable
fun TextInput(label: String, value: String, number: Boolean = false, onChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = onChange,
        label = { Text(label) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(
            keyboardType = if (number) KeyboardType.Number else KeyboardType.Text,
        ),
        modifier = Modifier.fillMaxWidth(),
    )
}
