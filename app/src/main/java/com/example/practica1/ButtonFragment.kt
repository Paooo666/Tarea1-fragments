package com.example.practica1

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.practica1.databinding.ButtonFragmentBinding

/**
 * A simple [Fragment] subclass as the second destination in the navigation.
 */
class ButtonFragment : Fragment() {

    private var _binding: ButtonFragmentBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = ButtonFragmentBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnNormal.setOnClickListener {
            binding.tvResultadoBotones.text = "Botón de Texto normal"
        }

        binding.btnImagen.setOnClickListener {
            binding.tvResultadoBotones.text = "ImageButton de sobrecito️"
        }

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}