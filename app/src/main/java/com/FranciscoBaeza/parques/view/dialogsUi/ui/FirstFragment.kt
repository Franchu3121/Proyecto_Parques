package com.FranciscoBaeza.parques.view.dialogsUi.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.navigation.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.FranciscoBaeza.parques.view.dialogsUi.ui.ParksAdapter
import com.FranciscoBaeza.parques.R
import com.FranciscoBaeza.parques.databinding.FragmentFirstBinding
import com.FranciscoBaeza.parques.model.Park
import com.FranciscoBaeza.parques.repository.Parks
import com.FranciscoBaeza.parques.view.dialogsUi.dialogs.MiDialogFragment

class FirstFragment : Fragment(), MiDialogFragment.OnOKOrCancelListener {

    private var _binding: FragmentFirstBinding? = null
    private val binding get() = _binding!!

    // Variable temporal para saber qué borrar
    private var itemToRemove: Park? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Parks.populate(requireActivity(), R.raw.parks)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFirstBinding.inflate(inflater, container, false)

        // Configurar RecyclerView
        binding.ParksRecyclerView.layoutManager = LinearLayoutManager(requireActivity())
        binding.ParksRecyclerView.setHasFixedSize(true)

        // Asignar adaptador con lambdas
        binding.ParksRecyclerView.adapter = ParksAdapter(
            Parks.parks,
            { park, v -> itemClicked(park, v) },      // Clic corto
            { park, v -> itemLongClicked(park, v) }   // Clic largo
        )

        return binding.root
    }

    // Navegar al detalle pasando el parque
    private fun itemClicked(park: Park, v: View) {
        val bundle = bundleOf("park" to park)
        v.findNavController().navigate(R.id.action_FirstFragment_to_SecondFragment, bundle)
    }

    // Mostrar diálogo de borrar
    private fun itemLongClicked(park: Park, v: View): Boolean {
        itemToRemove = park
        val miDialogo = MiDialogFragment(
            getString(R.string.deletePark),
            getString(R.string.askDeletePark) + " " + park.name + "?",
            this
        )
        miDialogo.show(requireActivity().supportFragmentManager, "miDialogo")
        return true
    }

    // Confirmación de borrado
    override fun onPositiveClick() {
        itemToRemove?.let {
            val index = Parks.remove(it)
            binding.ParksRecyclerView.adapter?.notifyItemRemoved(index)
            Toast.makeText(requireContext(), "Parque eliminado", Toast.LENGTH_SHORT).show()
        }
    }

    // Cancelación de borrado
    override fun onCancelClick() {
        Toast.makeText(requireContext(), getString(R.string.actionCancelled), Toast.LENGTH_SHORT).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}