package com.example.proyecto_desarrollo_movil.ui.favorites

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.proyecto_desarrollo_movil.domain.model.Gpu
import com.example.proyecto_desarrollo_movil.ui.components.AttributionFooter
import com.example.proyecto_desarrollo_movil.ui.components.EmptyView
import com.example.proyecto_desarrollo_movil.ui.components.GpuCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FavoritesScreen(
    gpus: List<Gpu>,
    tracked: Set<String>,
    snackbarHostState: SnackbarHostState,
    onBack: () -> Unit,
    onGpuClick: (String) -> Unit,
    onToggleFavorite: (String) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mis favoritas") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Volver al catálogo")
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Box(Modifier.padding(padding).fillMaxSize()) {
            if (gpus.isEmpty()) {
                EmptyView("Aún no tienes GPU favoritas. Márcalas desde el catálogo.")
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    item {
                        Text(
                            "Datos guardados en tu dispositivo; se actualizan cuando hay conexión.",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                    items(gpus, key = { it.slug }) { gpu ->
                        Column {
                            GpuCard(
                                gpu = gpu,
                                isFavorite = true,
                                onToggleFavorite = { onToggleFavorite(gpu.slug) },
                                onClick = { onGpuClick(gpu.slug) }
                            )
                            Text(
                                if (gpu.slug in tracked) "Seguimiento de precio activo"
                                else "Seguimiento de precio inactivo",
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.padding(start = 16.dp, top = 4.dp)
                            )
                        }
                    }
                    item { AttributionFooter(lastChecked = gpus.firstOrNull()?.lastChecked) }
                }
            }
        }
    }
}
