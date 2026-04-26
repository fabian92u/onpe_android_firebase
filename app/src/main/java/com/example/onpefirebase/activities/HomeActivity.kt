package com.example.onpefirebase.activities

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.onpefirebase.R
import com.example.onpefirebase.databinding.ActivityHomeBinding
import com.example.onpefirebase.utils.FirebaseUtils
import com.example.onpefirebase.utils.navigateAndClear

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.tvWelcomeEmail.text = getString(
            R.string.welcome_user,
            FirebaseUtils.auth.currentUser?.email ?: getString(R.string.default_user)
        )

        binding.cardConsulta.setOnClickListener {
            startActivity(Intent(this, ConsultaElectorActivity::class.java))
        }

        binding.cardComunicados.setOnClickListener {
            startActivity(Intent(this, ComunicadosActivity::class.java))
        }

        binding.cardResultados.setOnClickListener {
            startActivity(Intent(this, ResultadosActivity::class.java))
        }

        binding.btnLogout.setOnClickListener {
            FirebaseUtils.auth.signOut()
            navigateAndClear(LoginActivity::class.java)
        }
    }

    override fun onStart() {
        super.onStart()
        if (FirebaseUtils.auth.currentUser == null) {
            navigateAndClear(LoginActivity::class.java)
        }
    }
}
