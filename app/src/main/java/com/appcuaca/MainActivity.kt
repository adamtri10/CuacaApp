package com.appcuaca


import androidx.activity.compose.setContent

import androidx.compose.foundation.layout.fillMaxSize


import android.os.Bundle
import androidx.activity.ComponentActivity

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.appcuaca.ui.screen.WeatherScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            // Menggunakan MaterialTheme untuk styling dasar Material3
            MaterialTheme {
                // Surface bertindak sebagai container utama layar
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Memanggil Composable Screen utama yang telah kita buat
                    WeatherScreen()
                }
            }
        }
    }
}