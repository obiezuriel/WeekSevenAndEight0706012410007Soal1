package com.obie.weeksevenandeight0706012410007soal1.data.container

import com.google.gson.GsonBuilder
import com.obie.weeksevenandeight0706012410007soal1.data.interceptor.AuthInterceptor
import com.obie.weeksevenandeight0706012410007soal1.data.repository.WeatherServerRepositories
import com.obie.weeksevenandeight0706012410007soal1.data.service.WeatherServerService
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


class WeatherServerContainer {
    companion object{
        val BASE_URL = "https://api.openweathermap.org/data/"
        var ACCESS_TOKEN = "9d565fb5f3ace156550562fd4a08fccc"
    }

    private val client = OkHttpClient.Builder()
        .addInterceptor(AuthInterceptor(ACCESS_TOKEN))
        .build()

    private val retrofit =  Retrofit.Builder()
        .addConverterFactory(GsonConverterFactory.create(GsonBuilder().create()))
        .baseUrl(BASE_URL)
        .client(client)
        .build()

    private val retrofitService: WeatherServerService by lazy{
        retrofit.create(WeatherServerService::class.java)
    }

    val WeatherServerRepository : WeatherServerRepositories by lazy {
        WeatherServerRepositories(retrofitService)
    }
}