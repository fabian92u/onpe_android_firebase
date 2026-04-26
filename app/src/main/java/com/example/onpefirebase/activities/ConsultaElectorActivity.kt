package com.example.onpefirebase.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import com.example.onpefirebase.R
import com.example.onpefirebase.databinding.ActivityConsultaElectorBinding
import com.example.onpefirebase.models.Elector
import com.example.onpefirebase.utils.FirebaseUtils
import com.example.onpefirebase.utils.showToast

class ConsultaElectorActivity : AppCompatActivity() {

    private lateinit var binding: ActivityConsultaElectorBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityConsultaElectorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.setNavigationOnClickListener { finish() }
        binding.btnConsultar.setOnClickListener { consultarElector() }
        showEmptyState(getString(R.string.consulta_initial_state))
    }

    private fun consultarElector() {
        val dni = binding.etDni.text?.toString().orEmpty().trim()

        if (dni.length != 8 || dni.any { !it.isDigit() }) {
            showToast(getString(R.string.error_dni))
            return
        }

        setLoading(true)
        hideResult()

        FirebaseUtils.firestore.collection(FirebaseUtils.COLLECTION_ELECTORES)
            .whereEqualTo("dni", dni)
            .limit(1)
            .get()
            .addOnSuccessListener { snapshot ->
                setLoading(false)
                if (snapshot.isEmpty) {
                    showEmptyState(getString(R.string.elector_not_found))
                    return@addOnSuccessListener
                }

                val elector = snapshot.documents.firstOrNull()?.toObject(Elector::class.java)
                if (elector == null) {
                    showEmptyState(getString(R.string.elector_not_found))
                    return@addOnSuccessListener
                }

                bindElector(elector)
            }
            .addOnFailureListener { exception ->
                setLoading(false)
                showEmptyState(getString(R.string.firestore_query_error))
                showToast(exception.localizedMessage ?: getString(R.string.firestore_query_error))
            }
    }

    private fun bindElector(elector: Elector) {
        binding.tvResultDni.text = elector.dni
        binding.tvResultNombres.text = elector.nombres
        binding.tvResultApellidos.text = elector.apellidos
        binding.tvResultLocal.text = elector.localVotacion
        binding.tvResultDireccion.text = elector.direccion
        binding.tvResultMesa.text = elector.mesa
        binding.tvResultEstado.text = elector.estado

        binding.tvEstadoConsulta.isVisible = false
        binding.cardResultado.isVisible = true
    }

    private fun hideResult() {
        binding.cardResultado.isVisible = false
        binding.tvEstadoConsulta.isVisible = false
    }

    private fun showEmptyState(message: String) {
        binding.cardResultado.isVisible = false
        binding.tvEstadoConsulta.text = message
        binding.tvEstadoConsulta.isVisible = true
    }

    private fun setLoading(isLoading: Boolean) {
        binding.progressBar.isVisible = isLoading
        binding.btnConsultar.isEnabled = !isLoading
    }
}
