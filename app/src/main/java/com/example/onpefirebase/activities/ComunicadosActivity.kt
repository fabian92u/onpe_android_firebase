package com.example.onpefirebase.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.onpefirebase.R
import com.example.onpefirebase.adapters.ComunicadoAdapter
import com.example.onpefirebase.databinding.ActivityComunicadosBinding
import com.example.onpefirebase.models.Comunicado
import com.example.onpefirebase.utils.FirebaseUtils
import com.example.onpefirebase.utils.showToast

class ComunicadosActivity : AppCompatActivity() {

    private lateinit var binding: ActivityComunicadosBinding
    private val comunicadoAdapter = ComunicadoAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityComunicadosBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.setNavigationOnClickListener { finish() }
        binding.recyclerComunicados.apply {
            layoutManager = LinearLayoutManager(this@ComunicadosActivity)
            adapter = comunicadoAdapter
        }

        loadComunicados()
    }

    private fun loadComunicados() {
        setLoading(true)

        FirebaseUtils.firestore.collection(FirebaseUtils.COLLECTION_COMUNICADOS)
            .get()
            .addOnSuccessListener { snapshot ->
                setLoading(false)
                val items = snapshot.documents
                    .mapNotNull { it.toObject(Comunicado::class.java) }
                    .sortedByDescending { it.fecha }

                comunicadoAdapter.submitList(items)
                binding.tvEmptyState.isVisible = items.isEmpty()
                binding.recyclerComunicados.isVisible = items.isNotEmpty()
            }
            .addOnFailureListener { exception ->
                setLoading(false)
                binding.tvEmptyState.isVisible = true
                binding.recyclerComunicados.isVisible = false
                binding.tvEmptyState.text = getString(R.string.comunicados_error)
                showToast(exception.localizedMessage ?: getString(R.string.comunicados_error))
            }
    }

    private fun setLoading(isLoading: Boolean) {
        binding.progressBar.isVisible = isLoading
        if (isLoading) {
            binding.tvEmptyState.isVisible = false
            binding.recyclerComunicados.isVisible = false
        }
    }
}
