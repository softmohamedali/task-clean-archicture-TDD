package com.madar.madartask.data.repository

import com.madar.madartask.data.local.dao.UserDao
import com.madar.madartask.data.local.entity.toDomainModel
import com.madar.madartask.data.local.entity.toEntity
import com.madar.madartask.domain.model.User
import com.madar.madartask.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class UserRepositoryImpl @Inject constructor(
    private val userDao: UserDao
) : UserRepository {
    
    override suspend fun insertUser(user: User): Long {
        return userDao.insertUser(user.toEntity())
    }
    
    override fun getAllUsers(): Flow<List<User>> {
        return userDao.getAllUsers().map { entities ->
            entities.map { it.toDomainModel() }
        }
    }
    override suspend fun getUserById(id: Long): User? {
        return userDao.getUserById(id)?.toDomainModel()
    }
    
    override suspend fun deleteUser(user: User) {
        userDao.deleteUser(user.toEntity())
    }
    
    override suspend fun updateUser(user: User) {
        userDao.updateUser(user.toEntity())
    }
}