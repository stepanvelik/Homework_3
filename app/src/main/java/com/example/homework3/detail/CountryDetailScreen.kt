package com.example.homework3.detail

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.homework3.data.model.Country
import com.example.homework3.list.CountriesListViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CountryDetailScreen(
    code: String,
    vm: CountriesListViewModel,
    onBack: () -> Unit
) {
    val country: Country? =
        (vm.state.value as? com.example.homework3.list.CountriesUiState.Success)
            ?.list
            ?.firstOrNull { it.code == code }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Детали страны") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, null)
                    }
                }
            )
        }
    ) { padding ->

        if (country == null) {
            Text(
                text = "Страна не найдена",
                modifier = Modifier.padding(padding)
            )
        } else {
            Column(
                modifier = Modifier
                    .padding(padding)
                    .padding(16.dp)
            ) {

                Image(
                    painter = rememberAsyncImagePainter(country.flagUrl),
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(180.dp)
                )

                Spacer(modifier = Modifier.height(16.dp))

                Card(
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {

                        Text(
                            text = country.name,
                            style = MaterialTheme.typography.headlineSmall
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Text("Регион: ${country.region}")
                        Text("Столица: ${country.capital}")
                        Text("Население: ${country.population}")

                    }
                }
            }
        }
    }
}
