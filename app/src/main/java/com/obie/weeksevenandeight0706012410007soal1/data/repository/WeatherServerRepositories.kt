package com.obie.weeksevenandeight0706012410007soal1.data.repository

import com.obie.weeksevenandeight0706012410007soal1.data.service.WeatherServerService
import com.obie.weeksevenandeight0706012410007soal1.ui.model.ResponseWeather
import retrofit2.Response

class WeatherServerRepositories(private val service: WeatherServerService) {
    suspend fun getWeatherByCity(cityName: String) : Response<ResponseWeather>{
        return service.getWeatherByCity(cityName)
    }
}