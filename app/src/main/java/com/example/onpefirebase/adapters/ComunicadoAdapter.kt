package com.example.onpefirebase.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.onpefirebase.databinding.ItemComunicadoBinding
import com.example.onpefirebase.models.Comunicado

class ComunicadoAdapter : RecyclerView.Adapter<ComunicadoAdapter.ComunicadoViewHolder>() {

    private val items = mutableListOf<Comunicado>()

    fun submitList(newItems: List<Comunicado>) {
        items.clear()
        items.addAll(newItems)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ComunicadoViewHolder {
        val binding = ItemComunicadoBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ComunicadoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ComunicadoViewHolder, position: Int) {
        holder.bind(items[position])
    }

    override fun getItemCount(): Int = items.size

    class ComunicadoViewHolder(
        private val binding: ItemComunicadoBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(item: Comunicado) {
            binding.tvTitulo.text = item.titulo
            binding.tvDescripcion.text = item.descripcion
            binding.tvFecha.text = item.fecha
        }
    }
}
