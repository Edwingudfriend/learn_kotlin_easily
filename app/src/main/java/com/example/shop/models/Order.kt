package com.example.shop.models

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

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
