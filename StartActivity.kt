package com.horclotkworkproject.citysightseeingrussia

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity

class StartActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Сразу переходим к главному экрану приложения
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish()
    }
}
