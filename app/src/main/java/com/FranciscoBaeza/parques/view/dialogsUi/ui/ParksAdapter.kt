package com.FranciscoBaeza.parques.view.dialogsUi.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.FranciscoBaeza.parques.view.dialogsUi.ui.ParkViewHolder
import com.FranciscoBaeza.parques.R
import com.FranciscoBaeza.parques.model.Park

class ParksAdapter(
    private val parksList: List<Park>,
    private val onClickListener: (Park, View) -> Unit,
    private val onLongClickListener: (Park, View) -> Boolean
) : RecyclerView.Adapter<ParkViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ParkViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        // Inflamos el XML de la tarjeta
        return ParkViewHolder(layoutInflater.inflate(R.layout.parque_card, parent, false))
    }

    override fun onBindViewHolder(holder: ParkViewHolder, position: Int) {
        val item = parksList[position]
        holder.render(item, onClickListener, onLongClickListener)
    }

    override fun getItemCount(): Int = parksList.size
}