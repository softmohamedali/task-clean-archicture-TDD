package com.madar.madartask.presentation.input

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.madar.madartask.domain.model.Gender
import com.madar.madartask.domain.model.User
import com.madar.madartask.domain.usecase.InsertUserUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class InputUserViewModel @Inject constructor(
    private val insertUserUseCase: InsertUserUseCase
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(InputUserUiState())
    val uiState: StateFlow<InputUserUiState> = _uiState.asStateFlow()
    
    fun updateName(name: String) {
        _uiState.value = _uiState.value.copy(name = name, nameError = null)
    }
    fun updateAge(age: String) {
        _uiState.value = _uiState.value.copy(age = age, ageError = null)
    }
    fun updateJobTitle(jobTitle: String) {
        _uiState.value = _uiState.value.copy(jobTitle = jobTitle, jobTitleError = null)
    }
    
    fun updateGender(gender: Gender) {
        _uiState.value = _uiState.value.copy(gender = gender)
    }
    
    fun saveUser(onSuccess: () -> Unit) {
        val currentState = _uiState.value
        
        // Resset errors
        _uiState.value = currentState.copy(
            nameError = null,
            ageError = null,
            jobTitleError = null,
            isLoading = true
        )
        
        val ageInt = currentState.age.toIntOrNull()
        var hasError = false
        
        if (currentState.name.isBlank()) {
            _uiState.value = _uiState.value.copy(nameError = "Name is required")
            hasError = true
        }
        
        if (ageInt == null || ageInt < 0 || ageInt > 150) {
            _uiState.value = _uiState.value.copy(ageError = "Please enter a valid age (0-150)")
            hasError = true
        }
        
        if (currentState.jobTitle.isBlank()) {
            _uiState.value = _uiState.value.copy(jobTitleError = "Job title is required")
            hasError = true
        }
        
        if (hasError) {
            _uiState.value = _uiState.value.copy(isLoading = false)
            return
        }
        
        viewModelScope.launch {
            val user = User(
                name = currentState.name.trim(),
                age = ageInt!!,
                jobTitle = currentState.jobTitle.trim(),
                gender = currentState.gender
            )
            
            insertUserUseCase(user).fold(
                onSuccess = {
                    _uiState.value = _uiState.value.copy(isLoading = false)
                    clearForm()
                    onSuccess()
                },
                onFailure = { error ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        generalError = error.message ?: "An error occurred"
                    )
                }
            )
        }
    }
    
    private fun clearForm() {
        _uiState.value = InputUserUiState()
    }
    
    fun clearGeneralError() {
        _uiState.value = _uiState.value.copy(generalError = null)
    }
}

data class InputUserUiState(
    val name: String = "",
    val age: String = "",
    val jobTitle: String = "",
    val gender: Gender = Gender.MALE,
    val nameError: String? = null,
    val ageError: String? = null,
    val jobTitleError: String? = null,
    val generalError: String? = null,
    val isLoading: Boolean = false
)