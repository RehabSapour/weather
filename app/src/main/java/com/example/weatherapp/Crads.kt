package com.example.weatherapp
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.graphics.Color
import com.example.weatherapp.APi.Astro
import com.example.weatherapp.APi.Current
@Composable
fun Humidity(humidity: Int, dewPoint: Double) {
    Column(
        modifier = Modifier
            .size(164.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(
                Brush.linearGradient(
                    listOf(
                        Color(0xff2e335a),
                        Color(0xff1c1b33) //
                    )
                )
            )
            .padding(top = 20.dp, start = 8.dp, end = 8.dp)
    ) {
        Row(
            modifier = Modifier,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.humidity),
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = "HUMIDITY",
                Modifier,
                color = Color(0xff6b6b78),
                fontWeight = FontWeight.SemiBold
            )
        }
        Text(
            text = "$humidity %",
            modifier = Modifier.padding(bottom = 10.dp),
            fontWeight = FontWeight.SemiBold,
            fontSize = 30.sp,
            color = Color.White
        )

        Text(
            text = "The dew point is $dewPoint °C right now",
            modifier = Modifier,
            fontSize = 12.sp,
            color = Color.White
        )


    }
}


@Composable
fun Visibility(visKm: Double) {
    val visibilityDescription = when {
        visKm >= 10 -> "Excellent visibility"
        visKm >= 5 -> "Good visibility"
        visKm >= 2 -> "Moderate visibility"
        else -> "Poor visibility"
    }
    Column(
        modifier = Modifier
            .size(164.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(
                Brush.linearGradient(
                    listOf(
                        Color(0xff2e335a),
                        Color(0xff1c1b33) //
                    )
                )
            )
            .padding(top = 20.dp, start = 8.dp, end = 8.dp)
    ) {
        Row(
            modifier = Modifier,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.visibility),
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = "Visibility",
                Modifier,
                color = Color(0xff6b6b78),
                fontWeight = FontWeight.SemiBold
            )
        }
        Text(
            text = "$visKm KM",
            modifier = Modifier.padding(bottom = 10.dp),
            fontWeight = FontWeight.SemiBold,
            fontSize = 30.sp,
            color = Color.White
        )

        Text(
            text = visibilityDescription,
            modifier = Modifier,
            fontSize = 12.sp,
            color = Color.White
        )


    }
}


@Composable
fun UVIndex(uv: Double) {
    val uvText =  when {
        uv <= 2 -> "Low"
        uv <= 5 -> "Moderate"
        uv <= 7 -> "High"
        uv <= 10 -> "Very High"
        else -> "Extreme"
    }
    Column(
        modifier = Modifier
            .size(164.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(
                Brush.linearGradient(
                    listOf(
                        Color(0xff2e335a),
                        Color(0xff1c1b33) //
                    )
                )
            )
            .padding(top = 20.dp, start = 8.dp, end = 8.dp)
    ) {
        Row(
            modifier = Modifier,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.uv_index),
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = "UV INDEX",
                Modifier,
                color = Color(0xff6b6b78),
                fontWeight = FontWeight.SemiBold
            )
        }
        Text(
            text = "$uv",
            modifier = Modifier.padding(bottom = 10.dp),
            fontWeight = FontWeight.SemiBold,
            fontSize = 30.sp,
            color = Color.White
        )

        Text(
            text = uvText,
            modifier = Modifier,
            fontSize = 16.sp,
            color = Color.White
        )


    }
}


@Composable
fun Sunrise(astro: Astro) {
    Column(
        modifier = Modifier
            .size(164.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(
                Brush.linearGradient(
                    listOf(
                        Color(0xff2e335a),
                        Color(0xff1c1b33) //
                    )
                )
            )
            .padding(top = 20.dp, start = 8.dp, end = 8.dp)
    ) {
        Row(
            modifier = Modifier,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.sunrise),
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = "SUNRISE",
                Modifier,
                color = Color(0xff6b6b78),
                fontWeight = FontWeight.SemiBold
            )
        }
        Text(
            text = astro.sunrise,
            modifier = Modifier.padding(top = 5.dp , bottom = 10.dp),
            fontWeight = FontWeight.SemiBold,
            fontSize = 20.sp,
            color = Color.White
        )
        Image(
            painter = painterResource(R.drawable.yellowsun),
            contentDescription = null,
            modifier = Modifier
                .fillMaxWidth()
                .size(40.dp)

        )

        Text(
            text = "subset : ${astro.sunset}",
            modifier = Modifier.padding(top = 10.dp),
            fontSize = 16.sp,
            color = Color(0xff6b6b78)
        )


    }
}


@Composable
fun Wind(windKph: Double) {
    Column(
        modifier = Modifier
            .size(164.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(
                Brush.linearGradient(
                    listOf(
                        Color(0xff2e335a),
                        Color(0xff1c1b33) //
                    )
                )
            )
            .padding(top = 20.dp, start = 8.dp, end = 8.dp)
    ) {
        Row(
            modifier = Modifier,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.wind),
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = "WIND",
                Modifier,
                color = Color(0xff6b6b78),
                fontWeight = FontWeight.SemiBold
            )
        }
        Text(
            text = "$windKph km/h",
            modifier = Modifier.padding(top = 5.dp , bottom = 10.dp),
            fontWeight = FontWeight.SemiBold,
            fontSize = 28.sp,
            color = Color.White
        )
    }
}
@Composable
fun TempretureWidget(current: Current) {
    val diff = (current.feelslike_c - current.temp_c)

    val description = when {
        diff > 1 -> "Feels warmer than actual temperature"
        diff < -1 -> "Feels cooler than actual temperature"
        else -> "Similar to the actual temperature"
    }
    Column(
        modifier = Modifier
            .size(164.dp)
            .clip(RoundedCornerShape(22.dp))
            .background(
                Brush.linearGradient(
                    listOf(
                        Color(0xff2e335a),
                        Color(0xff1c1b33) //
                    )
                )
            )
            .padding(top = 20.dp, start = 8.dp, end = 8.dp)
    ) {
        Row(
            modifier = Modifier,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.tempreture),
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = "FEELS LIKE",
                Modifier,
                color = Color(0xff6b6b78),
                fontWeight = FontWeight.SemiBold
            )
        }
        Text(
            text = "${current.feelslike_c} °C",
            modifier = Modifier.padding(bottom = 10.dp),
            fontWeight = FontWeight.SemiBold,
            fontSize = 30.sp,
            color = Color.White
        )

        Text(
            text = description,
            modifier = Modifier,
            fontSize = 12.sp,
            color = Color.White
        )
    }
}

@Composable
fun BottomScreen(current: Current, astro: Astro){
    LazyVerticalGrid(
        columns = GridCells.Fixed(2),
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item{
            UVIndex(current.uv)
        }
        item{
           Sunrise(astro)
        }
        item{
            Wind(current.wind_kph)
        }

        item{
            TempretureWidget(current)
        }
        item{
            Humidity(current.humidity,
                    dewPoint = current.dewpoint_c )// comes from WeatherAPI)
        }
        item{
            Visibility(current.vis_km)
        }



    }
}