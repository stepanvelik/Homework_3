package com.example.homework3.data.repository

import com.example.homework3.data.model.Country
import com.example.homework3.data.model.toDomain
import com.example.homework3.data.remote.CountriesApi

class CountriesRepository(
    private val api: CountriesApi
) {

    var cachedCountries: List<Country> = emptyList()

    suspend fun loadAll(): List<Country> {
        val list = api.getAllCountries().map { it.toDomain() }
        cachedCountries = list
        return list
    }

    suspend fun search(query: String): List<Country> =
        api.searchCountries(query).map { it.toDomain() }
}