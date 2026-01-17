package com.example.homework3.list

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.homework3.components.CountryItem
import androidx.compose.material.icons.filled.Refresh


@ExperimentalMaterial3Api

@Composable
fun CountriesListScreen(
    onCountryClick: (String) -> Unit,
    onFavouritesClick: () -> Unit,
    vm: CountriesListViewModel = viewModel()
) {
    var query by remember { mutableStateOf("") }

    Column {
        TopAppBar(
            title = { Text("Countries") },
            actions = {
                IconButton(onClick = { vm.refresh() }) {
                    Icon(Icons.Default.Refresh, contentDescription = "Refresh")
                }
                IconButton(onClick = onFavouritesClick) {
                    Icon(Icons.Default.Favorite, null)
                }
            }
        )


        OutlinedTextField(
            value = query,
            onValueChange = {
                query = it
                vm.search(it)
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            placeholder = { Text("Поиск страны") }
        )

        when (val state = vm.state.value) {
            CountriesUiState.Loading ->
                CircularProgressIndicator(modifier = Modifier.padding(16.dp))

            CountriesUiState.Empty ->
                Text("Ничего не найдено")

            is CountriesUiState.Error ->
                Text(state.message)

            is CountriesUiState.Success ->
                state.list.forEach { country ->
                    CountryItem(
                        country = country,
                        isFavourite = vm.favourites.contains(country),
                        onClick = { onCountryClick(country.code) },
                        onFavourite = { vm.toggleFavourite(country) }
                    )
                }
        }
    }
}