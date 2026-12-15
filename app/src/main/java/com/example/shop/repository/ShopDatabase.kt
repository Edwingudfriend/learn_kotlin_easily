package com.example.shop.repository

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.shop.models.Goods
import com.example.shop.models.Order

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
