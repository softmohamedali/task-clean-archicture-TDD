package com.madar.madartask.domain.usecase

import com.madar.madartask.domain.model.Gender
import com.madar.madartask.domain.model.User
import com.madar.madartask.domain.repository.UserRepository
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals

class GetAllUsersUseCaseTest {
    
    private lateinit var userRepository: UserRepository
    private lateinit var getAllUsersUseCase: GetAllUsersUseCase
    
    @Before
    fun setup() {
        userRepository = mockk()
        getAllUsersUseCase = GetAllUsersUseCase(userRepository)
    }
    
    @Test
    fun `invoke should return flow of users from repository`() = runTest {
        // Given
        val users = listOf(
            User(1, "moali", 30, "Software Engineer", Gender.MALE),
            User(2, "adel", 25, "Designer", Gender.FEMALE)
        )
        every { userRepository.getAllUsers() } returns flowOf(users)
        
        // When
        val result = getAllUsersUseCase().toList()
        
        // Then
        assertEquals(1, result.size)
        assertEquals(users, result[0])
        verify { userRepository.getAllUsers() }
    }
    
    @Test
    fun `invoke should return empty flow when no users exist`() = runTest {
        // Given
        every { userRepository.getAllUsers() } returns flowOf(emptyList())
        
        // When
        val result = getAllUsersUseCase().toList()
        
        // Then
        assertEquals(1, result.size)
        assertEquals(emptyList(), result[0])
    }
}