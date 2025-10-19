package com.example.superstock

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class RegistroActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_registro)

        val loginLink = findViewById<TextView>(R.id.tv_login_link)
        val registerButton = findViewById<Button>(R.id.btn_registro)

        // 1. Navegación de vuelta al Login
        loginLink.setOnClickListener {
            // Cierra esta activity y regresa a la anterior (LoginActivity)
            finish()
        }

        // 2. Simular Registro exitoso (Navegar a Perfil)
        registerButton.setOnClickListener {
            val intent = Intent(this, PerfilActivity::class.java)
            // Limpia la pila para que el usuario no pueda volver al registro con 'atrás'
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }
}