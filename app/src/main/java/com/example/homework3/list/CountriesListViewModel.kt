package com.example.homework3.list

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.homework3.data.model.Country
import com.example.homework3.data.remote.ApiFactory
import com.example.homework3.data.repository.CountriesRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class CountriesListViewModel : ViewModel() {

    private val repository =
        CountriesRepository(ApiFactory.api)

    var state = mutableStateOf<CountriesUiState>(CountriesUiState.Loading)
        private set

    private var searchJob: Job? = null
    private var lastQuery: String = ""

    val favourites = mutableStateListOf<Country>()

    init {
        load()
    }

    fun load() {
        viewModelScope.launch {
            state.value = CountriesUiState.Loading
            try {
                val list = repository.loadAll()
                state.value =
                    if (list.isEmpty())
                        CountriesUiState.Empty
                    else
                        CountriesUiState.Success(list)
            } catch (e: Exception) {
                state.value = CountriesUiState.Error("Ничего не найдено")
            }
        }
    }

    fun search(query: String) {
        lastQuery = query
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            delay(400)

            if (query.isBlank()) {
                state.value =
                    CountriesUiState.Success(repository.cachedCountries)
                return@launch
            }

            try {
                val result = repository.search(query)
                state.value =
                    if (result.isEmpty())
                        CountriesUiState.Empty
                    else
                        CountriesUiState.Success(result)
            } catch (e: Exception) {
                state.value = CountriesUiState.Error("Ничего не найдено")
            }
        }
    }

    fun refresh() {
        if (lastQuery.isBlank()) {
            load()
        } else {
            search(lastQuery)
        }
    }

    fun toggleFavourite(country: Country) {
        if (favourites.contains(country))
            favourites.remove(country)
        else
            favourites.add(country)
    }
}
