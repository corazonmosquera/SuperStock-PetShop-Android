package com.example.superstock

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val registerLink = findViewById<TextView>(R.id.tv_register_link)

        // Configurar el click para ir a la pantalla de Registro
        registerLink.setOnClickListener {
            val intent = Intent(this, RegistroActivity::class.java)
            startActivity(intent)
        }

        // Aquí se configuraría la acción del botón de login para ir a PerfilActivity, por ejemplo
        // findViewById<Button>(R.id.btn_login).setOnClickListener {
        //     startActivity(Intent(this, PerfilActivity::class.java))
        // }
    }
}