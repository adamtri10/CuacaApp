package com.appcuaca.data.api

import com.appcuaca.data.model.CityResponse
import com.appcuaca.data.model.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query
import retrofit2.http.Url

interface WeatherApiService {
    // Menarik data cuaca 7 hari ke depan secara dinamis
    @GET("v1/forecast")
    suspend fun getWeatherForecast(
        @Query("latitude") lat: Double,
        @Query("longitude") lon: Double,
        @Query("daily") daily: String = "temperature_2m_max,temperature_2m_min,precipitation_sum,precipitation_probability_max,wind_speed_10m_max,uv_index_max",
        @Query("timezone") timezone: String = "Asia/Bangkok",
        @Query("forecast_days") days: Int = 7
    ): WeatherResponse

    // Geocoding API untuk mencari koordinat kota
    @GET
    suspend fun searchCity(
        @Url url: String = "https://geocoding-api.open-meteo.com/v1/search",
        @Query("name") cityName: String,
        @Query("count") count: Int = 5,
        @Query("language") language: String = "id"
    ): CityResponse
}
