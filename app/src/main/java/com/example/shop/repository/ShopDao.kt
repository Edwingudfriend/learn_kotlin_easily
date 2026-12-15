package com.example.shop.repository

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import com.example.shop.models.Goods
import com.example.shop.models.Order
import com.example.shop.models.OrderRow
import kotlinx.coroutines.flow.Flow

@Dao
interface ShopDao {
    // Goods
    @Query("SELECT * FROM goods ORDER BY name")
    fun goods(): Flow<List<Goods>>

    @Insert
    suspend fun addGoods(goods: Goods)

    @Update
    suspend fun updateGoods(goods: Goods)

    @Delete
    suspend fun deleteGoods(goods: Goods)

    // Orders
    @Query(
        """
        SELECT orders.id, orders.goodsId, goods.name AS goodsName,
               orders.supplier, orders.quantity, orders.received
        FROM orders INNER JOIN goods ON goods.id = orders.goodsId
        ORDER BY orders.received, orders.id DESC
        """,
    )
    fun orders(): Flow<List<OrderRow>>

    @Insert
    suspend fun addOrder(order: Order)

    @Update
    suspend fun updateOrder(order: Order)

    @Query("DELETE FROM orders WHERE id = :id")
    suspend fun deleteOrder(id: Long)

    @Query("UPDATE orders SET received = 1 WHERE id = :id AND received = 0")
    suspend fun markReceived(id: Long): Int

    @Query("UPDATE goods SET stock = stock + :quantity WHERE id = :goodsId")
    suspend fun addStock(goodsId: Long, quantity: Int)

    /** Marks the order received and adds it to stock, only once. */
    @Transaction
    suspend fun receive(order: OrderRow) {
        if (markReceived(order.id) == 1) addStock(order.goodsId, order.quantity)
    }
}
