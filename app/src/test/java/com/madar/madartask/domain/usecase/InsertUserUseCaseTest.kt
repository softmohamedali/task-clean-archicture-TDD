package com.madar.madartask.domain.usecase

import com.madar.madartask.domain.model.Gender
import com.madar.madartask.domain.model.User
import com.madar.madartask.domain.repository.UserRepository
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue
class InsertUserUseCaseTest {
    
    private lateinit var userRepository: UserRepository
    private lateinit var insertUserUseCase: InsertUserUseCase
    
    @Before
    fun setup() {
        userRepository = mockk()
        insertUserUseCase = InsertUserUseCase(userRepository)
    }
    
    @Test
    fun `invoke with valid user should return success`() = runTest {
        // Given
        val user = User(
            name = "moali",
            age = 30,
            jobTitle = "Software Engineer",
            gender = Gender.MALE
        )
        val expectedUserId = 1L
        coEvery { userRepository.insertUser(user) } returns expectedUserId
        
        // When
        val result = insertUserUseCase(user)
        
        // Then
        assertTrue(result.isSuccess)
        assertEquals(expectedUserId, result.getOrNull())
        coVerify { userRepository.insertUser(user) }
    }
    
    @Test
    fun `invoke with empty name should return failure`() = runTest {
        // Given
        val user = User(
            name = "",
            age = 30,
            jobTitle = "Software Engineer",
            gender = Gender.MALE
        )
        
        // When
        val result = insertUserUseCase(user)
        
        // Then
        assertTrue(result.isFailure)
        assertEquals("Name cannot be empty", result.exceptionOrNull()?.message)
        coVerify(exactly = 0) { userRepository.insertUser(any()) }
    }
    
    @Test
    fun `invoke with blank name should return failure`() = runTest {
        // Given
        val user = User(
            name = "   ",
            age = 30,
            jobTitle = "Software Engineer",
            gender = Gender.MALE
        )
        
        // When
        val result = insertUserUseCase(user)
        
        // Then
        assertTrue(result.isFailure)
        assertEquals("Name cannot be empty", result.exceptionOrNull()?.message)
    }
    
    @Test
    fun `invoke with negative age should return failure`() = runTest {
        // Given
        val user = User(
            name = "moali",
            age = -1,
            jobTitle = "Software Engineer",
            gender = Gender.MALE
        )
        
        // When
        val result = insertUserUseCase(user)
        
        // Then
        assertTrue(result.isFailure)
        assertEquals("Age must be between 0 and 150", result.exceptionOrNull()?.message)
    }
    
    @Test
    fun `invoke with age over 150 should return failure`() = runTest {
        // Given
        val user = User(
            name = "moali",
            age = 151,
            jobTitle = "Software Engineer",
            gender = Gender.MALE
        )
        
        // When
        val result = insertUserUseCase(user)
        
        // Then
        assertTrue(result.isFailure)
        assertEquals("Age must be between 0 and 150", result.exceptionOrNull()?.message)
    }
    
    @Test
    fun `invoke with empty job title should return failure`() = runTest {
        // Given
        val user = User(
            name = "moali",
            age = 30,
            jobTitle = "",
            gender = Gender.MALE
        )
        
        // When
        val result = insertUserUseCase(user)
        
        // Then
        assertTrue(result.isFailure)
        assertEquals("Job title cannot be empty", result.exceptionOrNull()?.message)
    }
    
    @Test
    fun `invoke with repository exception should return failure`() = runTest {
        // Given
        val user = User(
            name = "moali",
            age = 30,
            jobTitle = "Software Engineer",
            gender = Gender.MALE
        )
        val exception = RuntimeException("Database error")
        coEvery { userRepository.insertUser(user) } throws exception
        
        // When
        val result = insertUserUseCase(user)
        
        // Then
        assertTrue(result.isFailure)
        assertEquals(exception, result.exceptionOrNull())
    }
}