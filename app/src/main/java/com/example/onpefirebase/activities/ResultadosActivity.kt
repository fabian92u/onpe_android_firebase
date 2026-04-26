package com.example.onpefirebase.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.isVisible
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.onpefirebase.R
import com.example.onpefirebase.adapters.ResultadoAdapter
import com.example.onpefirebase.databinding.ActivityResultadosBinding
import com.example.onpefirebase.models.Resultado
import com.example.onpefirebase.utils.FirebaseUtils
import com.example.onpefirebase.utils.showToast

class ResultadosActivity : AppCompatActivity() {

    private lateinit var binding: ActivityResultadosBinding
    private val resultadoAdapter = ResultadoAdapter()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResultadosBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.toolbar.setNavigationOnClickListener { finish() }
        binding.recyclerResultados.apply {
            layoutManager = LinearLayoutManager(this@ResultadosActivity)
            adapter = resultadoAdapter
        }

        loadResultados()
    }

    private fun loadResultados() {
        setLoading(true)

        FirebaseUtils.firestore.collection(FirebaseUtils.COLLECTION_RESULTADOS)
            .get()
            .addOnSuccessListener { snapshot ->
                setLoading(false)
                val items = snapshot.documents
                    .mapNotNull { it.toObject(Resultado::class.java) }
                    .sortedByDescending { it.votos }

                resultadoAdapter.submitList(items)
                binding.tvEmptyState.isVisible = items.isEmpty()
                binding.recyclerResultados.isVisible = items.isNotEmpty()
            }
            .addOnFailureListener { exception ->
                setLoading(false)
                binding.tvEmptyState.isVisible = true
                binding.recyclerResultados.isVisible = false
                binding.tvEmptyState.text = getString(R.string.resultados_error)
                showToast(exception.localizedMessage ?: getString(R.string.resultados_error))
            }
    }

    private fun setLoading(isLoading: Boolean) {
        binding.progressBar.isVisible = isLoading
        if (isLoading) {
            binding.tvEmptyState.isVisible = false
            binding.recyclerResultados.isVisible = false
        }
    }
}
