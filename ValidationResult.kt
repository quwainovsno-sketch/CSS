package com.horclotkworkproject.citysightseeingrussia.domain.validation

sealed class ValidationResult {
    object Valid : ValidationResult()
    data class Invalid(val message: String) : ValidationResult()
}