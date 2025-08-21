package com.example.reqresapp.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUsers(users: List<UserEntity>)

    @Query("SELECT * FROM users")
    fun getAllUsers(): Flow<List<UserEntity>>

    @Query("SELECT * FROM users WHERE firstName LIKE '%' || :q || '%' OR lastName LIKE '%' || :q || '%' OR email LIKE '%' || :q || '%'")
    fun search(q: String): Flow<List<UserEntity>>
}