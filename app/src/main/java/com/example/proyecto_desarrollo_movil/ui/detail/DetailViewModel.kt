package com.example.proyecto_desarrollo_movil.ui.detail

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.proyecto_desarrollo_movil.data.repository.GpuRepository
import com.example.proyecto_desarrollo_movil.data.repository.toUserMessage
import kotlinx.coroutines.launch

class DetailViewModel(private val repository: GpuRepository) : ViewModel() {

    var prices by mutableStateOf<PricesUiState>(PricesUiState.Loading)
        private set

    private var loadedFor: String? = null

    fun loadPrices(gpuName: String, force: Boolean = false) {
        if (!force && loadedFor == gpuName) return
        loadedFor = gpuName
        viewModelScope.launch {
            prices = PricesUiState.Loading
            repository.fetchPriceRows(gpuName).fold(
                onSuccess = { rows ->
                    prices = if (rows.isEmpty()) PricesUiState.Empty else PricesUiState.Success(rows)
                },
                onFailure = { prices = PricesUiState.Error(it.toUserMessage()) }
            )
        }
    }
}
