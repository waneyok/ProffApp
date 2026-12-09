package com.example.proffapp.data.repository

import com.example.proffapp.core.logger.AppLogger
import com.example.proffapp.domain.entities.GameModel
import com.example.proffapp.domain.repository.GameRepository
import kotlinx.coroutines.delay

/**
 * Назначение: Имитация отправки данных игр на сервер
 * Дата создания: 09-12-2026
 * Автор: Романов Иван
 */
class GameRepositoryImpl : GameRepository {
    override suspend fun createGame(game: GameModel): Result<Unit>{
        AppLogger.i("GameRepositoryImpl", "Сетевой запрос","Успешно создан")
        delay(1000)
        AppLogger.i("GameRepositoryImpl", "Ответ сервера","Успешно создан")
        return Result.success(Unit)
    }
}