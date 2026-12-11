package com.example.proyecto_desarrollo_movil.data.repository

import com.example.proyecto_desarrollo_movil.data.local.FavoriteGpuDao
import com.example.proyecto_desarrollo_movil.data.local.FavoriteGpuEntity
import com.example.proyecto_desarrollo_movil.data.local.toEntity
import com.example.proyecto_desarrollo_movil.data.remote.GpuApi
import com.example.proyecto_desarrollo_movil.data.remote.dto.toDomain
import com.example.proyecto_desarrollo_movil.domain.model.Gpu
import com.example.proyecto_desarrollo_movil.domain.model.PriceRow
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow

class GpuRepository(
    private val dao: FavoriteGpuDao,
    private val api: GpuApi
) {
    // ---- Local (decisiones del usuario) ----
    val favorites: Flow<List<FavoriteGpuEntity>> = dao.observeAll()

    suspend fun addFavorite(gpu: Gpu) = dao.upsert(gpu.toEntity())

    suspend fun removeFavorite(slug: String) = dao.deleteBySlug(slug)

    suspend fun setTracking(slug: String, enabled: Boolean) = dao.setTracking(slug, enabled)

    // ---- Remoto (API) ----
    suspend fun fetchGpus(): Result<List<Gpu>> = try {
        val gpus = api.getGpus().gpus.orEmpty().mapNotNull { it.toDomain() }
        refreshFavorites(gpus)
        Result.success(gpus)
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Result.failure(e)
    }

    suspend fun fetchPriceRows(gpuName: String): Result<List<PriceRow>> = try {
        val rows = api.getPrices().rows.orEmpty()
            .filter { it.gpu.equals(gpuName, ignoreCase = true) && it.priceType == "on_demand" }
            .mapNotNull { it.toDomain() }
            .sortedBy { it.priceUsdPerGpuHr }
            .take(5)
        Result.success(rows)
    } catch (e: CancellationException) {
        throw e
    } catch (e: Exception) {
        Result.failure(e)
    }

    // Si la API respondió, actualiza los datos de las favoritas
    // conservando el seguimiento y el precio de referencia.
    private suspend fun refreshFavorites(gpus: List<Gpu>) {
        val bySlug = gpus.associateBy { it.slug }
        dao.getAll().forEach { saved ->
            val fresh = bySlug[saved.slug] ?: return@forEach
            dao.upsert(
                fresh.toEntity(
                    trackingEnabled = saved.trackingEnabled,
                    baselineMinPrice = saved.baselineMinPrice
                )
            )
        }
    }
}
