package com.example.weatherapp

import android.Manifest.*
import android.content.pm.PackageManager
import android.os.Bundle
import android.view.animation.OvershootInterpolator
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColor
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.BottomSheetScaffold
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.rememberBottomSheetScaffoldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weatherapp.ui.theme.WeatherAppTheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.core.app.ActivityCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import coil.compose.rememberAsyncImagePainter
import com.example.weatherapp.APi.ForecastDay
import com.example.weatherapp.APi.Hour
import com.example.weatherapp.APi.WeatherViewModel
import com.google.android.gms.location.LocationServices
import kotlinx.coroutines.delay
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //enableEdgeToEdge()
        setContent {
            WeatherAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
               
                    val viewModel: WeatherViewModel = viewModel()
                      AppRoot(viewModel)
                }
            }
        }
    }
}

@Composable
fun AppRoot(viewModel: WeatherViewModel) {
    var showSplash by remember { mutableStateOf(true) }

    LaunchedEffect(Unit) {
        delay(3000L)
        showSplash = false
    }

    if (showSplash) {
        SplashAnimateScreen()
    } else {
        NavigationScreen(viewModel)
    }
}
@Composable
fun NavigationScreen(viewModel: WeatherViewModel) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "search"
    ) {
        composable("search") {
            SearchScreen { cityName ->
                navController.navigate("details/$cityName")
            }
        }

        composable("details/{city}") { backStackEntry ->
            val city = backStackEntry.arguments?.getString("city") ?: ""
            WeatherScreen(
                city = city,
                viewModel = viewModel,
                onPickLocation = {
                    navController.navigate("map")
                }
            )
        }

        composable("map") {
            MapScreen { selectedLocation ->
                navController.navigate("details/$selectedLocation") {
                    popUpTo("details/{city}") {
                        inclusive = true
                    }
                }
            }
        }
    }
}



