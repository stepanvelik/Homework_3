package com.example.homework3.list

import com.example.homework3.data.model.Country

sealed interface CountriesUiState {
    object Loading : CountriesUiState
    object Empty : CountriesUiState
    data class Error(val message: String) : CountriesUiState
    data class Success(val list: List<Country>) : CountriesUiState
}