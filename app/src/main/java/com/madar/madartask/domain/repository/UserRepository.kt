package com.madar.madartask.domain.repository
import com.madar.madartask.domain.model.User
import kotlinx.coroutines.flow.Flow

interface UserRepository {
    suspend fun insertUser(user: User): Long
    fun getAllUsers(): Flow<List<User>>
    suspend fun getUserById(id: Long): User?
    suspend fun deleteUser(user: User)
    suspend fun updateUser(user: User)
}