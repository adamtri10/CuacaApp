package com.appcuaca.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.appcuaca.data.model.CityData
import com.appcuaca.data.repository.WeatherRepository
import com.appcuaca.ui.state.WeatherUiState
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class WeatherViewModel : ViewModel() {

    private val repository = WeatherRepository()
    private val _uiState = MutableStateFlow<WeatherUiState>(WeatherUiState.Loading)
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()

    private var searchJob: Job? = null
    private var currentLat: Double = -7.9797
    private var currentLon: Double = 112.6304
    private var currentCityName: String = "Malang, Jawa Timur"

    init {
        fetchWeather()
    }

    fun fetchWeather() {
        viewModelScope.launch {
            val currentState = _uiState.value
            val searchResults = if (currentState is WeatherUiState.Success) currentState.searchResults else emptyList()
            
            _uiState.value = WeatherUiState.Loading
            try {
                val forecasts = repository.getForecast(currentLat, currentLon)
                _uiState.value = WeatherUiState.Success(
                    forecasts = forecasts,
                    cityName = currentCityName,
                    searchResults = searchResults
                )
            } catch (e: Exception) {
                _uiState.value = WeatherUiState.Error(
                    message = "Gagal mengambil data cuaca: ${e.localizedMessage}"
                )
            }
        }
    }

    fun searchCity(query: String) {
        searchJob?.cancel()
        if (query.length < 3) {
            updateSearchState(emptyList(), false)
            return
        }

        searchJob = viewModelScope.launch {
            delay(500) // Debounce
            updateSearchState(isSearching = true)
            val results = repository.searchCity(query)
            updateSearchState(results, false)
        }
    }

    private fun updateSearchState(results: List<CityData>? = null, isSearching: Boolean? = null) {
        val currentState = _uiState.value
        if (currentState is WeatherUiState.Success) {
            _uiState.value = currentState.copy(
                searchResults = results ?: currentState.searchResults,
                isSearching = isSearching ?: currentState.isSearching
            )
        }
    }

    fun selectCity(city: CityData) {
        currentLat = city.latitude
        currentLon = city.longitude
        currentCityName = "${city.name}, ${city.admin1 ?: city.country}"
        fetchWeather()
    }
}
