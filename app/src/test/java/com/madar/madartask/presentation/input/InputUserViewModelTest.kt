package com.madar.madartask.presentation.input

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.madar.madartask.domain.model.Gender
import com.madar.madartask.domain.model.User
import com.madar.madartask.domain.usecase.InsertUserUseCase
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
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
class InputUserViewModelTest {
    
    @get:Rule
    val instantTaskExecutorRule = InstantTaskExecutorRule()
    private val testDispatcher = UnconfinedTestDispatcher()
    private lateinit var insertUserUseCase: InsertUserUseCase
    private lateinit var viewModel: InputUserViewModel
    
    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        insertUserUseCase = mockk()
        viewModel = InputUserViewModel(insertUserUseCase)
    }
    
    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }
    
    @Test
    fun `initial state should be empty`() {
        // Given & When
        val state = viewModel.uiState.value
        
        // Then
        assertEquals("", state.name)
        assertEquals("", state.age)
        assertEquals("", state.jobTitle)
        assertEquals(Gender.MALE, state.gender)
        assertNull(state.nameError)
        assertNull(state.ageError)
        assertNull(state.jobTitleError)
        assertNull(state.generalError)
        assertFalse(state.isLoading)
    }
    
    @Test
    fun `updateName should update name and clear name error`() {
        // Given
        viewModel.uiState.value.copy(nameError = "Some error")
        
        // When
        viewModel.updateName("adel")
        
        // Then
        val state = viewModel.uiState.value
        assertEquals("adel", state.name)
        assertNull(state.nameError)
    }
    
    @Test
    fun `updateAge should update age and clear age error`() {
        // When
        viewModel.updateAge("30")
        
        // Then
        val state = viewModel.uiState.value
        assertEquals("30", state.age)
        assertNull(state.ageError)
    }
    
    @Test
    fun `updateJobTitle should update job title and clear job title error`() {
        // When
        viewModel.updateJobTitle("Software Engineer")
        
        // Then
        val state = viewModel.uiState.value
        assertEquals("Software Engineer", state.jobTitle)
        assertNull(state.jobTitleError)
    }
    
    @Test
    fun `updateGender should update gender`() {
        // When
        viewModel.updateGender(Gender.FEMALE)
        
        // Then
        val state = viewModel.uiState.value
        assertEquals(Gender.FEMALE, state.gender)
    }
    
    @Test
    fun `saveUser with empty name should show name error`() {
        // Given
        var onSuccessCalled = false
        viewModel.updateAge("30")
        viewModel.updateJobTitle("Engineer")
        
        // When
        viewModel.saveUser { onSuccessCalled = true }
        
        // Then
        val state = viewModel.uiState.value
        assertEquals("Name is required", state.nameError)
        assertFalse(state.isLoading)
        assertFalse(onSuccessCalled)
    }
    
    @Test
    fun `saveUser with invalid age should show age error`() {
        // Given
        var onSuccessCalled = false
        viewModel.updateName("John")
        viewModel.updateAge("invalid")
        viewModel.updateJobTitle("Engineer")
        
        // When
        viewModel.saveUser { onSuccessCalled = true }
        
        // Then
        val state = viewModel.uiState.value
        assertEquals("Please enter a valid age (0-150)", state.ageError)
        assertFalse(onSuccessCalled)
    }
    
    @Test
    fun `saveUser with empty job title should show job title error`() {
        // Given
        var onSuccessCalled = false
        viewModel.updateName("John")
        viewModel.updateAge("30")
        
        // When
        viewModel.saveUser { onSuccessCalled = true }
        
        // Then
        val state = viewModel.uiState.value
        assertEquals("Job title is required", state.jobTitleError)
        assertFalse(onSuccessCalled)
    }
    
    @Test
    fun `saveUser with valid data should call use case and clear form on success`() = runTest {
        // Given
        var onSuccessCalled = false
        val expectedUser = User(
            name = "adel",
            age = 30,
            jobTitle = "Software Engineer",
            gender = Gender.MALE
        )
        coEvery { insertUserUseCase(any()) } returns Result.success(1L)
        
        viewModel.updateName("adel")
        viewModel.updateAge("30")
        viewModel.updateJobTitle("Software Engineer")
        
        // When
        viewModel.saveUser { onSuccessCalled = true }
        
        // Then
        coVerify { insertUserUseCase(expectedUser) }
        assertTrue(onSuccessCalled)
        
        // Form should be cleared
        val state = viewModel.uiState.value
        assertEquals("", state.name)
        assertEquals("", state.age)
        assertEquals("", state.jobTitle)
        assertEquals(Gender.MALE, state.gender)
        assertFalse(state.isLoading)
    }
    
    @Test
    fun `saveUser with use case failure should show general error`() = runTest {
        // Given
        var onSuccessCalled = false
        val errorMessage = "Database error"
        coEvery { insertUserUseCase(any()) } returns Result.failure(RuntimeException(errorMessage))
        
        viewModel.updateName("adel")
        viewModel.updateAge("30")
        viewModel.updateJobTitle("Software Engineer")
        
        // When
        viewModel.saveUser { onSuccessCalled = true }
        
        // Then
        val state = viewModel.uiState.value
        assertEquals(errorMessage, state.generalError)
        assertFalse(state.isLoading)
        assertFalse(onSuccessCalled)
    }
    
    @Test
    fun `clearGeneralError should clear general error`() {
        // Given
        viewModel.uiState.value.copy(generalError = "Some error")
        
        // When
        viewModel.clearGeneralError()
        
        // Then
        assertNull(viewModel.uiState.value.generalError)
    }
}