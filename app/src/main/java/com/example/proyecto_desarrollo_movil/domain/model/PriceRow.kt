package com.example.proyecto_desarrollo_movil.domain.model

data class PriceRow(
    val provider: String,
    val variant: String,
    val priceUsdPerGpuHr: Double,
    val region: String,
    val dateChecked: String
)
