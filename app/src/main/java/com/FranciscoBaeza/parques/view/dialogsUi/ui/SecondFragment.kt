package com.FranciscoBaeza.parques.view.dialogsUi.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.FranciscoBaeza.parques.R
import com.FranciscoBaeza.parques.databinding.FragmentSecondBinding
import com.FranciscoBaeza.parques.model.Park

class SecondFragment : Fragment() {

    private var _binding: FragmentSecondBinding? = null
    private val binding get() = _binding!!


    private var currentPark: Park? = null

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSecondBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        arguments?.let { bundle ->
            currentPark = bundle.getSerializable("park") as? Park
        }


        currentPark?.let { park ->
            binding.etName.setText(park.name)
            binding.etDesc.setText(park.desc)
            binding.etPhone.setText(park.phone)
            binding.etWebsite.setText(park.webSite)

            binding.cbSports.isChecked = park.sports == true
            binding.cbChildren.isChecked = park.children == true
            binding.cbBar.isChecked = park.bar == true
            binding.cbPets.isChecked = park.pets == true
        }


        binding.buttonSecond.setOnClickListener {
            currentPark?.let { park ->
                park.name = binding.etName.text.toString()
                park.desc = binding.etDesc.text.toString()

                park.phone = binding.etPhone.text.toString()
                park.webSite = binding.etWebsite.text.toString()
                park.sports = binding.cbSports.isChecked
                park.children = binding.cbChildren.isChecked
                park.bar = binding.cbBar.isChecked

                park.pets = binding.cbPets.isChecked
            }

            findNavController().navigate(R.id.action_SecondFragment_to_FirstFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}