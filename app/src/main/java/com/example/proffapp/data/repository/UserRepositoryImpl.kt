package com.example.proffapp.data.repository

import com.example.proffapp.domain.entities.UserEntities
import com.example.proffapp.domain.repository.UserRepository

/**
 * Назначение: Заглушка реализации репозитория
 * Дата: 18-11-26
 * Автор: Романов Иван
 */
class UserRepositoryImpl : UserRepository {
    override fun getUser(): UserEntities {
        return UserEntities()
    }
}