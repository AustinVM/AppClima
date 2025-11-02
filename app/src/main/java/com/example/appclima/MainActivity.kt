package com.example.appclima

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.example.appclima.ui.WeatherScreen
import dagger.hilt.android.AndroidEntryPoint
import kotlin.getValue
import com.example.appclima.data.viewmodel.WeatherViewModel

@AndroidEntryPoint // Habilita Hilt en esta Activity
class MainActivity : ComponentActivity() {

    private val viewModel: WeatherViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(color = MaterialTheme.colorScheme.background) {
                    WeatherScreen(viewModel = viewModel)
                }
            }
        }
    }
}