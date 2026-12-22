package com.example.proffapp.domain.usecase

/**
 * Назначение: Клиентская валидация полей авторизации и регистрации
 * Дата: 22-12-2026
 * Автор: Участник №11
 */
class AuthValidator {
    private val emailRegex = Regex("[a-z0-9]+@[a-z0-9]+\\.ru")

    fun validateEmail(email: String): String? {
        if (email.isBlank()) {
            return "Введите почту"
        }
        if (!emailRegex.matches(email)) {
            return "Неверный формат (нужно name@domain.ru)"
        }
        return null
    }
    fun validatePassword(pass: String): String? {
        if(pass.isBlank()){
            return "Введите пароль"
        }
        if(pass.length < 6){
            return "Пароль должен быть не короче 6 символов"
        }
        return null
    }
    
}