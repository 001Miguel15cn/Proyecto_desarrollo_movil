package com.example.proyecto_desarrollo_movil.data.remote

import com.example.proyecto_desarrollo_movil.data.remote.dto.GpusResponse
import com.example.proyecto_desarrollo_movil.data.remote.dto.PricesResponse
import retrofit2.http.GET

interface GpuApi {
    @GET("gpus.json")
    suspend fun getGpus(): GpusResponse

    @GET("prices.json")
    suspend fun getPrices(): PricesResponse
}