//@Preview
@Composable
fun SplashAnimateScreen() {
    val scale = remember { Animatable(0f) }
    // Logo scale animation
    LaunchedEffect(key1 = true) {
        scale.animateTo(
            targetValue = 0.5f,
            animationSpec = tween(
                durationMillis = 500,
                easing = { OvershootInterpolator(2f).getInterpolation(it) }
            )
        )
        delay(3000L) // splash duration
    }

    // Infinite color animation for text
    val infiniteTransition = rememberInfiniteTransition(label = "infinite transition")
    val animatedColor by infiniteTransition.animateColor(
        initialValue = Color(0xFFAF8D10),
        targetValue = Color(0xFF4285F4),
        animationSpec = infiniteRepeatable(
            tween(1000),
            RepeatMode.Reverse
        ),
        label = "color"
    )

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xff2e335a))
    ) {
        // App Logo
        Image(
            painter = painterResource(R.drawable.circle_weather_logo),
            contentDescription = "Splash Image",
            modifier = Modifier
                .width(250.dp)
                .height(250.dp)
                .scale(scale.value)
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Animated Text
        Text(
            text = "Weather Flow",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = animatedColor
        )

        Text(
            text = "Predict & Plan",
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.White.copy(alpha = 0.8f),
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}
@Composable
//@Preview
fun WeeklyForcastItem(forcastDay: ForecastDay) {
    Column(
        modifier = Modifier
            .height(150.dp)
            .clip(RoundedCornerShape(30.dp))
            .background(Color(0x3248319d))
            .border(2.dp, color = Color(0x961f1d47), RoundedCornerShape(30.dp))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = formatDay(forcastDay.date),
            color = Color.White,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.weight(1f))
        Image(
            painter = rememberAsyncImagePainter("https:${forcastDay.day.condition.icon}"),
            contentDescription = null,
            modifier = Modifier.size(60.dp)
        )
        Spacer(modifier = Modifier.weight(1f))
        Text(
            text = "${forcastDay.day.maxtemp_c} °C",
            color = Color.White,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun HourlyForcastItem(hour: Hour) {
    Column(
        modifier = Modifier
            .height(150.dp)
            .clip(RoundedCornerShape(30.dp))
            .background(Color(0x3248319d))
            .border(2.dp, color = Color(0x961f1d47), RoundedCornerShape(30.dp))
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = formatHour(hour.time),
            color = Color.White,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold
        )

        Spacer(modifier = Modifier.weight(1f))
        Image(
            painter = rememberAsyncImagePainter("https:${hour.condition.icon}"),
            contentDescription = null,
            modifier = Modifier.size(60.dp)
        )
        Spacer(modifier = Modifier.weight(1f))
        Text(
            text = "${hour.temp_c} °C",
            color = Color.White,
            fontSize = 12.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

fun formatDay(date: String): String {
    val inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd")
    val outputFormatter = DateTimeFormatter.ofPattern("EEE") // Wed
    val localDate = LocalDate.parse(date, inputFormatter)
    return localDate.format(outputFormatter)
}
fun formatHour(time: String): String {
    // time بيجي كده: "2025-09-24 00:00"
    val inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm", Locale.ENGLISH)
    val outputFormatter = DateTimeFormatter.ofPattern("hh: a", Locale.ENGLISH) // hh عشان 12-hour
    val dateTime = LocalDateTime.parse(time, inputFormatter)

    // النتيجة: "12 AM" -> نخليها "12:AM"
    return dateTime.format(outputFormatter)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen(city: String, onPickLocation: () -> Unit, viewModel: WeatherViewModel) {
    val state = rememberBottomSheetScaffoldState()
    var selectedIndex by remember { mutableStateOf(0) }
    val vm = viewModel

    LaunchedEffect(Unit) {
        vm.getWeather(city)
    }

    val weatherResponse = vm.state
    val hourlyList = weatherResponse?.forecast?.forecastday?.first()?.hour
    val weeklyList = weatherResponse?.forecast?.forecastday
    val current = weatherResponse?.current


    if (weatherResponse == null) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xff2e335a)),
            contentAlignment = Alignment.Center
        ) {
            CircularProgressIndicator(
                color = Color.White,
                strokeWidth = 4.dp,
                modifier = Modifier.size(60.dp)
            )
        }
    } else {

        BottomSheetScaffold(
            sheetContent = {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.linearGradient(
                                listOf(
                                    Color(0xff2e335a),
                                    Color(0xff45278b)
                                )
                            )
                        ),

                    ) {
                    Column {
                        Row()
                        {
                            AnimatedVisibility(
                                visible = selectedIndex == 0,
                                enter = slideInHorizontally(
                                    initialOffsetX = { -300 },
                                    animationSpec = tween(400, easing = LinearEasing)
                                ),
                                exit = slideOutHorizontally(
                                    animationSpec = tween(50, easing = LinearEasing),
                                    targetOffsetX = { -300 })
                            ) {
                                LazyRow(
                                    modifier = Modifier.padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {

                                    items(hourlyList!!) { hour ->
                                        HourlyForcastItem(hour)
                                    }
                                }
                            }

                            AnimatedVisibility(
                                visible = selectedIndex == 1,
                                enter = slideInHorizontally(
                                    initialOffsetX = { -300 },
                                    animationSpec = tween(400, easing = LinearEasing)
                                ),
                                exit = slideOutHorizontally(
                                    animationSpec = tween(50, easing = LinearEasing),
                                    targetOffsetX = { -300 })
                            ) {

                                LazyRow(
                                    modifier = Modifier.padding(16.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    items(weeklyList!!) { day ->
                                        WeeklyForcastItem(day)
                                    }
                                }
                            }
                        }
                        BottomScreen(current!!, weatherResponse.forecast.forecastday[0].astro)
                    }
                }
            },
            Modifier,
            scaffoldState = state,
            sheetPeekHeight = 380.dp,
            sheetDragHandle = {
                TabRow(
                    selectedTabIndex = selectedIndex,
                    contentColor = Color(0xff45478b),
                    containerColor = Color(0xff45478b),
                    indicator = { tapPosition ->
                        TabRowDefaults.Indicator(
                            Modifier.tabIndicatorOffset(tapPosition[selectedIndex]),
                            color = Color(0xFFE8B31A)
                        )
                    }
                ) {

                    Tab(
                        selected = (selectedIndex == 0),
                        interactionSource = remember { MutableInteractionSource() },
                        modifier = Modifier,
                        onClick = {
                            selectedIndex = 0
                        }
                    ) {

                        Text(
                            text = "Hourly Forecast",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 15.sp,
                            color = Color.White,
                            modifier = Modifier.padding(vertical = 16.dp)
                        )
                    }

                    Tab(
                        selected = (selectedIndex == 1),
                        interactionSource = remember { MutableInteractionSource() },
                        modifier = Modifier,
                        onClick = {
                            selectedIndex = 1
                        }
                    ) {

                        Text(
                            text = "Weekly Forecast",
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 15.sp,
                            color = Color.White,
                            modifier = Modifier.padding(vertical = 16.dp)
                        )
                    }
                }
            }
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                Image(
                    painter = painterResource(R.drawable.mainbk),
                    contentDescription = null,
                    contentScale = ContentScale.FillBounds,
                    modifier = Modifier.fillMaxSize()
                )
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 30.dp)
                        .padding(top = 40.dp)
                ) {

                    LocationButton {
                        onPickLocation()
                    }
                    Text(
                        text = weatherResponse.location.name,
                        modifier = Modifier.fillMaxWidth(),
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 34.sp,
                        textAlign = TextAlign.Center,
                        color = Color.White
                    )
                    Text(
                        text = weatherResponse.current.temp_c.toString(),
                        modifier = Modifier.fillMaxWidth(),
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 60.sp,
                        textAlign = TextAlign.Center,
                        color = Color.White
                    )
                    Text(
                        text = weatherResponse.current.condition.text,
                        modifier = Modifier.fillMaxWidth(),
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 20.sp,
                        textAlign = TextAlign.Center,
                        color = Color.White
                    )
                    Text(
                        text = "H:${weatherResponse.forecast.forecastday[0].day.maxtemp_c}   L:${weatherResponse.forecast.forecastday[0].day.mintemp_c}",
                        modifier = Modifier.fillMaxWidth(),
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 20.sp,
                        textAlign = TextAlign.Center,
                        color = Color.White
                    )
                }
            }
        }

    }
}

