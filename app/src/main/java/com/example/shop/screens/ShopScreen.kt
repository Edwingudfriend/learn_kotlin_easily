package com.example.shop.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.shop.components.GoodsDialog
import com.example.shop.components.ItemCard
import com.example.shop.components.OrderDialog
import com.example.shop.models.Goods
import com.example.shop.models.Order
import com.example.shop.viewmodel.ShopViewModel

/** The only screen: a Goods tab and an Orders tab. */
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
