package com.example.proyecto_desarrollo_movil.data.remote.dto

import com.example.proyecto_desarrollo_movil.domain.model.Cheapest
import com.example.proyecto_desarrollo_movil.domain.model.Gpu
import com.example.proyecto_desarrollo_movil.domain.model.OnDemand
import com.example.proyecto_desarrollo_movil.domain.model.PriceRow
import com.google.gson.annotations.SerializedName

data class GpusResponse(val gpus: List<GpuDto>?)

data class GpuDto(
    val gpu: String?,
    val slug: String?,
    @SerializedName("vram_gb") val vramGb: Int?,
    @SerializedName("on_demand") val onDemand: OnDemandDto?,
    val cheapest: CheapestDto?,
    @SerializedName("last_checked") val lastChecked: String?
)

data class OnDemandDto(
    val min: Double?,
    val median: Double?,
    val max: Double?,
    val n: Int?,
    val providers: Int?
)

data class CheapestDto(
    val provider: String?,
    val variant: String?,
    @SerializedName("price_usd_per_gpu_hr") val priceUsdPerGpuHr: Double?,
    @SerializedName("source_url") val sourceUrl: String?
)

data class PricesResponse(val rows: List<PriceRowDto>?)

data class PriceRowDto(
    val provider: String?,
    val gpu: String?,
    val variant: String?,
    @SerializedName("price_usd_per_gpu_hr") val priceUsdPerGpuHr: Double?,
    @SerializedName("price_type") val priceType: String?,
    val region: String?,
    @SerializedName("date_checked") val dateChecked: String?
)

fun GpuDto.toDomain(): Gpu? {
    val od = onDemand ?: return null
    val ch = cheapest ?: return null
    val min = od.min ?: return null
    val median = od.median ?: return null
    val max = od.max ?: return null
    return Gpu(
        gpu = gpu ?: return null,
        slug = slug ?: return null,
        vramGb = vramGb ?: return null,
        onDemand = OnDemand(min, median, max, od.n ?: 0, od.providers ?: 0),
        cheapest = Cheapest(
            provider = ch.provider.orEmpty(),
            variant = ch.variant.orEmpty(),
            priceUsdPerGpuHr = ch.priceUsdPerGpuHr ?: min,
            sourceUrl = ch.sourceUrl.orEmpty()
        ),
        lastChecked = lastChecked.orEmpty()
    )
}

fun PriceRowDto.toDomain(): PriceRow? {
    val price = priceUsdPerGpuHr ?: return null
    return PriceRow(
        provider = provider ?: return null,
        variant = variant.orEmpty(),
        priceUsdPerGpuHr = price,
        region = region.orEmpty(),
        dateChecked = dateChecked.orEmpty()
    )
}
