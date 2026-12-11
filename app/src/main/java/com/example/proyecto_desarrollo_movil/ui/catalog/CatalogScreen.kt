package com.example.proyecto_desarrollo_movil.ui.catalog

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.proyecto_desarrollo_movil.domain.model.SampleGpus
import com.example.proyecto_desarrollo_movil.ui.components.*
import com.example.proyecto_desarrollo_movil.ui.theme.Proyecto_desarrollo_movilTheme

@Composable
fun CatalogRoute(
    viewModel: CatalogViewModel,
    snackbarHostState: SnackbarHostState,
    onGpuClick: (String) -> Unit,
    onOpenFavorites: () -> Unit
) {
    CatalogScreen(
        state = viewModel.uiState,
        favorites = viewModel.favorites,
        snackbarHostState = snackbarHostState,
        onToggleFavorite = viewModel::onToggleFavorite,
        onRetry = viewModel::load,
        onGpuClick = onGpuClick,
        onOpenFavorites = onOpenFavorites
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatalogScreen(
    state: CatalogUiState,
    favorites: Set<String>,
    snackbarHostState: SnackbarHostState,
    onToggleFavorite: (String) -> Unit,
    onRetry: () -> Unit,
    onGpuClick: (String) -> Unit,
    onOpenFavorites: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Catálogo de GPU") },
                actions = {
                    TextButton(onClick = onOpenFavorites) {
                        Icon(Icons.Filled.Favorite, contentDescription = null)
                        Spacer(Modifier.width(4.dp))
                        Text("Favoritas")
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->
        Box(Modifier.padding(padding).fillMaxSize()) {
            when (state) {
                is CatalogUiState.Loading -> LoadingView()
                is CatalogUiState.Empty -> EmptyView("No hay GPU disponibles por ahora.")
                is CatalogUiState.Error -> ErrorView(state.message, onRetry)
                is CatalogUiState.Success -> LazyColumn(
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(state.gpus, key = { it.slug }) { gpu ->
                        GpuCard(
                            gpu = gpu,
                            isFavorite = gpu.slug in favorites,
                            onToggleFavorite = { onToggleFavorite(gpu.slug) },
                            onClick = { onGpuClick(gpu.slug) }
                        )
                    }
                    item { AttributionFooter(lastChecked = state.gpus.firstOrNull()?.lastChecked) }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CatalogSuccessPreview() {
    Proyecto_desarrollo_movilTheme {
        CatalogScreen(
            CatalogUiState.Success(SampleGpus.list), setOf("h100"),
            remember { SnackbarHostState() }, {}, {}, {}, {}
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun CatalogErrorPreview() {
    Proyecto_desarrollo_movilTheme {
        CatalogScreen(
            CatalogUiState.Error("Revisa tu conexión a internet."), emptySet(),
            remember { SnackbarHostState() }, {}, {}, {}, {}
        )
    }
}
