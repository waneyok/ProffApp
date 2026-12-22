package com.example.proffapp.domain.repository

import com.example.proffapp.domain.entities.UserEntities

/**
 * Назначение: Интерфейс репозитория авторизации
 * Дата: 18-11-26
 * Автор: Романов Иван
 */
interface UserRepository{
    fun getUser(): UserEntities
}