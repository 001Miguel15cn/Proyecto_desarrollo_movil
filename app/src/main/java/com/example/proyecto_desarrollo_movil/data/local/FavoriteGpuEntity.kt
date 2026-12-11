package com.example.proyecto_desarrollo_movil.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.proyecto_desarrollo_movil.domain.model.Cheapest
import com.example.proyecto_desarrollo_movil.domain.model.Gpu
import com.example.proyecto_desarrollo_movil.domain.model.OnDemand

@Entity(tableName = "favorite_gpu")
data class FavoriteGpuEntity(
    @PrimaryKey val slug: String,
    val name: String,
    val vramGb: Int,
    val minPrice: Double,
    val medianPrice: Double,
    val maxPrice: Double,
    val offers: Int,
    val providers: Int,
    val cheapestProvider: String,
    val cheapestVariant: String,
    val cheapestPrice: Double,
    val cheapestUrl: String,
    val lastChecked: String,
    val trackingEnabled: Boolean = false,
    val baselineMinPrice: Double
)

fun Gpu.toEntity(
    trackingEnabled: Boolean = false,
    baselineMinPrice: Double = onDemand.min
) = FavoriteGpuEntity(
    slug = slug,
    name = gpu,
    vramGb = vramGb,
    minPrice = onDemand.min,
    medianPrice = onDemand.median,
    maxPrice = onDemand.max,
    offers = onDemand.n,
    providers = onDemand.providers,
    cheapestProvider = cheapest.provider,
    cheapestVariant = cheapest.variant,
    cheapestPrice = cheapest.priceUsdPerGpuHr,
    cheapestUrl = cheapest.sourceUrl,
    lastChecked = lastChecked,
    trackingEnabled = trackingEnabled,
    baselineMinPrice = baselineMinPrice
)

fun FavoriteGpuEntity.toGpu() = Gpu(
    gpu = name,
    slug = slug,
    vramGb = vramGb,
    onDemand = OnDemand(minPrice, medianPrice, maxPrice, offers, providers),
    cheapest = Cheapest(cheapestProvider, cheapestVariant, cheapestPrice, cheapestUrl),
    lastChecked = lastChecked
)
