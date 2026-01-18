package com.horclotkworkproject.citysightseeingrussia.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

// Фабрика больше не нужна, так как AuthViewModel полностью очищен.
class AuthViewModelFactory : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        // Эта фабрика больше не должна вызываться, но для безопасности
        // вернем пустой AuthViewModel, если это произойдет.
        if (modelClass.isAssignableFrom(AuthViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AuthViewModel() as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
