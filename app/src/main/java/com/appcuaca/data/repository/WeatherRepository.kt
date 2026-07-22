package com.appcuaca.data.repository

import com.appcuaca.data.api.RetrofitInstance
import com.appcuaca.data.model.DayForecast
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Locale

class WeatherRepository {
    private val api = RetrofitInstance.api

    // Fungsi suspend untuk memanggil API secara asynchronous
    suspend fun getForecast(lat: Double, lon: Double): List<DayForecast> {
        // Fetch data dari API
        val response = api.getWeatherForecast(lat, lon)
        val daily = response.daily

        val forecastList = mutableListOf<DayForecast>()

        // Locale Indonesia untuk terjemahan hari dan bulan
        val localeID = Locale("id", "ID")
        val dayFormatter = DateTimeFormatter.ofPattern("EEEE", localeID) // Nama hari (Senin, Selasa)
        val dateFormatter = DateTimeFormatter.ofPattern("dd MMMM yyyy", localeID) // Tanggal (08 Juni 2026)

        // Melakukan iterasi berdasarkan index array (karena ini adalah array paralel)
        for (i in daily.time.indices) {
            // Parsing ISO 8601 (yyyy-MM-dd) ke LocalDate
            val dateObj = LocalDate.parse(daily.time[i])

            forecastList.add(
                DayForecast(
                    dayName = dateObj.format(dayFormatter),
                    dateFormatted = dateObj.format(dateFormatter),
                    tempMax = daily.temperatureMax[i],
                    tempMin = daily.temperatureMin[i],
                    precipitation = daily.precipitationSum[i],
                    rainProbability = daily.precipitationProbabilityMax[i],
                    windSpeed = daily.windSpeedMax[i],
                    uvIndex = daily.uvIndexMax[i]
                )
            )
        }

        return forecastList
    }

    suspend fun searchCity(query: String): List<com.appcuaca.data.model.CityData> {
        return try {
            val response = api.searchCity(cityName = query)
            response.results ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }
}
