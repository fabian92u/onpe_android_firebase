package com.example.onpefirebase.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import com.example.onpefirebase.R
import com.example.onpefirebase.databinding.ActivityRegisterBinding
import com.example.onpefirebase.utils.FirebaseUtils
import com.example.onpefirebase.utils.navigateAndClear
import com.example.onpefirebase.utils.showToast

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.setNavigationOnClickListener { finish() }
        binding.btnRegister.setOnClickListener { registerUser() }
        binding.tvGoLogin.setOnClickListener { finish() }
    }

    private fun registerUser() {
        val email = binding.etEmail.text?.toString().orEmpty().trim()
        val password = binding.etPassword.text?.toString().orEmpty().trim()
        val confirmPassword = binding.etConfirmPassword.text?.toString().orEmpty().trim()

        when {
            email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty() -> {
                showToast(getString(R.string.error_empty_fields))
                return
            }

            password != confirmPassword -> {
                showToast(getString(R.string.error_password_match))
                return
            }
        }

        setLoading(true)
        FirebaseUtils.auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->
                setLoading(false)
                if (task.isSuccessful) {
                    showToast(getString(R.string.register_success))
                    navigateAndClear(HomeActivity::class.java)
                } else {
                    showToast(task.exception?.localizedMessage ?: getString(R.string.register_error))
                }
            }
    }

    private fun setLoading(isLoading: Boolean) {
        binding.progressBar.isVisible = isLoading
        binding.btnRegister.isEnabled = !isLoading
        binding.tvGoLogin.isEnabled = !isLoading
    }
}
