package com.example.proyecto_desarrollo_movil.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun AttributionFooter(lastChecked: String?, modifier: Modifier = Modifier) {
    Column(modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 8.dp)) {
        if (lastChecked != null) {
            Text(
                "Última consulta: $lastChecked",
                style = MaterialTheme.typography.bodySmall
            )
        }
        Text(
            "Precios informativos, no son cotizaciones garantizadas.",
            style = MaterialTheme.typography.bodySmall
        )
        Text(
            "Datos: Hundredth Run Compute Buyer Desk (CC BY 4.0)",
            style = MaterialTheme.typography.bodySmall
        )
    }
}