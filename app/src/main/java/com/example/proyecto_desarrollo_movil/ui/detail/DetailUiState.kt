package com.example.proyecto_desarrollo_movil.ui.detail

import com.example.proyecto_desarrollo_movil.domain.model.PriceRow

sealed interface PricesUiState {
    data object Loading : PricesUiState
    data class Success(val rows: List<PriceRow>) : PricesUiState
    data object Empty : PricesUiState
    data class Error(val message: String) : PricesUiState
}
