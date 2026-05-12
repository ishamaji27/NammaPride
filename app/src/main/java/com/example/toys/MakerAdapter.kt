package com.example.toys

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MakerAdapter(private val list: List<Maker>) :
    RecyclerView.Adapter<MakerAdapter.ViewHolder>() {

    // IMPORTANT: this class name must match everywhere
    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtName: TextView = itemView.findViewById(R.id.txtName)
        val txtId: TextView = itemView.findViewById(R.id.txtId)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_maker, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = list[position]
        holder.txtName.text = item.name
        holder.txtId.text = "ID: ${item.id}"
    }

    override fun getItemCount(): Int = list.size
}