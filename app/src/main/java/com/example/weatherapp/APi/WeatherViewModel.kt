package com.example.weatherapp.APi

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class WeatherViewModel: ViewModel() {

    var state by mutableStateOf<WeatherResponse?>(null)
   private val apiService: WeatherApiService
   init {
       Log.d("viewmodel", "enter")
     val retrofit = Retrofit.Builder().baseUrl(ApiConfig.BASE_URL)
         .addConverterFactory(GsonConverterFactory.create())
         .build()
       apiService = retrofit.create(WeatherApiService::class.java)
   }

    fun getWeather(city: String){
        viewModelScope.launch {
            try {
                state = getWeatherFromRemoteDB(city)
                //Log.d("trace", "getWeather:done ")
            } catch (e: Exception) {
              //  Log.e("trace", "Error fetching weather", e)
                state = null
            }
        }
    }

    private suspend fun getWeatherFromRemoteDB(city:String) = withContext(Dispatchers.IO){ apiService.getWeatherResponse(
        apiKey = ApiConfig.API_KEY,
        city = city
    )}

}