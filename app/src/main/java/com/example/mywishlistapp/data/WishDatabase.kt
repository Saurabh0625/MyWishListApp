package com.example.mywishlistapp.data

import androidx.room.Database
import androidx.room.RoomDatabase


@Database(
    entities = [Wish::class],
    version = 1,//if column changes, version changes
    exportSchema = false
)

abstract class WishDatabase : RoomDatabase(){
    abstract fun wishDao(): WishDao
}