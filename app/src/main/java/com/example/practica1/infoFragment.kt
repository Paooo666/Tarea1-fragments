package com.example.practica1

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.practica1.databinding.InfoFragmentBinding

/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */
class infoFragment : Fragment() {

    private var _binding: InfoFragmentBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = InfoFragmentBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        var progresoActual = 0

        // --- DEMOSTRACIÓN INTERACTIVA ---
        binding.btnSimularCarga.setOnClickListener {

                // Si la barra no ha llegado a 100, le sumamos 20
                if (progresoActual < 100) {
                    progresoActual += 20

                    // Actualizamos visualmente la barra y el texto
                    binding.pbCarga.progress = progresoActual
                    binding.tvPorcentaje.text = "Progreso: $progresoActual%"

                    // Si ya llegó a 100, cambiamos el texto del botón
                    if (progresoActual == 100) {
                        binding.btnSimularCarga.text = "¡Carga Completa!"
                    }
                } else {
                        // 2. Si ya estaba en 100, lo reiniciamos a 0
                        progresoActual = 0
                        binding.pbCarga.progress = progresoActual
                        binding.tvPorcentaje.text = "Progreso: 0%"
                        binding.btnSimularCarga.text = "Simular Carga de Datos"
                    }

        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}