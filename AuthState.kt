package com.horclotkworkproject.citysightseeingrussia.ui.auth

// Упрощенное состояние аутентификации, чтобы отразить отсутствие необходимости в аутентификации
sealed class AuthState {
    object Ready : AuthState()
}
