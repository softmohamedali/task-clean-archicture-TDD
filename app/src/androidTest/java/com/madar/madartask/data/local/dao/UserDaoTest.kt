package com.madar.madartask.data.local.dao

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.madar.madartask.data.local.database.UserDatabase
import com.madar.madartask.data.local.entity.UserEntity
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import kotlin.test.assertEquals
import kotlin.test.assertNull


@RunWith(AndroidJUnit4::class)
class UserDaoTest {
    
    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()
    
    private lateinit var database: UserDatabase
    private lateinit var userDao: UserDao
    
    @Before
    fun setup() {
        database = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            UserDatabase::class.java
        ).allowMainThreadQueries().build()
        
        userDao = database.userDao()
    }
    
    @After
    fun tearDown() {
        database.close()
    }
    
    @Test
    fun insertUser_shouldReturnUserId() = runTest {
        // Given
        val user = UserEntity(
            name = "John Doe",
            age = 30,
            jobTitle = "Software Engineer",
            gender = "MALE"
        )
        
        // When
        val userId = userDao.insertUser(user)
        
        // Then
        assertEquals(1L, userId)
    }
    
    @Test
    fun getAllUsers_shouldReturnAllUsersOrderedByIdDesc() = runTest {
        // Given
        val user1 = UserEntity(name = "John Doe", age = 30, jobTitle = "Engineer", gender = "MALE")
        val user2 = UserEntity(name = "Jane Smith", age = 25, jobTitle = "Designer", gender = "FEMALE")
        
        val id1 = userDao.insertUser(user1)
        val id2 = userDao.insertUser(user2)
        
        // When
        val users = userDao.getAllUsers().first()
        
        // Then
        assertEquals(2, users.size)
        assertEquals(id2, users[0].id) // Should be ordered by id DESC
        assertEquals(id1, users[1].id)
        assertEquals("Jane Smith", users[0].name)
        assertEquals("John Doe", users[1].name)
    }
    
    @Test
    fun getUserById_shouldReturnUserWhenExists() = runTest {
        // Given
        val user = UserEntity(name = "John Doe", age = 30, jobTitle = "Engineer", gender = "MALE")
        val userId = userDao.insertUser(user)
        
        // When
        val retrievedUser = userDao.getUserById(userId)
        
        // Then
        assertEquals(userId, retrievedUser?.id)
        assertEquals("John Doe", retrievedUser?.name)
        assertEquals(30, retrievedUser?.age)
        assertEquals("Engineer", retrievedUser?.jobTitle)
        assertEquals("MALE", retrievedUser?.gender)
    }
    
    @Test
    fun getUserById_shouldReturnNullWhenNotExists() = runTest {
        // When
        val retrievedUser = userDao.getUserById(999L)
        
        // Then
        assertNull(retrievedUser)
    }
    
    @Test
    fun deleteUser_shouldRemoveUserFromDatabase() = runTest {
        // Given
        val user = UserEntity(name = "John Doe", age = 30, jobTitle = "Engineer", gender = "MALE")
        val userId = userDao.insertUser(user)
        val insertedUser = userDao.getUserById(userId)!!
        
        // When
        userDao.deleteUser(insertedUser)
        
        // Then
        val deletedUser = userDao.getUserById(userId)
        assertNull(deletedUser)
        
        val allUsers = userDao.getAllUsers().first()
        assertEquals(0, allUsers.size)
    }
    
    @Test
    fun updateUser_shouldModifyExistingUser() = runTest {
        // Given
        val user = UserEntity(name = "John Doe", age = 30, jobTitle = "Engineer", gender = "MALE")
        val userId = userDao.insertUser(user)
        val insertedUser = userDao.getUserById(userId)!!
        
        val updatedUser = insertedUser.copy(
            name = "John Smith",
            age = 31,
            jobTitle = "Senior Engineer"
        )
        
        // When
        userDao.updateUser(updatedUser)
        
        // Then
        val retrievedUser = userDao.getUserById(userId)
        assertEquals("John Smith", retrievedUser?.name)
        assertEquals(31, retrievedUser?.age)
        assertEquals("Senior Engineer", retrievedUser?.jobTitle)
        assertEquals("MALE", retrievedUser?.gender) // Should remain unchanged
    }
    
    @Test
    fun insertUser_withConflict_shouldReplace() = runTest {
        // Given
        val user1 = UserEntity(id = 1, name = "John Doe", age = 30, jobTitle = "Engineer", gender = "MALE")
        val user2 = UserEntity(id = 1, name = "Jane Smith", age = 25, jobTitle = "Designer", gender = "FEMALE")
        
        // When
        userDao.insertUser(user1)
        userDao.insertUser(user2) // Should replace user1
        
        // Then
        val retrievedUser = userDao.getUserById(1L)
        assertEquals("Jane Smith", retrievedUser?.name)
        assertEquals(25, retrievedUser?.age)
        
        val allUsers = userDao.getAllUsers().first()
        assertEquals(1, allUsers.size) // Should only have one user
    }
}