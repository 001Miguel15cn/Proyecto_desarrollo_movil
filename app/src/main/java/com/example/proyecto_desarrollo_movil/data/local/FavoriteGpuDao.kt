package com.example.proyecto_desarrollo_movil.data.local

import androidx.room.Dao
import androidx.room.Query
import androidx.room.Upsert
import kotlinx.coroutines.flow.Flow

@Dao
interface FavoriteGpuDao {
    @Query("SELECT * FROM favorite_gpu ORDER BY name")
    fun observeAll(): Flow<List<FavoriteGpuEntity>>

    @Query("SELECT * FROM favorite_gpu")
    suspend fun getAll(): List<FavoriteGpuEntity>

    @Upsert
    suspend fun upsert(entity: FavoriteGpuEntity)

    @Query("DELETE FROM favorite_gpu WHERE slug = :slug")
    suspend fun deleteBySlug(slug: String)

    @Query("UPDATE favorite_gpu SET trackingEnabled = :enabled WHERE slug = :slug")
    suspend fun setTracking(slug: String, enabled: Boolean)
}
