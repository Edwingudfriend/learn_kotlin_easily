package com.example.shop.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.shop.models.Goods
import com.example.shop.models.Order
import com.example.shop.models.OrderRow
import com.example.shop.repository.ShopDatabase
import com.example.shop.repository.ShopRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ShopViewModel(app: Application) : AndroidViewModel(app) {
    private val repository = ShopRepository(ShopDatabase.get(app).dao())

    val goods = repository.goods
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val orders = repository.orders
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun saveGoods(item: Goods) = viewModelScope.launch { repository.saveGoods(item) }

    fun deleteGoods(item: Goods) = viewModelScope.launch { repository.deleteGoods(item) }

    fun saveOrder(order: Order) = viewModelScope.launch { repository.saveOrder(order) }

    fun deleteOrder(id: Long) = viewModelScope.launch { repository.deleteOrder(id) }

    fun receiveOrder(order: OrderRow) = viewModelScope.launch { repository.receiveOrder(order) }
}
