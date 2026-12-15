package com.example.shop.repository

import com.example.shop.models.Goods
import com.example.shop.models.Order
import com.example.shop.models.OrderRow
import kotlinx.coroutines.flow.Flow

/** The one place the screens get their data from. */
class ShopRepository(private val dao: ShopDao) {
    val goods: Flow<List<Goods>> = dao.goods()
    val orders: Flow<List<OrderRow>> = dao.orders()

    suspend fun saveGoods(item: Goods) {
        if (item.id == 0L) dao.addGoods(item) else dao.updateGoods(item)
    }

    suspend fun deleteGoods(item: Goods) = dao.deleteGoods(item)

    suspend fun saveOrder(order: Order) {
        if (order.id == 0L) dao.addOrder(order) else dao.updateOrder(order)
    }

    suspend fun deleteOrder(id: Long) = dao.deleteOrder(id)

    suspend fun receiveOrder(order: OrderRow) = dao.receive(order)
}
