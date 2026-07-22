package com.appcuaca.ui.state

import com.appcuaca.data.model.CityData
import com.appcuaca.data.model.DayForecast

// Sealed interface untuk membatasi kemungkinan state yang ada
sealed interface WeatherUiState {
    // State saat data sedang diambil
    object Loading : WeatherUiState

    // State saat data berhasil diambil, membawa list prakiraan cuaca
    data class Success(
        val forecasts: List<DayForecast>,
        val cityName: String = "Malang, Jawa Timur",
        val searchResults: List<CityData> = emptyList(),
        val isSearching: Boolean = false
    ) : WeatherUiState

    // State saat terjadi kesalahan (misal: tidak ada internet)
    data class Error(val message: String) : WeatherUiState
}
