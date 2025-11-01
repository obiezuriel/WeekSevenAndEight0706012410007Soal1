package com.obie.weeksevenandeight0706012410007soal1.ui.viewmodel

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.obie.weeksevenandeight0706012410007soal1.data.container.WeatherServerContainer
import com.obie.weeksevenandeight0706012410007soal1.ui.uistate.WeatherDataStatusUIState
import kotlinx.coroutines.launch

class WeatherViewModel : ViewModel() {
    private val container = WeatherServerContainer()
    private val weatherServerRepositories = container.WeatherServerRepository
    var text by mutableStateOf("")
    var weatherDataStatus: WeatherDataStatusUIState by mutableStateOf(WeatherDataStatusUIState.Start)
        private set

    fun searchCity() {
        if(text != ""){
            viewModelScope.launch {
                weatherDataStatus = WeatherDataStatusUIState.Loading
                try {
                    val response = weatherServerRepositories.getWeatherByCity(text)
                    if (response.isSuccessful) {
                        val weatherData = response.body()
                        weatherDataStatus = WeatherDataStatusUIState.Success(data = weatherData!!)
                    } else {
                        weatherDataStatus = WeatherDataStatusUIState.Error(errorMessage = "HTTP ${response.code()}")
                    }
                } catch (
                    error: Exception
                ){
                    Log.e("WeatherViewModel", "Error fetching weather data", error)
                    weatherDataStatus = WeatherDataStatusUIState.Error(errorMessage = error.message ?: "Unknown Error")
                }
            }
        }
    }

    fun getWeatherIconUrl(iconCode: String): String {
        return "https://openweathermap.org/img/wn/${iconCode}@2x.png"
    }
}