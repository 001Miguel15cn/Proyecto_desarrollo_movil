package com.example.proyecto_desarrollo_movil.ui.detail

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.proyecto_desarrollo_movil.domain.model.Gpu
import com.example.proyecto_desarrollo_movil.ui.components.AttributionFooter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DetailScreen(
    gpu: Gpu?,
    isFavorite: Boolean,
    isTracking: Boolean,
    prices: PricesUiState,
    snackbarHostState: SnackbarHostState,
    onBack: () -> Unit,
    onToggleFavorite: () -> Unit,
    onToggleTracking: () -> Unit,
    onRetryPrices: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(gpu?.gpu ?: "Detalle") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        if (gpu == null) {
            Column(
                Modifier.padding(padding).fillMaxSize().padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    "No encontramos esa GPU. Puede que ya no esté en el catálogo.",
                    style = MaterialTheme.typography.bodyLarge,
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(16.dp))
                Button(onClick = onBack) { Text("Volver") }
            }
        } else {
            Column(
                Modifier.padding(padding).verticalScroll(rememberScrollState()).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Text("${gpu.vramGb} GB de VRAM", style = MaterialTheme.typography.titleMedium)

                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("Precios bajo demanda (US$ por GPU-hora)", style = MaterialTheme.typography.titleSmall)
                        Text("Mínimo: %.2f".format(gpu.onDemand.min))
                        Text("Mediana: %.2f".format(gpu.onDemand.median))
                        Text("Máximo: %.2f".format(gpu.onDemand.max))
                        Text(
                            "${gpu.onDemand.n} ofertas de ${gpu.onDemand.providers} proveedores",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }

                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("Opción más barata", style = MaterialTheme.typography.titleSmall)
                        Text("${gpu.cheapest.provider} (${gpu.cheapest.variant})")
                        Text("US$ %.2f por hora".format(gpu.cheapest.priceUsdPerGpuHr))
                    }
                }

                Card(Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text("Ofertas por proveedor (bajo demanda)", style = MaterialTheme.typography.titleSmall)
                        when (prices) {
                            is PricesUiState.Loading -> Row(verticalAlignment = Alignment.CenterVertically) {
                                CircularProgressIndicator(Modifier.size(20.dp), strokeWidth = 2.dp)
                                Spacer(Modifier.width(8.dp))
                                Text("Cargando precios…")
                            }
                            is PricesUiState.Error -> {
                                Text(prices.message)
                                Text(
                                    "Los datos guardados de esta GPU siguen disponibles.",
                                    style = MaterialTheme.typography.bodySmall
                                )
                                TextButton(onClick = onRetryPrices) { Text("Reintentar") }
                            }
                            is PricesUiState.Empty -> Text("No hay ofertas por proveedor para esta GPU.")
                            is PricesUiState.Success -> prices.rows.forEach { row ->
                                Text("${row.provider} (${row.variant}): US$ %.2f/h".format(row.priceUsdPerGpuHr))
                            }
                        }
                    }
                }

                OutlinedButton(onClick = onToggleFavorite, modifier = Modifier.fillMaxWidth()) {
                    Icon(
                        if (isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                        contentDescription = null
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(if (isFavorite) "Quitar de favoritas" else "Marcar como favorita")
                }

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Switch(checked = isTracking, onCheckedChange = { onToggleTracking() })
                    Spacer(Modifier.width(12.dp))
                    Text(if (isTracking) "Seguimiento de precio activo" else "Seguimiento de precio inactivo")
                }

                AttributionFooter(lastChecked = gpu.lastChecked)
            }
        }
    }
}
