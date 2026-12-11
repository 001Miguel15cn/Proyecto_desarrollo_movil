package com.example.proyecto_desarrollo_movil.ui.navigation

import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.proyecto_desarrollo_movil.ui.AppViewModelProvider
import com.example.proyecto_desarrollo_movil.ui.catalog.CatalogRoute
import com.example.proyecto_desarrollo_movil.ui.catalog.CatalogViewModel
import com.example.proyecto_desarrollo_movil.ui.detail.DetailScreen
import com.example.proyecto_desarrollo_movil.ui.detail.DetailViewModel
import com.example.proyecto_desarrollo_movil.ui.favorites.FavoritesScreen

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    val viewModel: CatalogViewModel = viewModel(factory = AppViewModelProvider.Factory)
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(viewModel.message) {
        viewModel.message?.let {
            snackbarHostState.showSnackbar(it)
            viewModel.onMessageShown()
        }
    }

    NavHost(navController = navController, startDestination = Routes.CATALOG) {

        composable(Routes.CATALOG) {
            CatalogRoute(
                viewModel = viewModel,
                snackbarHostState = snackbarHostState,
                onGpuClick = { slug -> navController.navigate(Routes.detail(slug)) },
                onOpenFavorites = { navController.navigate(Routes.FAVORITES) }
            )
        }

        composable(
            route = Routes.DETAIL,
            arguments = listOf(navArgument("slug") { type = NavType.StringType })
        ) { entry ->
            val slug = entry.arguments?.getString("slug").orEmpty()
            val detailViewModel: DetailViewModel = viewModel(factory = AppViewModelProvider.Factory)
            val gpu = viewModel.findGpu(slug)

            LaunchedEffect(gpu?.gpu) {
                gpu?.let { detailViewModel.loadPrices(it.gpu) }
            }

            DetailScreen(
                gpu = gpu,
                isFavorite = slug in viewModel.favorites,
                isTracking = slug in viewModel.tracked,
                prices = detailViewModel.prices,
                snackbarHostState = snackbarHostState,
                onBack = { navController.popBackStack() },
                onToggleFavorite = { viewModel.onToggleFavorite(slug) },
                onToggleTracking = { viewModel.onToggleTracking(slug) },
                onRetryPrices = { gpu?.let { detailViewModel.loadPrices(it.gpu, force = true) } }
            )
        }

        composable(Routes.FAVORITES) {
            FavoritesScreen(
                gpus = viewModel.favoriteGpus,
                tracked = viewModel.tracked,
                snackbarHostState = snackbarHostState,
                onBack = { navController.popBackStack() },
                onGpuClick = { slug -> navController.navigate(Routes.detail(slug)) },
                onToggleFavorite = viewModel::onToggleFavorite
            )
        }
    }
}
