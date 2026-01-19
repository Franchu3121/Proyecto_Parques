package com.FranciscoBaeza.parques.view.dialogsUi.ui

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.FranciscoBaeza.parques.R
import com.FranciscoBaeza.parques.model.Park

class ParkViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {

    // Referencias a los elementos visuales de la tarjeta
    val bindingName: TextView = itemView.findViewById(R.id.parkName)
    val bindingDesc: TextView = itemView.findViewById(R.id.parkDesc)
    val bindingImage: ImageView = itemView.findViewById(R.id.parkImageView)

    fun render(
        park: Park,
        onClickListener: (Park, View) -> Unit,
        onLongClickListener: (Park, View) -> Boolean
    ) {
        bindingName.text = park.name
        bindingDesc.text = park.desc ?: "Sin descripción"

        // Configurar clic corto (navegar)
        itemView.setOnClickListener {
            onClickListener(park, itemView)
        }

        // Configurar clic largo (borrar)
        itemView.setOnLongClickListener {
            onLongClickListener(park, itemView)
            true
        }
    }
}