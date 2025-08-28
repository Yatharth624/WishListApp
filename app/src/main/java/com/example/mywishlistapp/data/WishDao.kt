package com.example.mywishlistapp.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface WishDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addWish(wishEntity: Wish)

    @Query("SELECT * FROM wish_table")
    fun getAllWishes(): Flow<List<Wish>>

    @Update
    suspend fun updateAWish(wishEntity: Wish)

    @Delete
    suspend fun deleteAWish(wishEntity: Wish)

    @Query("SELECT * FROM wish_table WHERE id = :id")
    fun getAWishByID(id: Long): Flow<Wish>
}
