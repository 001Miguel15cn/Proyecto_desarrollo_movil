package com.example.proyecto_desarrollo_movil.domain.rules

sealed interface TrackingResult {
    data object Allowed : TrackingResult
    data class Blocked(val message: String) : TrackingResult
}

object TrackingRules {
    fun canEnableTracking(isFavorite: Boolean): TrackingResult =
        if (isFavorite) TrackingResult.Allowed
        else TrackingResult.Blocked("Marca esta GPU como favorita para poder seguir su precio.")
}