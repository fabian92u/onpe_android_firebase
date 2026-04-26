package com.example.onpefirebase.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import com.example.onpefirebase.R
import com.example.onpefirebase.databinding.ActivityLoginBinding
import com.example.onpefirebase.utils.FirebaseUtils
import com.example.onpefirebase.utils.navigateAndClear
import com.example.onpefirebase.utils.showToast

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener { loginUser() }
        binding.tvGoRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }

    override fun onStart() {
        super.onStart()
        if (FirebaseUtils.auth.currentUser != null) {
            navigateAndClear(HomeActivity::class.java)
        }
    }

    private fun loginUser() {
        val email = binding.etEmail.text?.toString().orEmpty().trim()
        val password = binding.etPassword.text?.toString().orEmpty().trim()

        if (email.isEmpty() || password.isEmpty()) {
            showToast(getString(R.string.error_empty_fields))
            return
        }

        setLoading(true)
        FirebaseUtils.auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                setLoading(false)
                if (task.isSuccessful) {
                    showToast(getString(R.string.login_success))
                    navigateAndClear(HomeActivity::class.java)
                } else {
                    showToast(task.exception?.localizedMessage ?: getString(R.string.login_error))
                }
            }
    }

    private fun setLoading(isLoading: Boolean) {
        binding.progressBar.isVisible = isLoading
        binding.btnLogin.isEnabled = !isLoading
        binding.tvGoRegister.isEnabled = !isLoading
    }
}
