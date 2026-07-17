package com.registropropiedades.ui

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.registropropiedades.model.Propiedad

class PropiedadesViewModel : ViewModel() {

    private var siguienteId = 1L

    val propiedades = mutableStateListOf<Propiedad>()

    fun agregarPropiedad(
        direccion: String,
        tipo: String,
        precio: Double,
        superficie: Double,
        habitaciones: Int
    ) {
        propiedades.add(
            Propiedad(
                id = siguienteId++,
                direccion = direccion,
                tipo = tipo,
                precio = precio,
                superficie = superficie,
                habitaciones = habitaciones
            )
        )
    }

    fun eliminarPropiedad(id: Long) {
        propiedades.removeAll { it.id == id }
    }
}
