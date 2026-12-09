package com.example.proffapp.domain.repository

import com.example.proffapp.domain.entities.GameModel

/**
 * Назначение: Интерфейс для работы с играми
 * Дата создания: 09-12-2026
 * Автор: Романов Иван
 */
interface GameRepository {
    suspend fun createGame(game: GameModel): Result<Unit>
}