@Composable
fun LocationButton(onClick: () -> Unit) {
    IconButton(
        onClick = onClick,
        modifier = Modifier
            .size(60.dp)
            .clip(CircleShape)
            .background(Color(0xff45478b))
    ) {
        Icon(
            imageVector = Icons.Default.LocationOn,
            contentDescription = "Pick location",
            tint = Color.White,
            modifier = Modifier.size(32.dp)
        )
    }
}


@Composable
fun SearchScreen(onSearch: (String) -> Unit) {
    val context = LocalContext.current
    val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)
    var isAskingChoice by remember { mutableStateOf(true) }
    var isLoading by remember { mutableStateOf(false) }

    // Launcher for permission
    val launcher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            isLoading = true
            // Get location
            if (ActivityCompat.checkSelfPermission(context, permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
                fusedLocationClient.lastLocation.addOnSuccessListener { location ->
                    if (location != null) {
                        onSearch("${location.latitude},${location.longitude}")
                    } else {
                        Toast.makeText(context, "Couldn't get location", Toast.LENGTH_SHORT).show()
                    }
                    isLoading = false
                }
            }
        } else {
            Toast.makeText(context, "Please allow location to use this feature", Toast.LENGTH_LONG)
                .show()
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {

        Image(
            painter = painterResource(R.drawable.mainbk),
            contentDescription = null,
            contentScale = ContentScale.FillBounds,
            modifier = Modifier.fillMaxSize()
        )

        when {
            isLoading -> {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = Color.White)
                }
            }

            isAskingChoice -> {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color(0xAA000000))
                        .padding(32.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "How would you like to get the weather?",
                        color = Color.White,
                        fontSize = 18.sp
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    Button(
                        onClick = {
                            isAskingChoice = false
                        },
                        modifier = Modifier.width(300.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6A5AE0))
                    ) {
                        Text("Enter city name", color = Color.White)
                    }
                    Spacer(modifier = Modifier.height(16.dp))
                    Button(
                        onClick = {
                            launcher.launch(permission.ACCESS_FINE_LOCATION)
                        },
                        modifier = Modifier.width(300.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4A90E2))
                    ) {
                        Text("Use current location", color = Color.White)
                    }
                }
            }

            else -> {
                // search by city name screen
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = 10.dp, start = 16.dp, end = 16.dp),
                    verticalArrangement = Arrangement.Top,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Box(
                        modifier = Modifier
                            .fillMaxWidth(),
                        contentAlignment = Alignment.CenterEnd
                    ) {
                        FloatingActionButton(
                            onClick = { isAskingChoice = true },
                            containerColor = Color(0xFF45478B),
                            shape = CircleShape,
                            modifier = Modifier.size(48.dp)
                        ) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                contentDescription = "Back",
                                tint = Color.White
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    SearchTextField(onSearch)
                }

            }
        }
    }
}

@Composable
fun SearchTextField(onSearch: (String) -> Unit){

    val focusManager = LocalFocusManager.current
    var searchQuery by remember { mutableStateOf("") }

    OutlinedTextField(
        value = searchQuery,
        onValueChange = { searchQuery = it },
        modifier = Modifier.fillMaxWidth(),
        placeholder = { Text("Enter city name...", color = Color(0x99FFFFFF)) },
        singleLine = true,
        keyboardOptions = KeyboardOptions.Default.copy(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(
            onSearch = {
                focusManager.clearFocus()
                if (searchQuery.isNotBlank()) onSearch(searchQuery)
            }
        ),
        trailingIcon = {
            IconButton(onClick = {
                focusManager.clearFocus()
                if (searchQuery.isNotBlank()) onSearch(searchQuery)
            }) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search",
                    tint = Color.White
                )
            }
        },
        colors = OutlinedTextFieldDefaults.colors(
            unfocusedBorderColor = Color.White,
            focusedTextColor = Color.White,
            unfocusedTextColor = Color.White,
            focusedBorderColor = Color.LightGray,
        )
    )
}


