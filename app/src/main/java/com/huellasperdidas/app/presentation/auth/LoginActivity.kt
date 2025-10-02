package com.huellasperdidas.app.presentation.auth

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.huellasperdidas.app.databinding.ActivityLoginBinding
import com.huellasperdidas.app.presentation.main.MainActivity
import com.huellasperdidas.app.util.showToast

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupClickListeners()
    }

    private fun setupClickListeners() {
        // Botón Login
        binding.btnLogin.setOnClickListener {
            attemptLogin()
        }

        // Botón Registro
        binding.btnRegister.setOnClickListener {
            attemptRegister()
        }

        // Enter en el campo de contraseña también ejecuta login
        binding.etPassword.setOnEditorActionListener { _, actionId, _ ->
            if (actionId == android.view.inputmethod.EditorInfo.IME_ACTION_DONE) {
                attemptLogin()
                true
            } else {
                false
            }
        }
    }

    private fun attemptLogin() {
        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString()

        if (validateInputs(email, password)) {
            // Mostrar loading
            binding.progressBar.visibility = android.view.View.VISIBLE
            binding.btnLogin.isEnabled = false
            binding.btnRegister.isEnabled = false

            // Simular proceso de login (por ahora sin Firebase)
            binding.root.postDelayed({
                binding.progressBar.visibility = android.view.View.GONE
                binding.btnLogin.isEnabled = true
                binding.btnRegister.isEnabled = true

                showToast("✅ Login exitoso (simulado)")
                goToMainActivity()
            }, 1500)
        }
    }

    private fun attemptRegister() {
        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString()

        if (validateInputs(email, password)) {
            // Mostrar loading
            binding.progressBar.visibility = android.view.View.VISIBLE
            binding.btnLogin.isEnabled = false
            binding.btnRegister.isEnabled = false

            // Simular proceso de registro (por ahora sin Firebase)
            binding.root.postDelayed({
                binding.progressBar.visibility = android.view.View.GONE
                binding.btnLogin.isEnabled = true
                binding.btnRegister.isEnabled = true

                showToast("✅ Registro exitoso (simulado)")
                goToMainActivity()
            }, 1500)
        }
    }

    private fun validateInputs(email: String, password: String): Boolean {
        if (email.isEmpty()) {
            showToast("❌ Por favor ingresa tu email")
            binding.etEmail.requestFocus()
            return false
        }

        if (password.isEmpty()) {
            showToast("❌ Por favor ingresa tu contraseña")
            binding.etPassword.requestFocus()
            return false
        }

        if (password.length < 6) {
            showToast("❌ La contraseña debe tener al menos 6 caracteres")
            binding.etPassword.requestFocus()
            return false
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            showToast("❌ Por favor ingresa un email válido")
            binding.etEmail.requestFocus()
            return false
        }

        return true
    }

    private fun goToMainActivity() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        finish() // Cerramos LoginActivity para que no vuelva atrás
    }
}