package com.example.practica1

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupWithNavController
import com.example.practica1.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    // Preparamos nuestra variable para conectar con el diseño XML
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //dibujamos el diseño principal
        binding = ActivityMainBinding.inflate(layoutInflater)
        //Le decimos a la app que muestre este diseño en la pantalla
        setContentView(binding.root)

        //Buscamos el fragmento contenedor que tiene el mapa de navegación
        val navHostFragment = supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController

        // 2. Le decimos a Android cuáles son tus pantallas principales
        // para que ponga las 3 rayitas (hamburger icon) en lugar de una flecha de "Atrás"
        val appBarConfiguration = AppBarConfiguration(
            setOf(
                R.id.nav_text_fields,
                R.id.nav_buttons,
                R.id.nav_selection,
                R.id.nav_lists,
                R.id.nav_info
            ),
            binding.drawerLayout
        )

        // En lugar de usar la barra del sistema, conectamos TU barra directamente
        binding.topAppBar.setupWithNavController(navController, appBarConfiguration)

        //Conectamos el menú lateral con el controlador de navegación
        binding.navView.setupWithNavController(navController)
    }
}