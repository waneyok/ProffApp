package com.example.proffapp.domain.usecases

/**
 * Назначение: Клиентская валидация полей авторизации и регистрации (Single Responsibility: проверка корректности ввода)
 * Дата: 30-11-2026
 * Автор: Романов Иван
 */
class AuthValidator {

    private val emailRegex = Regex("^[a-z0-9]+@[a-z0-9]+\\.[a-z]{2,}$")

    fun validateEmail(email: String): String? {
        if (email.isBlank()) {
            return "Введите email"
        }
        if (!emailRegex.matches(email)) {
            return "Неверный формат (нужно name@domain.ru)"
        }
        return null
    }

    fun validatePassword(password: String): String? {
        if (password.isBlank()) {
            return "Введите пароль"
        }
        if (password.length < 6) {
            return "Пароль должен быть не короче 6 символов"
        }
        return null
    }

    fun validateConfirmPassword(password: String, confirmPassword: String): String? {
        if (confirmPassword.isBlank()) {
            return "Повторите пароль"
        }
        if (password != confirmPassword) {
            return "Пароли не совпадают"
        }
        return null
    }

    fun validateRequired(value: String, fieldName: String): String? {
        if (value.isBlank()) {
            return "Заполните поле «$fieldName»"
        }
        return null
    }
}