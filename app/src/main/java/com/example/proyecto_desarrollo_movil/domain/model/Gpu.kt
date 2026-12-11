package com.example.proyecto_desarrollo_movil.domain.model

data class OnDemand(
    val min: Double,
    val median: Double,
    val max: Double,
    val n: Int,
    val providers: Int
)

data class Cheapest(
    val provider: String,
    val variant: String,
    val priceUsdPerGpuHr: Double,
    val sourceUrl: String
)

data class Gpu(
    val gpu: String,
    val slug: String,
    val vramGb: Int,
    val onDemand: OnDemand,
    val cheapest: Cheapest,
    val lastChecked: String
)