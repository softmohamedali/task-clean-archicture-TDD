package com.madar.madartask.data.local.dao

import androidx.room.*
import com.madar.madartask.data.local.entity.UserEntity
import kotlinx.coroutines.flow.Flow


@Dao
interface UserDao {
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity): Long


    @Query("SELECT * FROM users ORDER BY id DESC")
    fun getAllUsers(): Flow<List<UserEntity>>
    @Query("SELECT * FROM users WHERE id = :id")
    suspend fun getUserById(id: Long): UserEntity?
    @Delete
    suspend fun deleteUser(user: UserEntity)
    
    @Update
    suspend fun updateUser(user: UserEntity)
}