package com.example.shop

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ShopViewModel(app: Application) : AndroidViewModel(app) {
    private val dao = ShopDatabase.get(app).dao()

    val goods = dao.goods()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val orders = dao.orders()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun saveGoods(item: Goods) = viewModelScope.launch {
        if (item.id == 0L) dao.addGoods(item) else dao.updateGoods(item)
    }

    fun deleteGoods(item: Goods) = viewModelScope.launch { dao.deleteGoods(item) }

    fun saveOrder(order: Order) = viewModelScope.launch {
        if (order.id == 0L) dao.addOrder(order) else dao.updateOrder(order)
    }

    fun deleteOrder(id: Long) = viewModelScope.launch { dao.deleteOrder(id) }

    fun receiveOrder(order: OrderRow) = viewModelScope.launch { dao.receive(order) }
}
