package com.registropropiedades.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.registropropiedades.model.Propiedad

@Composable
fun ListaPropiedades(
    propiedades: List<Propiedad>,
    onEliminar: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    if (propiedades.isEmpty()) {
        Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(
                text = "Todavía no registraste ninguna propiedad.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
        return
    }

    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(propiedades, key = { it.id }) { propiedad ->
            PropiedadItem(propiedad = propiedad, onEliminar = onEliminar)
        }
    }
}
