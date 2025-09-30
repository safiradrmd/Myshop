package com.example.myshop

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.example.myshop.databinding.FragmentAddressBinding

class AddressFragment : Fragment() {

    private var _binding: FragmentAddressBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddressBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Ambil array provinsi dari resources
        val provinces = resources.getStringArray(R.array.provinces)

        // Buat adapter spinner
        val adapterProvinces = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            provinces
        ).also {
            it.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        }

        // Pasang adapter ke spinner
        binding.spinnerProvinces.adapter = adapterProvinces

        // (Opsional) aksi tombol selesai
        binding.btnDone.setOnClickListener {
            findNavController().apply {
                previousBackStackEntry
                    ?.savedStateHandle
                    ?.set("address", binding.spinnerProvinces.selectedItem.toString())
                navigateUp()
            }
        }
    }


        override fun onDestroyView() {
            super.onDestroyView()
            _binding = null
        }
    }

