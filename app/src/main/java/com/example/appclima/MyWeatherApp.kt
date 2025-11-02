package com.example.appclima

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp // <-- Hilt usa esto para empezar
class MyWeatherApp : Application() {}