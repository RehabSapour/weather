package com.example.weatherapp

import androidx.compose.ui.graphics.Color
import android.location.Geocoder
import android.util.Log
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember

import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.android.gms.maps.model.CameraPosition
import com.google.android.gms.maps.model.LatLng
import com.google.maps.android.compose.GoogleMap
import com.google.maps.android.compose.MapProperties
import com.google.maps.android.compose.MapType
import com.google.maps.android.compose.MapUiSettings
import com.google.maps.android.compose.Marker
import com.google.maps.android.compose.MarkerState
import com.google.maps.android.compose.rememberCameraPositionState
import java.util.Locale

@Composable
fun MapScreen(onLocationPicked: (String) -> Unit) {
    val context = LocalContext.current
    val geocoder = remember { Geocoder(context, Locale.getDefault()) }

    var searchQuery by remember { mutableStateOf("") }
    var markerState by remember { mutableStateOf<MarkerState?>(null) }
    var placeName by remember { mutableStateOf<String?>(null) }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    val cameraPositionState = rememberCameraPositionState {
        position = CameraPosition.fromLatLngZoom(LatLng(30.0444, 31.2357), 10f)
    }

    val mapUiSettings = remember {
        MapUiSettings(zoomControlsEnabled = true)
    }

    val mapProperties = remember {
        MapProperties(mapType = MapType.NORMAL)
    }

    // Search for city name and update map
    fun searchCity(city: String) {
        isLoading = true
        errorMessage = null
        try {
            val results = geocoder.getFromLocationName(city, 1)

            if (!results.isNullOrEmpty()) {
                val location = results[0]
                val latLng = LatLng(location.latitude, location.longitude)
                markerState = MarkerState(position = latLng)
                placeName = location.locality ?: city
                cameraPositionState.position = CameraPosition.fromLatLngZoom(latLng, 10f)
            } else {
                errorMessage = "City not found."
            }
        } catch (e: Exception) {
            // Log.e("MAP", "Search error", e)
            errorMessage = "Error while searching for city."
        } finally {
            isLoading = false
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        GoogleMap(
            modifier = Modifier.fillMaxSize(),
            cameraPositionState = cameraPositionState,
            properties = mapProperties,
            uiSettings = mapUiSettings,
            onMapClick = { latLng ->
                markerState = MarkerState(position = latLng)
                placeName = String.format("%.4f, %.4f", latLng.latitude, latLng.longitude)
            }
        ) {
            markerState?.let {
                Marker(state = it, title = placeName ?: "Selected Location")
            }
        }

        Row(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(16.dp)
                .background(Color.White, RoundedCornerShape(8.dp))
                .fillMaxWidth(0.9f),
            verticalAlignment = Alignment.CenterVertically
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier.weight(1f),
                placeholder = { Text("Search city...") },
                singleLine = true,
                trailingIcon = {
                    IconButton(
                        onClick = {
                            if (searchQuery.isNotBlank()) {
                                searchCity(searchQuery)
                            }
                        }
                    ) {
                        Icon(Icons.Default.Search, contentDescription = "Search")
                    }
                }
            )
        }

        errorMessage?.let {
            Text(
                text = it,
                color = Color.Red,
                modifier = Modifier
                    .align(Alignment.TopCenter)
                    .padding(top = 70.dp)
                    .background(Color.White, RoundedCornerShape(8.dp))
                    .padding(8.dp)
            )
        }

        if (isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center),
                color = Color.White
            )
        }

        //Confirm button
        Button(
            onClick = {
                markerState?.let {
                    val latLng = it.position
                    val locationStr = "${latLng.latitude},${latLng.longitude}"
                    onLocationPicked(locationStr)
                }
            },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(16.dp)
                .fillMaxWidth(),
            enabled = markerState != null && !isLoading
        ) {
            Text(
                text = if (markerState == null) "Select a location" else "Confirm location",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}




