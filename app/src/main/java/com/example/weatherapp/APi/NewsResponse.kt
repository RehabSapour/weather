package com.example.weatherapp.APi

data class WeatherResponse(
    val location: Location,         // بيانات المكان
    val current: Current,    // الطقس الحالي
    val forecast: Forecast          // التوقعات
)

data class Location(
    val name: String,            // اسم المدينة (Mountain View)
    val country: String,         // اسم الدولة (USA)
    val localtime: String  ,
    val lat : Double,
    val lon : Double// التوقيت المحلي (2025-09-22 22:15)
)
data class Current(
    val temp_c: Double,          // الحرارة الحالية (12 C)
    val feelslike_c: Double,     // الإحساس الفعلي (11 C)
    val condition: Condition,    // وصف الحالة (Mist, Sunny...) + أيقونة
    val wind_kph: Double,        // سرعة الرياح (6.8 km/h)
    val humidity: Int,           // نسبة الرطوبة (82 %)
    val vis_km: Double,          // الرؤية بالكيلومتر (16 KM)
    val uv: Double,
   val dewpoint_c : Double
)

// نص الحالة + الأيقونة
data class Condition(
    val text: String,            // Mist / Partly cloudy
    val icon: String             // لينك الأيقونة (//cdn.weatherapi.com/...)
)
data class Forecast(
    val forecastday: List<ForecastDay>  // قائمة الأيام المتوقعة
)

data class ForecastDay(
    val date: String,            // التاريخ (2025-09-22)
    val day: Day,                // ملخص اليوم (High/Low)
    val astro: Astro,            // شروق وغروب
    val hour: List<Hour>         // كل ساعة
)

data class Astro(
    val sunrise: String,         // شروق (05:53 AM)
    val sunset: String           // غروب (08:19 PM)
)

// ملخص اليوم
data class Day(
    val maxtemp_c: Double,       // أعلى درجة حرارة (12.7 C)
    val mintemp_c: Double,       // أقل درجة حرارة (8.9 C)
    val condition: Condition     // وصف + أيقونة
)

// لكل ساعة
data class Hour(
    val time: String,            // الساعة (12:00 AM)
    val temp_c: Double,          // الحرارة (9.7 C)
    val condition: Condition     // وصف + أيقونة
)