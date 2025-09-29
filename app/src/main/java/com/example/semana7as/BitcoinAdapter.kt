package com.example.semana7as

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.text.NumberFormat
import java.util.*

class BitcoinAdapter : RecyclerView.Adapter<BitcoinAdapter.VH>() {

    private val datos = mutableListOf<BitcoinValue>()
    private val clpFmt = NumberFormat.getCurrencyInstance(Locale("es", "CL")).apply {
        currency = Currency.getInstance("CLP")
        maximumFractionDigits = 0
    }

    inner class VH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvFecha: TextView = itemView.findViewById(R.id.tvFecha)
        val tvValor: TextView = itemView.findViewById(R.id.tvValor)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_bitcoin, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        val item = datos[position]
        holder.tvFecha.text = item.fecha.take(10) // yyyy-MM-dd
        holder.tvValor.text = clpFmt.format(item.valor)
    }

    override fun getItemCount(): Int = datos.size

    fun setData(nuevos: List<BitcoinValue>) {
        datos.clear()
        datos.addAll(nuevos)
        notifyDataSetChanged()
    }
}
