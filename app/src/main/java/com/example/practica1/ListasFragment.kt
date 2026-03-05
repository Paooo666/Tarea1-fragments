package com.example.practica1

import android.R
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import com.example.practica1.databinding.ListasFragmentBinding

/**
 * A simple [Fragment] subclass as the second destination in the navigation.
 */
class ListasFragment : Fragment() {

    private var _binding: ListasFragmentBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = ListasFragmentBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val misDatos = listOf(
            "Olivia Rodrigo",
            "Bad Bunny",
            "Rels B",
            "BTS",
            "La obsesion",
            "Twenty One Pilots",
            "Ariana Grande"
        )

        //Se crea el adaptador (el puente entre los datos y el diseño visual)
        val adaptador = ArrayAdapter(
            requireContext(),
            R.layout.simple_list_item_1,
            misDatos
        )

        // se inyecta el adaptador a nuestra ListView visual
        binding.miLista.adapter = adaptador
        //Le decimos qué hacer cuando el usuario toque un renglón
        binding.miLista.setOnItemClickListener { parent, view, position, id ->

            // Obtenemos el texto exacto del elemento que tocaste usando su posición
            val elementoTocado = misDatos[position]

            Toast.makeText(requireContext(), "¡Elegiste: $elementoTocado!", Toast.LENGTH_SHORT).show()
        }

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}