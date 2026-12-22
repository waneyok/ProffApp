package com.example.proffapp.data.repository

import com.example.proffapp.domain.entities.Profile
import com.example.proffapp.domain.repository.ProfileRepository

/**
 * Назначение: Заглушка реализации репозитория профиля
 * Дата: 17-12-26
 * Автор: Участник номер 11
 */
class ProfileRepositoryImpl: ProfileRepository {
    override fun getProfile(): Profile{
        return Profile()
    }
}