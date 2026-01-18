package com.horclotkworkproject.citysightseeingrussia.ui.auth

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.horclotkworkproject.citysightseeingrussia.MainActivity

class AuthActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Система регистрации/входа удалена, немедленно перенаправляем в MainActivity
        val intent = Intent(this, MainActivity::class.java).apply {
            // Флаги для очистки стека и гарантии, что MainActivity станет новой корневой активностью
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        }
        startActivity(intent)
        finish()
    }
}
