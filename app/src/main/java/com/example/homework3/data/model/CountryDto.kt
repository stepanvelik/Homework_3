package com.example.homework3.data.model

data class CountryDto(
    val cca2: String,
    val name: NameDto,
    val capital: List<String>?,
    val region: String,
    val population: Long,
    val flags: FlagsDto
)

data class NameDto(
    val common: String
)

data class FlagsDto(
    val png: String
)