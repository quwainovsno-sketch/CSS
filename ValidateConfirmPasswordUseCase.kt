package com.horclotkworkproject.citysightseeingrussia.domain.validation

class ValidateConfirmPasswordUseCase {
    fun execute(password: String, confirmPassword: String): ValidationResult {
        if (password != confirmPassword) {
            return ValidationResult.Invalid("Пароли не совпадают.")
        }
        return ValidationResult.Valid
    }
}