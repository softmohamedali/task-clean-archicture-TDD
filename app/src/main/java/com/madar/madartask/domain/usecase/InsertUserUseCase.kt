package com.madar.madartask.domain.usecase
import com.madar.madartask.domain.model.User
import com.madar.madartask.domain.repository.UserRepository
import javax.inject.Inject


class InsertUserUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    suspend operator fun invoke(user: User): Result<Long> {
        return try {
            // Business logic validation
            if (user.name.isBlank()) {
                return Result.failure(
                    IllegalArgumentException("Name cannot be empty")
                )
            }
            if (user.age < 0 || user.age > 150) {
                return Result.failure(
                    IllegalArgumentException("Age must be between 0 and 150")
                )

            }
            if (user.jobTitle.isBlank()) {
                return Result.failure(
                    IllegalArgumentException("Job title cannot be empty")
                )
            }
            
            val userId = userRepository.insertUser(user)
            Result.success(userId)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}