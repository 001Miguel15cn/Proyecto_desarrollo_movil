package com.example.proyecto_desarrollo_movil.ui.navigation

object Routes {
    const val CATALOG = "catalog"
    const val FAVORITES = "favorites"
    const val DETAIL = "detail/{slug}"
    fun detail(slug: String) = "detail/$slug"
}
