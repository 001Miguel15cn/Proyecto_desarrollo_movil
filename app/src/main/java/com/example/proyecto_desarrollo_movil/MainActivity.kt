package com.example.proyecto_desarrollo_movil

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.proyecto_desarrollo_movil.ui.navigation.AppNavHost
import com.example.proyecto_desarrollo_movil.ui.theme.Proyecto_desarrollo_movilTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Proyecto_desarrollo_movilTheme {
                AppNavHost()
            }
        }
    }
}
