package com.example.proyecto_desarrollo_movil.ui.catalog

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyecto_desarrollo_movil.data.local.toGpu
import com.example.proyecto_desarrollo_movil.data.repository.GpuRepository
import com.example.proyecto_desarrollo_movil.data.repository.toUserMessage
import com.example.proyecto_desarrollo_movil.domain.model.Gpu
import com.example.proyecto_desarrollo_movil.domain.rules.TrackingResult
import com.example.proyecto_desarrollo_movil.domain.rules.TrackingRules
import kotlinx.coroutines.launch

class CatalogViewModel(private val repository: GpuRepository) : ViewModel() {

    var uiState by mutableStateOf<CatalogUiState>(CatalogUiState.Loading)
        private set
    var favoriteGpus by mutableStateOf<List<Gpu>>(emptyList())
        private set
    var favorites by mutableStateOf(setOf<String>())
        private set
    var tracked by mutableStateOf(setOf<String>())
        private set
    var message by mutableStateOf<String?>(null)
        private set

    init {
        observeFavorites()
        load()
    }

    private fun observeFavorites() {
        viewModelScope.launch {
            repository.favorites.collect { saved ->
                favoriteGpus = saved.map { it.toGpu() }
                favorites = saved.map { it.slug }.toSet()
                tracked = saved.filter { it.trackingEnabled }.map { it.slug }.toSet()
            }
        }
    }

    fun load() {
        viewModelScope.launch {
            uiState = CatalogUiState.Loading
            repository.fetchGpus().fold(
                onSuccess = { gpus ->
                    uiState = if (gpus.isEmpty()) CatalogUiState.Empty
                    else CatalogUiState.Success(gpus)
                },
                onFailure = { uiState = CatalogUiState.Error(it.toUserMessage()) }
            )
        }
    }

    // Busca primero en el catálogo; si no hay conexión, en las favoritas guardadas.
    fun findGpu(slug: String): Gpu? =
        (uiState as? CatalogUiState.Success)?.gpus?.firstOrNull { it.slug == slug }
            ?: favoriteGpus.firstOrNull { it.slug == slug }

    fun onToggleFavorite(slug: String) {
        viewModelScope.launch {
            if (slug in favorites) {
                if (slug in tracked) {
                    message = "Quitaste la GPU de favoritas, así que se desactivó su seguimiento de precio."
                }
                repository.removeFavorite(slug)
            } else {
                val gpu = findGpu(slug)
                if (gpu == null) {
                    message = "No se pudo guardar la GPU. Inténtalo de nuevo."
                    return@launch
                }
                repository.addFavorite(gpu)
            }
        }
    }

    fun onToggleTracking(slug: String) {
        viewModelScope.launch {
            if (slug in tracked) {
                repository.setTracking(slug, false)
                return@launch
            }
            when (val result = TrackingRules.canEnableTracking(slug in favorites)) {
                is TrackingResult.Allowed -> repository.setTracking(slug, true)
                is TrackingResult.Blocked -> message = result.message
            }
        }
    }

    fun onMessageShown() { message = null }
}
