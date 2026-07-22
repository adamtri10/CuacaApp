package com.appcuaca.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.tooling.preview.Preview
import com.appcuaca.ui.theme.AppCuacaTheme
import com.appcuaca.data.model.DayForecast
import com.appcuaca.ui.state.WeatherUiState
import com.appcuaca.ui.viewmodel.WeatherViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen(
    viewModel: WeatherViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    var selectedForecast by remember { mutableStateOf<DayForecast?>(null) }
    val sheetState = rememberModalBottomSheetState()
    var showBottomSheet by remember { mutableStateOf(false) }

    Box(modifier = Modifier.fillMaxSize()) {
        WeatherContent(
            uiState = uiState,
            onRetry = { viewModel.fetchWeather() },
            onSearch = { viewModel.searchCity(it) },
            onCitySelected = { viewModel.selectCity(it) },
            onForecastClick = {
                selectedForecast = it
                showBottomSheet = true
            }
        )

        if (showBottomSheet && selectedForecast != null) {
            ModalBottomSheet(
                onDismissRequest = { showBottomSheet = false },
                sheetState = sheetState
            ) {
                WeatherDetailContent(selectedForecast!!)
            }
        }
    }
}

@Composable
fun WeatherContent(
    uiState: WeatherUiState,
    onRetry: () -> Unit,
    onSearch: (String) -> Unit,
    onCitySelected: (com.appcuaca.data.model.CityData) -> Unit,
    onForecastClick: (DayForecast) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5))
    ) {
        HeaderSection(
            cityName = if (uiState is WeatherUiState.Success) uiState.cityName else "Memuat...",
            onSearch = onSearch,
            searchResults = if (uiState is WeatherUiState.Success) uiState.searchResults else emptyList(),
            isSearching = if (uiState is WeatherUiState.Success) uiState.isSearching else false,
            onCitySelected = onCitySelected
        )

        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.TopCenter
        ) {
            when (uiState) {
                is WeatherUiState.Loading -> {
                    CircularProgressIndicator(
                        modifier = Modifier
                            .padding(top = 64.dp)
                            .size(48.dp)
                    )
                }
                is WeatherUiState.Error -> {
                    ErrorSection(
                        message = uiState.message,
                        onRetry = onRetry
                    )
                }
                is WeatherUiState.Success -> {
                    LazyColumn(
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        items(uiState.forecasts) { forecast ->
                            WeatherCard(forecast, onClick = { onForecastClick(forecast) })
                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HeaderSection(
    cityName: String,
    onSearch: (String) -> Unit,
    searchResults: List<com.appcuaca.data.model.CityData>,
    isSearching: Boolean,
    onCitySelected: (com.appcuaca.data.model.CityData) -> Unit
) {
    var query by remember { mutableStateOf("") }
    var active by remember { mutableStateOf(false) }

    val gradientColors = listOf(Color(0xFF81D4FA), Color(0xFFB3E5FC))

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(Brush.verticalGradient(gradientColors))
            .padding(bottom = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        SearchBar(
            query = query,
            onQueryChange = {
                query = it
                onSearch(it)
            },
            onSearch = { active = false },
            active = active,
            onActiveChange = { active = it },
            placeholder = { Text("Cari kota...") },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
            modifier = Modifier
                .padding(horizontal = 16.dp, vertical = 8.dp)
                .fillMaxWidth()
        ) {
            if (isSearching) {
                Box(modifier = Modifier.fillMaxWidth().padding(16.dp), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            } else {
                LazyColumn {
                    items(searchResults) { city ->
                        ListItem(
                            headlineContent = { Text(city.name) },
                            supportingContent = { Text("${city.admin1 ?: ""}, ${city.country ?: ""}") },
                            leadingContent = { Icon(Icons.Default.LocationCity, contentDescription = null) },
                            modifier = Modifier.clickable {
                                onCitySelected(city)
                                active = false
                                query = ""
                            }
                        )
                    }
                }
            }
        }

        if (!active) {
            Spacer(modifier = Modifier.height(8.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = Icons.Default.LocationOn,
                    contentDescription = "Location",
                    tint = Color(0xFF0277BD)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = cityName,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF01579B)
                )
            }
        }
    }
}

@Composable
fun WeatherCard(forecast: DayForecast, onClick: () -> Unit) {
    val weatherIcon = when {
        forecast.precipitation > 5.0 -> Icons.Default.Thunderstorm
        forecast.precipitation >= 1.0 -> Icons.Default.Cloud
        else -> Icons.Default.WbSunny
    }

    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.elevatedCardColors(containerColor = Color.White)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(text = forecast.dayName, fontWeight = FontWeight.Bold, fontSize = 20.sp)
                    Text(text = forecast.dateFormatted, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
                }
                Icon(
                    imageVector = weatherIcon,
                    contentDescription = null,
                    modifier = Modifier.size(48.dp),
                    tint = if (forecast.precipitation > 5.0) Color.DarkGray else Color(0xFFFFA000)
                )
            }
            HorizontalDivider(modifier = Modifier.padding(vertical = 12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                WeatherInfoItem(Icons.Default.Thermostat, "${forecast.tempMax}°C", Color.Red)
                WeatherInfoItem(Icons.Default.Thermostat, "${forecast.tempMin}°C", Color.Blue)
            }
        }
    }
}

@Composable
fun WeatherInfoItem(icon: ImageVector, text: String, tint: Color) {
    Row(verticalAlignment = Alignment.CenterVertically) {
        Icon(imageVector = icon, contentDescription = null, tint = tint, modifier = Modifier.size(20.dp))
        Text(text = text, fontWeight = FontWeight.Bold, color = tint)
    }
}

@Composable
fun WeatherDetailContent(forecast: DayForecast) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp)
            .padding(bottom = 32.dp)
    ) {
        Text(
            text = "Detail Cuaca: ${forecast.dayName}",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold
        )
        Text(text = forecast.dateFormatted, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
        
        Spacer(modifier = Modifier.height(24.dp))
        
        DetailRow(Icons.Default.Thermostat, "Suhu Maksimal", "${forecast.tempMax}°C", Color.Red)
        DetailRow(Icons.Default.Thermostat, "Suhu Minimal", "${forecast.tempMin}°C", Color.Blue)
        DetailRow(Icons.Default.WaterDrop, "Curah Hujan", "${forecast.precipitation} mm", Color(0xFF29B6F6))
        DetailRow(Icons.Default.Umbrella, "Probabilitas Hujan", "${forecast.rainProbability}%", Color(0xFF5C6BC0))
        DetailRow(Icons.Default.Air, "Kecepatan Angin", "${forecast.windSpeed} km/h", Color.Gray)
        DetailRow(Icons.Default.WbSunny, "Indeks UV", "${forecast.uvIndex}", Color(0xFFFBC02D))
    }
}

@Composable
fun DetailRow(icon: ImageVector, label: String, value: String, tint: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(imageVector = icon, contentDescription = null, tint = tint, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(16.dp))
            Text(text = label, style = MaterialTheme.typography.bodyLarge)
        }
        Text(text = value, style = MaterialTheme.typography.bodyLarge, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun ErrorSection(message: String, onRetry: () -> Unit) {
    Column(
        modifier = Modifier.padding(32.dp).fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(Icons.Default.Warning, contentDescription = null, tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(48.dp))
        Spacer(modifier = Modifier.height(16.dp))
        Text(text = message, color = MaterialTheme.colorScheme.error, textAlign = androidx.compose.ui.text.style.TextAlign.Center)
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = onRetry) { Text("Coba Lagi") }
    }
}

@Preview(showBackground = true)
@Composable
fun WeatherScreenPreview() {
    val sampleForecasts = listOf(
        DayForecast("Senin", "08 Juni 2026", 32.0, 24.0, 0.0, 10, 12.0, 5.0)
    )
    AppCuacaTheme {
        WeatherContent(
            uiState = WeatherUiState.Success(sampleForecasts),
            onRetry = {},
            onSearch = {},
            onCitySelected = {},
            onForecastClick = {}
        )
    }
}
