package com.example.shop.models

import androidx.room.Entity
import androidx.room.PrimaryKey

/** An item the shop sells. */
@Entity(tableName = "goods")
data class Goods(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val price: Long,
    val stock: Int,
)
