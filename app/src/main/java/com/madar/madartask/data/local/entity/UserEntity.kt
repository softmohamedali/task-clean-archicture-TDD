package com.madar.madartask.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.madar.madartask.domain.model.Gender
import com.madar.madartask.domain.model.User


@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val age: Int,
    val jobTitle: String,
    val gender: String
)


fun UserEntity.toDomainModel(): User {
    return User(
        id = id,
        name = name,
        age = age,
        jobTitle = jobTitle,
        gender = Gender.valueOf(gender)
    )
}

fun User.toEntity(): UserEntity {
    return UserEntity(
        id = id,
        name = name,
        age = age,
        jobTitle = jobTitle,
        gender = gender.name
    )
}