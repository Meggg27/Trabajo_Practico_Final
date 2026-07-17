package com.registropropiedades

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.registropropiedades.ui.PropiedadesScreen
import com.registropropiedades.ui.theme.RegistroPropiedadesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RegistroPropiedadesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    PropiedadesScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}
