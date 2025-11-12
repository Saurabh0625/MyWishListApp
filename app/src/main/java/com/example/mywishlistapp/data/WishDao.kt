package com.example.mywishlistapp.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
abstract class WishDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    abstract suspend fun addAWish(wishEntity: Wish)

    @Update
    abstract suspend fun updateAWish(wishEntity: Wish)

    //loads all wishes from wish table
    @Query("SELECT * from `wish-table`")
    abstract fun getAllWishes() : Flow<List<Wish>>//flow is reactive livestream

    @Delete
    abstract suspend fun deleteAWish(wishEntity: Wish)

    @Query("Select * from `wish-table` where id=:id")
    abstract fun getAWishById(id: Long) : Flow<Wish>
}

//why are we not using suspend with @Query abstract fun =>
//bec we are already using flow,which is using coroutines approach