package com.example.practica1

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import com.example.practica1.databinding.TextFragmentBinding

/**
 * A simple [Fragment] subclass as the default destination in the navigation.
 */
class TextFragment : Fragment() {

    private var _binding: TextFragmentBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {

        _binding = TextFragmentBinding.inflate(inflater, container, false)
        return binding.root

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        //aqui se escribe el codigo
        binding.miCampoTexto.setOnEditorActionListener{ _,actionId, _ ->
            //verifiacr si el usuario presiono la tecla "ok" del teclado
            if(actionId==android.view.inputmethod.EditorInfo.IME_ACTION_DONE){
                var nombre = binding.miCampoTexto.text.toString()
                if (nombre.isNotEmpty()){
                    android.widget.Toast.makeText(requireContext(),"Hola $nombre :)", android.widget.Toast.LENGTH_SHORT).show()
                }
                else{
                    android.widget.Toast.makeText(requireContext(),"Hola anónimo, escribe algo por favooor", android.widget.Toast.LENGTH_SHORT).show()
                }
                //ocultar el teclado automaticamente
                val bye=requireContext().getSystemService(android.content.Context.INPUT_METHOD_SERVICE) as android.view.inputmethod.InputMethodManager
                bye.hideSoftInputFromWindow(binding.miCampoTexto.windowToken, 0)

                true //debe regresar true o false afuerza
            } else{
                false
            }
        }
    }

    //se destruye para no gastar memoria
    override fun onDestroyView() {

        super.onDestroyView()
        _binding = null
    }
}