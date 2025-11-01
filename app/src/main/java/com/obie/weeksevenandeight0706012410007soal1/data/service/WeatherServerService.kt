package com.obie.weeksevenandeight0706012410007soal1.data.service

import com.obie.weeksevenandeight0706012410007soal1.ui.model.ResponseWeather
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherServerService {
    @GET("2.5/weather")
    suspend fun getWeatherByCity(
        @Query("q") cityName: String,
        @Query("appid") apiKey: String = "9d565fb5f3ace156550562fd4a08fccc",
        @Query("units") units: String = "metric"
    ): Response<ResponseWeather>
}