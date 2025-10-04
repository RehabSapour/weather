package com.example.weatherapp.APi

import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApiService {
    @GET("v1/forecast.json")
    suspend fun getWeatherResponse(
        @Query("key") apiKey: String,
        @Query("q") city: String,
        @Query("days") days: Int = 7
    ): WeatherResponse
}