package com.registropropiedades.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.registropropiedades.ui.components.FormularioPropiedad
import com.registropropiedades.ui.components.ListaPropiedades

@Composable
fun PropiedadesScreen(
    modifier: Modifier = Modifier,
    viewModel: PropiedadesViewModel = viewModel()
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Registro de propiedades",
            style = MaterialTheme.typography.headlineSmall
        )

        FormularioPropiedad(
            onAgregar = { direccion, tipo, precio, superficie, habitaciones ->
                viewModel.agregarPropiedad(direccion, tipo, precio, superficie, habitaciones)
            }
        )

        ListaPropiedades(
            propiedades = viewModel.propiedades,
            onEliminar = viewModel::eliminarPropiedad,
            modifier = Modifier.weight(1f)
        )
    }
}
