package com.example.practica1

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.practica1.databinding.FragmentSelectionBinding // Asegúrate de que esta línea esté

class SelectionFragment : Fragment() {

    private var _binding: FragmentSelectionBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSelectionBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnConfirmarSeleccion.setOnClickListener {
            // 1. Revisamos los CheckBox
            val mascPerro = if (binding.cbPerros.isChecked) "Sí" else "No"
            val mascGato = if (binding.cbGatos.isChecked) "Sí" else "No"
            val mascHaster = if (binding.cbHamster.isChecked) "Sí" else "No"
            val mascTortuga = if (binding.cbTortuga.isChecked) "Sí" else "No"


            // 2. Revisamos el RadioGroup para ver qué RadioButton se eligió
            val animalElegido = when (binding.rgAnimalfav.checkedRadioButtonId) {
                R.id.rb_gatos -> "Gatos"
                R.id.rb_perros-> "Perros"
                else -> "Ninguna seleccionada"
            }

            // 3. Revisamos el Switch
            val petsiono = if (binding.swMascotas.isChecked) "Si, amo" else "No, soy aguafiestas"

            // 4. Juntamos todo en un solo mensaje y lo mostramos
            val resumen = """
                Perro: $mascPerro
                Gato: $mascGato
                Hamster: $mascHaster
                Tortuga: $mascTortuga
                Animal preferido: $animalElegido
                Mascota: $petsiono
            """.trimIndent()

            binding.tvResultadoSeleccion.text = resumen
        }
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}