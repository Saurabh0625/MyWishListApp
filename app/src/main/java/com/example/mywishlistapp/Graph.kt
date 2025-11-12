package com.example.mywishlistapp

import android.content.Context
import androidx.room.Room
import com.example.mywishlistapp.data.WishDatabase
import com.example.mywishlistapp.data.Wishrepository


//graph is used to initialize our database
object Graph {
    lateinit var database: WishDatabase

    val wishrepository by lazy {
        Wishrepository(wishDao = database.wishDao())
    }
//    here are we using database to initialize Wishrepository or
//    it is done by calling method from wishDao directly in repository?


    fun provide(context: Context){
        database = Room.databaseBuilder(context,
            WishDatabase::class.java,
            "wishlist.db"
            ).build()
    }
}

