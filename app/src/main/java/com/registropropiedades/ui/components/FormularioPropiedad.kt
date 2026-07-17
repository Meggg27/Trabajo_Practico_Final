package com.registropropiedades.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp

private val tiposDePropiedad = listOf("Casa", "Apartamento", "Local comercial", "Oficina", "Terreno")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormularioPropiedad(
    onAgregar: (direccion: String, tipo: String, precio: Double, superficie: Double, habitaciones: Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var direccion by rememberSaveable { mutableStateOf("") }
    var tipo by rememberSaveable { mutableStateOf(tiposDePropiedad.first()) }
    var tipoExpandido by rememberSaveable { mutableStateOf(false) }
    var precioTexto by rememberSaveable { mutableStateOf("") }
    var superficieTexto by rememberSaveable { mutableStateOf("") }
    var habitacionesTexto by rememberSaveable { mutableStateOf("") }
    var error by rememberSaveable { mutableStateOf<String?>(null) }

    Card(
        modifier = modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(text = "Nueva propiedad", style = MaterialTheme.typography.titleMedium)

            OutlinedTextField(
                value = direccion,
                onValueChange = { direccion = it },
                label = { Text("Dirección") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            ExposedDropdownMenuBox(
                expanded = tipoExpandido,
                onExpandedChange = { tipoExpandido = it }
            ) {
                OutlinedTextField(
                    value = tipo,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Tipo") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = tipoExpandido) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable)
                )
                ExposedDropdownMenu(
                    expanded = tipoExpandido,
                    onDismissRequest = { tipoExpandido = false }
                ) {
                    tiposDePropiedad.forEach { opcion ->
                        DropdownMenuItem(
                            text = { Text(opcion) },
                            onClick = {
                                tipo = opcion
                                tipoExpandido = false
                            }
                        )
                    }
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = precioTexto,
                    onValueChange = { precioTexto = it },
                    label = { Text("Precio") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.weight(1f)
                )
                OutlinedTextField(
                    value = superficieTexto,
                    onValueChange = { superficieTexto = it },
                    label = { Text("Superficie (m²)") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.weight(1f)
                )
            }

            OutlinedTextField(
                value = habitacionesTexto,
                onValueChange = { habitacionesTexto = it },
                label = { Text("Número de habitaciones") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            error?.let {
                Text(
                    text = it,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Button(
                onClick = {
                    val precio = precioTexto.replace(",", ".").toDoubleOrNull()
                    val superficie = superficieTexto.replace(",", ".").toDoubleOrNull()
                    val habitaciones = habitacionesTexto.toIntOrNull()

                    error = when {
                        direccion.isBlank() -> "Ingresá la dirección"
                        precio == null -> "Precio inválido"
                        superficie == null -> "Superficie inválida"
                        habitaciones == null -> "Número de habitaciones inválido"
                        else -> null
                    }

                    if (error == null && precio != null && superficie != null && habitaciones != null) {
                        onAgregar(direccion.trim(), tipo, precio, superficie, habitaciones)
                        direccion = ""
                        precioTexto = ""
                        superficieTexto = ""
                        habitacionesTexto = ""
                        tipo = tiposDePropiedad.first()
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Agregar propiedad")
            }
        }
    }
}
