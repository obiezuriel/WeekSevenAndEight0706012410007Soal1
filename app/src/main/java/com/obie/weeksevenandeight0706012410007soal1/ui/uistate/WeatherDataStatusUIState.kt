package com.obie.weeksevenandeight0706012410007soal1.ui.uistate

import com.obie.weeksevenandeight0706012410007soal1.ui.model.ResponseWeather

sealed interface WeatherDataStatusUIState {
    data class Success(val data: ResponseWeather) : WeatherDataStatusUIState
    data class Error(val errorMessage: String) : WeatherDataStatusUIState
    object Loading : WeatherDataStatusUIState
    object Start : WeatherDataStatusUIState
}