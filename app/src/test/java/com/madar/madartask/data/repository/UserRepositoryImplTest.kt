package com.madar.madartask.data.repository

import com.madar.madartask.data.local.dao.UserDao
import com.madar.madartask.data.local.entity.UserEntity
import com.madar.madartask.domain.model.Gender
import com.madar.madartask.domain.model.User
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class UserRepositoryImplTest {
    
    private lateinit var userDao: UserDao
    private lateinit var repository: UserRepositoryImpl
    
    @Before
    fun setup() {
        userDao = mockk()
        repository = UserRepositoryImpl(userDao)
    }
    
    @Test
    fun `insertUser should call dao and return user id`() = runTest {
        // Given
        val user = User(0, "mohamed ali", 30, "mobile developer", Gender.MALE)
        val expectedId = 1L
        val userEntity = UserEntity(0, "mohamed ali", 30, "mobile developer", "MALE")
        coEvery { userDao.insertUser(userEntity) } returns expectedId
        
        // When
        val result = repository.insertUser(user)
        
        // Then
        assertEquals(expectedId, result)
        coVerify { userDao.insertUser(userEntity) }
    }
    
    @Test
    fun `getAllUsers should return mapped domain models`() = runTest {
        // Given
        val userEntities = listOf(
            UserEntity(1, "moali", 30, "mobile developer", "MALE"),
            UserEntity(2, "adel", 25, "Designer", "FEMALE")
        )
        val expectedUsers = listOf(
            User(1, "moali", 30, "mobile developer", Gender.MALE),
            User(2, "adel", 25, "Designer", Gender.FEMALE)
        )
        every { userDao.getAllUsers() } returns flowOf(userEntities)
        
        // When
        val result = repository.getAllUsers().toList()
        
        // Then
        assertEquals(1, result.size)
        assertEquals(expectedUsers, result[0])
    }
    
    @Test
    fun `getUserById should return mapped domain model when user exists`() = runTest {
        // Given
        val userId = 1L
        val userEntity = UserEntity(1, "moali", 30, "Software Engineer", "MALE")
        val expectedUser = User(1, "moali", 30, "Software Engineer", Gender.MALE)
        coEvery { userDao.getUserById(userId) } returns userEntity
        
        // When
        val result = repository.getUserById(userId)
        
        // Then
        assertEquals(expectedUser, result)
        coVerify { userDao.getUserById(userId) }
    }
    
    @Test
    fun `getUserById should return null when user does not exist`() = runTest {
        // Given
        val userId = 1L
        coEvery { userDao.getUserById(userId) } returns null
        
        // When
        val result = repository.getUserById(userId)
        
        // Then
        assertNull(result)
    }
    
    @Test
    fun `deleteUser should call dao with mapped entity`() = runTest {
        // Given
        val user = User(1, "moali", 30, "Software Engineer", Gender.MALE)
        val userEntity = UserEntity(1, "moali", 30, "Software Engineer", "MALE")
        coEvery { userDao.deleteUser(userEntity) } returns Unit
        
        // When
        repository.deleteUser(user)
        
        // Then
        coVerify { userDao.deleteUser(userEntity) }
    }
    
    @Test
    fun `updateUser should call dao with mapped entity`() = runTest {
        // Given
        val user = User(1, "moali", 30, "Software Engineer", Gender.MALE)
        val userEntity = UserEntity(1, "moali", 30, "Software Engineer", "MALE")
        coEvery { userDao.updateUser(userEntity) } returns Unit
        
        // When
        repository.updateUser(user)
        
        // Then
        coVerify { userDao.updateUser(userEntity) }
    }
}