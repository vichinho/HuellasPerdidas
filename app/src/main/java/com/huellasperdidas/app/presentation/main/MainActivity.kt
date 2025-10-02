package com.huellasperdidas.app.presentation.main

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.huellasperdidas.app.databinding.ActivityMainBinding
import com.huellasperdidas.app.presentation.auth.LoginActivity
import com.huellasperdidas.app.util.showToast

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var auth: FirebaseAuth

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupFirebase()
        setupUI()
        setupClickListeners()
    }

    private fun setupFirebase() {
        auth = FirebaseAuth.getInstance()
        val currentUser = auth.currentUser

        Log.d("HuellasPerdidas", "Usuario: ${currentUser?.email ?: "No logueado"}")
    }

    private fun setupUI() {
        val currentUser = auth.currentUser

        if (currentUser != null) {
            // Usuario logueado
            binding.tvTitle.text = "¡Bienvenido a Huellas Perdidas!"
            binding.tvMessage.text = """
                ✅ Sesión activa
                👤 Usuario: ${currentUser.email ?: "No especificado"}
                🏠 Esta será la pantalla principal de la app
                
                Toca para ver las funcionalidades
            """.trimIndent()
        } else {
            // Usuario no logueado
            binding.tvTitle.text = "Huellas Perdidas 🐾"
            binding.tvMessage.text = """
                🔐 No hay sesión activa
                
                Toca aquí para:
                • Iniciar Sesión
                • Registrarte
                • Continuar como invitado
                
                Estado: App en desarrollo
            """.trimIndent()
        }
    }

    private fun setupClickListeners() {
        binding.tvMessage.setOnClickListener {
            val currentUser = auth.currentUser

            if (currentUser != null) {
                // Usuario logueado - mostrar opciones
                showToast("Pronto aquí estarán los reportes de mascotas")
            } else {
                // Usuario no logueado - ir al login
                goToLogin()
            }
        }

        binding.tvTitle.setOnClickListener {
            showToast("Huellas Perdidas - En desarrollo")
        }
    }

    private fun goToLogin() {
        val intent = Intent(this, LoginActivity::class.java)
        startActivity(intent)
    }
}