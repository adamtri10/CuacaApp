package com.appcuaca.data.model

import com.google.gson.annotations.SerializedName

// 1. Mapping dari response utama JSON
data class WeatherResponse(
    @SerializedName("daily")
    val daily: DailyWeather
)

// Mapping dari Geocoding API
data class CityResponse(
    @SerializedName("results")
    val results: List<CityData>?
)

data class CityData(
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val country: String?,
    @SerializedName("admin1")
    val admin1: String? // Provinsi/State
)

// 2. Mapping dari object "daily" yang berisi array paralel
data class DailyWeather(
    @SerializedName("time")
    val time: List<String>,

    @SerializedName("temperature_2m_max")
    val temperatureMax: List<Double>,

    @SerializedName("temperature_2m_min")
    val temperatureMin: List<Double>,

    @SerializedName("precipitation_sum")
    val precipitationSum: List<Double>,

    @SerializedName("precipitation_probability_max")
    val precipitationProbabilityMax: List<Int>,

    @SerializedName("wind_speed_10m_max")
    val windSpeedMax: List<Double>,

    @SerializedName("uv_index_max")
    val uvIndexMax: List<Double>
)

// 3. Data class UI-friendly (Hasil transformasi di Repository)
data class DayForecast(
    val dayName: String,          // Contoh: "Senin"
    val dateFormatted: String,    // Contoh: "08 Juni 2026"
    val tempMax: Double,
    val tempMin: Double,
    val precipitation: Double,
    val rainProbability: Int,
    val windSpeed: Double,
    val uvIndex: Double
)
