package com.example.homework3.navigation

import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.homework3.detail.CountryDetailScreen
import com.example.homework3.favourites.FavouritesScreen
import com.example.homework3.list.CountriesListScreen
import com.example.homework3.list.CountriesListViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavGraph() {

    val navController = rememberNavController()

    val vm: CountriesListViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "list"
    ) {

        composable("list") {
            CountriesListScreen(
                vm = vm,
                onCountryClick = { code ->
                    navController.navigate("detail/$code")
                },
                onFavouritesClick = {
                    navController.navigate("favourites")
                }
            )
        }

        composable("detail/{code}") { backStack ->
            CountryDetailScreen(
                code = backStack.arguments?.getString("code") ?: "",
                vm = vm,
                onBack = { navController.popBackStack() }
            )
        }

        composable("favourites") {
            FavouritesScreen(
                vm = vm,
                onCountryClick = { code ->
                    navController.navigate("detail/$code")
                },
                onBack = { navController.popBackStack() }
            )
        }
    }
}
