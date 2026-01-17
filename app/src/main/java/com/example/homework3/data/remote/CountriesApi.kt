package com.example.homework3.data.remote

import com.example.homework3.data.model.CountryDto
import retrofit2.http.GET
import retrofit2.http.Path

interface CountriesApi {

    @GET("v3.1/all")
    suspend fun getAllCountries(): List<CountryDto>

    @GET("v3.1/name/{name}")
    suspend fun searchCountries(
        @Path("name") name: String
    ): List<CountryDto>
}