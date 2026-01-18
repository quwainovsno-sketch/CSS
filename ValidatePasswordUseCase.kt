package com.horclotkworkproject.citysightseeingrussia.domain.validation

class ValidatePasswordUseCase {
    fun execute(password: String): ValidationResult {
        if (password.isBlank()) {
            return ValidationResult.Invalid("Поле пароля не может быть пустым.")
        }
        if (password.length < 6) {
            return ValidationResult.Invalid("Пароль должен содержать не менее 6 символов.")
        }
        return ValidationResult.Valid
    }
}