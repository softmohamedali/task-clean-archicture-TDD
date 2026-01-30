package com.madar.madartask.integration

import com.madar.madartask.data.local.dao.UserDao
import com.madar.madartask.data.repository.UserRepositoryImpl
import com.madar.madartask.domain.model.Gender
import com.madar.madartask.domain.model.User
import com.madar.madartask.domain.usecase.GetAllUsersUseCase
import com.madar.madartask.domain.usecase.InsertUserUseCase
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class UserFlowIntegrationTest {
    
    private lateinit var userDao: UserDao
    private lateinit var repository: UserRepositoryImpl
    private lateinit var insertUserUseCase: InsertUserUseCase
    private lateinit var getAllUsersUseCase: GetAllUsersUseCase
    
    @Before
    fun setup() {
        userDao = mockk()
        repository = UserRepositoryImpl(userDao)
        insertUserUseCase = InsertUserUseCase(repository)
        getAllUsersUseCase = GetAllUsersUseCase(repository)
    }
    
    @Test
    fun `complete user flow - insert and retrieve users`() = runTest {
        // Given - Sample users to insert
        val user1 = User(
            name = "moali",
            age = 30,
            jobTitle = "Software Engineer",
            gender = Gender.MALE
        )
        
        val user2 = User(
            name = "adel",
            age = 25,
            jobTitle = "UI/UX Designer",
            gender = Gender.FEMALE
        )
        
        val user3 = User(
            name = "mostafa",
            age = 28,
            jobTitle = "Product Manager",
            gender = Gender.OTHER
        )
        
        // Mock DAO responses
        coEvery { userDao.insertUser(any()) } returnsMany listOf(1L, 2L, 3L)
        every { userDao.getAllUsers() } returns flowOf(
            listOf(
                // Simulate Room entities (in reverse order as per DAO query)
                com.madar.madartask.data.local.entity.UserEntity(3, "mostafa", 28, "Product Manager", "OTHER"),
                com.madar.madartask.data.local.entity.UserEntity(2, "adel", 25, "UI/UX Designer", "FEMALE"),
                com.madar.madartask.data.local.entity.UserEntity(1, "moali", 30, "Software Engineer", "MALE")
            )
        )
        
        // When - Insert users
        val result1 = insertUserUseCase(user1)
        val result2 = insertUserUseCase(user2)
        val result3 = insertUserUseCase(user3)
        
        // Then - All insertions should succeed
        assertTrue(result1.isSuccess)
        assertTrue(result2.isSuccess)
        assertTrue(result3.isSuccess)
        assertEquals(1L, result1.getOrNull())
        assertEquals(2L, result2.getOrNull())
        assertEquals(3L, result3.getOrNull())
        
        // When - Retrieve all users
        val allUsers = getAllUsersUseCase().first()
        
        // Then - Should get all users in correct order (newest first)
        assertEquals(3, allUsers.size)
        
        // Verify user details
        assertEquals("mostafa", allUsers[0].name)
        assertEquals(28, allUsers[0].age)
        assertEquals("Product Manager", allUsers[0].jobTitle)
        assertEquals(Gender.OTHER, allUsers[0].gender)
        
        assertEquals("adel", allUsers[1].name)
        assertEquals(25, allUsers[1].age)
        assertEquals("UI/UX Designer", allUsers[1].jobTitle)
        assertEquals(Gender.FEMALE, allUsers[1].gender)
        
        assertEquals("moali", allUsers[2].name)
        assertEquals(30, allUsers[2].age)
        assertEquals("Software Engineer", allUsers[2].jobTitle)
        assertEquals(Gender.MALE, allUsers[2].gender)
    }
    
    @Test
    fun `user validation flow - invalid inputs should fail`() = runTest {
        // Given - Invalid users
        val userWithEmptyName = User(
            name = "",
            age = 30,
            jobTitle = "Engineer",
            gender = Gender.MALE
        )
        
        val userWithInvalidAge = User(
            name = "moali",
            age = -5,
            jobTitle = "Engineer",
            gender = Gender.MALE
        )
        
        val userWithEmptyJobTitle = User(
            name = "moali",
            age = 30,
            jobTitle = "",
            gender = Gender.MALE
        )
        
        // When - Try to insert invalid users
        val result1 = insertUserUseCase(userWithEmptyName)
        val result2 = insertUserUseCase(userWithInvalidAge)
        val result3 = insertUserUseCase(userWithEmptyJobTitle)
        
        // Then - All should fail with appropriate error messages
        assertTrue(result1.isFailure)
        assertEquals("Name cannot be empty", result1.exceptionOrNull()?.message)
        
        assertTrue(result2.isFailure)
        assertEquals("Age must be between 0 and 150", result2.exceptionOrNull()?.message)
        
        assertTrue(result3.isFailure)
        assertEquals("Job title cannot be empty", result3.exceptionOrNull()?.message)
    }
}