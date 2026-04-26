package com.example.onpefirebase.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.onpefirebase.databinding.ItemResultadoBinding
import com.example.onpefirebase.models.Resultado
import java.text.NumberFormat
import java.util.Locale

class ResultadoAdapter : RecyclerView.Adapter<ResultadoAdapter.ResultadoViewHolder>() {

    private val items = mutableListOf<Resultado>()
    private val votesFormat: NumberFormat = NumberFormat.getNumberInstance(Locale.getDefault())

    fun submitList(newItems: List<Resultado>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ResultadoViewHolder {
        val binding = ItemResultadoBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ResultadoViewHolder(binding, votesFormat)
    }

    override fun onBindViewHolder(holder: ResultadoViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    class ResultadoViewHolder(
        private val binding: ItemResultadoBinding,
        private val votesFormat: NumberFormat
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Resultado) {
            binding.tvPartido.text = item.partido
            binding.tvVotos.text = "${votesFormat.format(item.votos)} votos"
            binding.tvPorcentaje.text = String.format(
                Locale.getDefault(),
                "%.1f%%",
                item.porcentaje
            )
            binding.progressPorcentaje.progress = item.porcentaje.toInt().coerceIn(0, 100)
        }
    }
}
