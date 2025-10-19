package com.example.superstock

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class PerfilActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Asegúrate de que el layout 'activity_perfil' exista
        setContentView(R.layout.activity_perfil)

        // Esto requiere que el ID 'btn_logout' exista en activity_perfil.xml
        val logoutButton = findViewById<Button>(R.id.btn_logout)

        // Navegar a Login al cerrar sesión
        logoutButton.setOnClickListener {
            val intent = Intent(this, LoginActivity::class.java)
            // Esto asegura que el usuario no pueda volver al perfil
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }
}