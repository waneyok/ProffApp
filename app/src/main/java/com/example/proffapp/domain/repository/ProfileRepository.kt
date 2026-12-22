package com.example.proffapp.domain.repository

import com.example.proffapp.domain.entities.Profile

/**
 * Назначение: Договор данных профиля
 * Дата: 17-12-26
 * Автор: Романов Иван
 */
interface ProfileRepository {
    fun getProfile(): Profile
}