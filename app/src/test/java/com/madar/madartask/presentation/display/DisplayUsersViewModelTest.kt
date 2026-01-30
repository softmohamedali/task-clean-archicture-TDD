package com.madar.madartask.presentation.display

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.madar.madartask.domain.model.Gender
import com.madar.madartask.domain.model.User
import com.madar.madartask.domain.usecase.GetAllUsersUseCase
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.*
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class DisplayUsersViewModelTest {
    
    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()
    private val testDispatcher = UnconfinedTestDispatcher()
    private lateinit var getAllUsersUseCase: GetAllUsersUseCase
    private lateinit var viewModel: DisplayUsersViewModel
    
    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        getAllUsersUseCase = mockk()
    }
    
    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }
    
    @Test
    fun `init should load users successfully`() = runTest {
        // Given
        val users = listOf(
            User(1, "mostafa", 30, "Software Engineer", Gender.MALE),
            User(2, "adel", 25, "Designer", Gender.FEMALE)
        )
        every { getAllUsersUseCase() } returns flowOf(users)
        
        // When
        viewModel = DisplayUsersViewModel(getAllUsersUseCase)
        
        // Then
        val state = viewModel.uiState.value
        assertEquals(users, state.users)
        assertFalse(state.isLoading)
        assertNull(state.error)
        verify { getAllUsersUseCase() }
    }
    
    @Test
    fun `init should handle empty user list`() = runTest {
        // Given
        every { getAllUsersUseCase() } returns flowOf(emptyList())
        
        // When
        viewModel = DisplayUsersViewModel(getAllUsersUseCase)
        
        // Then
        val state = viewModel.uiState.value
        assertEquals(emptyList(), state.users)
        assertFalse(state.isLoading)
        assertNull(state.error)
    }
    
    @Test
    fun `init should handle error from use case`() = runTest {
        // Given
        val errorMessage = "Database error"
        every { getAllUsersUseCase() } returns flow { 
            throw RuntimeException(errorMessage) 
        }
        
        // When
        viewModel = DisplayUsersViewModel(getAllUsersUseCase)
        
        // Then
        val state = viewModel.uiState.value
        assertEquals(emptyList(), state.users)
        assertFalse(state.isLoading)
        assertEquals(errorMessage, state.error)
    }
    
    @Test
    fun `refresh should reload users`() = runTest {
        // Given
        val initialUsers = listOf(
            User(1, "mostafa", 30, "Software Engineer", Gender.MALE)
        )
        val refreshedUsers = listOf(
            User(1, "mostafa", 30, "Software Engineer", Gender.MALE),
            User(2, "adel", 25, "Designer", Gender.FEMALE)
        )
        
        every { getAllUsersUseCase() } returns flowOf(initialUsers) andThen flowOf(refreshedUsers)
        
        viewModel = DisplayUsersViewModel(getAllUsersUseCase)
        
        // When
        viewModel.refresh()
        
        // Then
        val state = viewModel.uiState.value
        assertEquals(refreshedUsers, state.users)
        assertFalse(state.isLoading)
        assertNull(state.error)
        verify(exactly = 2) { getAllUsersUseCase() }
    }
    
    @Test
    fun `clearError should clear error state`() = runTest {
        // Given
        every { getAllUsersUseCase() } returns flow { 
            throw RuntimeException("Error") 
        }
        viewModel = DisplayUsersViewModel(getAllUsersUseCase)
        
        // When
        viewModel.clearError()
        
        // Then
        assertNull(viewModel.uiState.value.error)
    }
}