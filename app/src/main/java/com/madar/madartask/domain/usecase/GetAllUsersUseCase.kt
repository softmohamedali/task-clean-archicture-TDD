package com.madar.madartask.domain.usecase

import com.madar.madartask.domain.model.User
import com.madar.madartask.domain.repository.UserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
class GetAllUsersUseCase @Inject constructor(
    private val userRepository: UserRepository
) {
    operator fun invoke(): Flow<List<User>> {
        return userRepository.getAllUsers()
    }
}