package com.example.navigationlab.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.google.android.gms.location.LocationServices

import com.example.navigationlab.Routes
import com.example.navigationlab.data.local.DatabaseProvider
import com.example.navigationlab.data.location.DefaultLocationRepository
import com.example.navigationlab.data.preferences.UserPreferencesRepository
import com.example.navigationlab.data.remote.RetrofitClient
import com.example.navigationlab.data.remote.StudentRemoteDataSource
import com.example.navigationlab.data.repository.DefaultStudentRepository
import com.example.navigationlab.data.repository.FavoriteRepository

import com.example.navigationlab.ui.detail.DetailViewModel
import com.example.navigationlab.ui.favorites.FavoritesViewModel
import com.example.navigationlab.ui.home.HomeViewModel
import com.example.navigationlab.ui.location.LocationViewModel
import com.example.navigationlab.ui.screen.AboutScreen
import com.example.navigationlab.ui.screen.DetailScreen
import com.example.navigationlab.ui.screen.FavoritesScreen
import com.example.navigationlab.ui.screen.HomeScreen
import com.example.navigationlab.ui.screen.LocationScreen
import com.example.navigationlab.ui.screen.ProfileScreen

@Composable
fun NavigationLabApp() {

    val context = LocalContext.current

    val remoteDataSource = remember {
        StudentRemoteDataSource(RetrofitClient.apiService)
    }
    val repository = remember { DefaultStudentRepository(remoteDataSource) }

    val preferencesRepository = remember {
        UserPreferencesRepository(context.applicationContext)
    }
    val favoriteRepository = remember {
        FavoriteRepository(
            DatabaseProvider.getDatabase(context).favoriteStudentDao()
        )
    }

    val locationRepository = remember {
        DefaultLocationRepository(
            context = context.applicationContext,
            client = LocationServices.getFusedLocationProviderClient(
                context.applicationContext
            )
        )
    }

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Routes.HOME
    ) {

        // Home Destination
        composable(Routes.HOME) {

            val homeViewModel: HomeViewModel = viewModel(
                factory = HomeViewModel.factory(repository, preferencesRepository)
            )

            val uiState by homeViewModel.uiState.collectAsStateWithLifecycle()
            val searchQuery by homeViewModel.searchQuery.collectAsStateWithLifecycle()
            val sortAscending by homeViewModel.sortAscending.collectAsStateWithLifecycle()

            HomeScreen(
                uiState = uiState,
                searchQuery = searchQuery,
                sortAscending = sortAscending,
                onSearchQueryChange = homeViewModel::onSearchQueryChange,
                onToggleSort = homeViewModel::toggleSort,
                onRefresh = homeViewModel::refresh,
                onStudentClick = { id -> navController.navigate(Routes.detail(id)) },
                onRetry = homeViewModel::retry,
                onOpenFavorites = { navController.navigate(Routes.FAVORITES) },
                onOpenLocation = { navController.navigate(Routes.LOCATION) },
                onOpenProfile = { navController.navigate(Routes.PROFILE) },
                onOpenAbout = { navController.navigate(Routes.ABOUT) }
            )
        }

        // Detail Destination
        composable(
            route = Routes.DETAIL,
            arguments = listOf(
                navArgument("studentId") { type = NavType.IntType }
            )
        ) { backStackEntry ->

            val studentId =
                backStackEntry.arguments?.getInt("studentId") ?: -1

            val detailViewModel: DetailViewModel = viewModel(
                factory = DetailViewModel.factory(repository, favoriteRepository)
            )

            val detailUiState by detailViewModel.uiState.collectAsStateWithLifecycle()

            LaunchedEffect(studentId) {
                detailViewModel.loadStudent(studentId)
            }

            DetailScreen(
                uiState = detailUiState,
                onToggleFavorite = detailViewModel::toggleFavorite,
                onBack = { navController.popBackStack() }
            )
        }

        // Favorites Destination
        composable(Routes.FAVORITES) {

            val favoritesViewModel: FavoritesViewModel = viewModel(
                factory = FavoritesViewModel.factory(favoriteRepository)
            )

            val favorites by favoritesViewModel.favorites.collectAsStateWithLifecycle()

            FavoritesScreen(
                favorites = favorites,
                onStudentClick = { id -> navController.navigate(Routes.detail(id)) },
                onBack = { navController.popBackStack() }
            )
        }

        // Location Destination
        composable(Routes.LOCATION) {

            val locationViewModel: LocationViewModel = viewModel(
                factory = LocationViewModel.factory(locationRepository)
            )

            val locationUiState by locationViewModel.uiState.collectAsStateWithLifecycle()

            LocationScreen(
                uiState = locationUiState,
                onRefresh = locationViewModel::refreshLocation,
                onPermissionDenied = locationViewModel::onPermissionDenied,
                onBack = { navController.popBackStack() }
            )
        }

        composable(Routes.PROFILE) {
            ProfileScreen(onBack = { navController.popBackStack() })
        }

        composable(Routes.ABOUT) {
            AboutScreen(onBack = { navController.popBackStack() })
        }
    }
}