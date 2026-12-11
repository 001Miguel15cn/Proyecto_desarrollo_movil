package com.example.proyecto_desarrollo_movil.ui

import android.app.Application
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.proyecto_desarrollo_movil.data.local.AppDatabase
import com.example.proyecto_desarrollo_movil.data.remote.NetworkModule
import com.example.proyecto_desarrollo_movil.data.repository.GpuRepository
import com.example.proyecto_desarrollo_movil.ui.catalog.CatalogViewModel
import com.example.proyecto_desarrollo_movil.ui.detail.DetailViewModel

object AppViewModelProvider {
    val Factory = viewModelFactory {
        initializer { CatalogViewModel(buildRepository()) }
        initializer { DetailViewModel(buildRepository()) }
    }
}

private fun CreationExtras.buildRepository(): GpuRepository {
    val app = this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as Application
    return GpuRepository(AppDatabase.getInstance(app).favoriteGpuDao(), NetworkModule.api)
}
