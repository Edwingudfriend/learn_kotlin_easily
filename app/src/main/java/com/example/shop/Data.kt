package com.example.shop

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Delete
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.Insert
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.Transaction
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

/** An item the shop sells. */
@Entity(tableName = "goods")
data class Goods(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val price: Long,
    val stock: Int,
)

/** An order the shop places with a supplier to restock an item. */
@Entity(
    tableName = "orders",
    foreignKeys = [
        ForeignKey(
            entity = Goods::class,
            parentColumns = ["id"],
            childColumns = ["goodsId"],
            onDelete = ForeignKey.CASCADE,
        ),
    ],
    indices = [Index("goodsId")],
)
data class Order(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val goodsId: Long,
    val supplier: String,
    val quantity: Int,
    val received: Boolean = false,
)

/** An order together with the name of the item ordered. */
data class OrderRow(
    val id: Long,
    val goodsId: Long,
    val goodsName: String,
    val supplier: String,
    val quantity: Int,
    val received: Boolean,
)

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

@Database(entities = [Goods::class, Order::class], version = 1, exportSchema = false)
abstract class ShopDatabase : RoomDatabase() {
    abstract fun dao(): ShopDao

    companion object {
        @Volatile
        private var instance: ShopDatabase? = null

        fun get(context: Context): ShopDatabase = instance ?: synchronized(this) {
            instance ?: Room.databaseBuilder(
                context.applicationContext,
                ShopDatabase::class.java,
                "shop.db",
            ).build().also { instance = it }
        }
    }
}
