package com.example.proyecto_desarrollo_movil.ui.catalog

import com.example.proyecto_desarrollo_movil.domain.model.Gpu

sealed interface CatalogUiState {
    data object Loading : CatalogUiState
    data class Success(val gpus: List<Gpu>) : CatalogUiState
    data object Empty : CatalogUiState
    data class Error(val message: String) : CatalogUiState
}