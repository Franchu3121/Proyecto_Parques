package com.FranciscoBaeza.parques.view.dialogsUi.dialogs

import android.R
import android.app.Dialog
import android.os.Bundle
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.Fragment

class MiDialogFragment(
    val title: String = "MI PARQUE",
    val content: String = "mi parque echo por fran baeza",
    val frag: Fragment
) : DialogFragment() {

    interface OnOKOrCancelListener {
        fun onPositiveClick()
        fun onCancelClick()
    }

    override fun onCreateDialog(savedInstanceState: Bundle?): Dialog {
        return activity?.let {
            val builder = AlertDialog.Builder(requireActivity())

            builder.setTitle(title).setMessage(content)
                .setPositiveButton(R.string.ok) { _, _ ->
                    val listener = frag as? OnOKOrCancelListener
                    listener?.onPositiveClick()
                }
                .setNegativeButton(R.string.cancel) { _, _ ->
                    val listener = frag as? OnOKOrCancelListener
                    listener?.onCancelClick()
                }

            builder.create()
        } ?: throw IllegalStateException("El fragmento no está asociado a ninguna actividad")
    }
}