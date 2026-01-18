package com.horclotkworkproject.citysightseeingrussia.domain.validation

class ValidateEmailUseCase {
    fun execute(email: String): ValidationResult {
        if (email.isBlank()) {
            return ValidationResult.Invalid("Поле email не может быть пустым.")
        }
        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            return ValidationResult.Invalid("Некорректный формат email.")
        }
        return ValidationResult.Valid
    }
}