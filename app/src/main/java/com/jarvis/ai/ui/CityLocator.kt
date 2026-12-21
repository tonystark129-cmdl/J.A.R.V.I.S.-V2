package com.jarvis.ai.ui

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

data class CityLocation(
    val name: String,
    val latitude: Double,
    val longitude: Double
)

suspend fun findCityLocation(city: String): CityLocation? =
    withContext(Dispatchers.IO) {
        try {
            val query = URLEncoder.encode(city, "UTF-8")
            val url = URL(
                "https://nominatim.openstreetmap.org/search?q=$query&format=json&limit=1"
            )

            val connection = url.openConnection() as HttpURLConnection
            connection.requestMethod = "GET"
            connection.setRequestProperty(
                "User-Agent",
                "JARVIS-Android-App/1.0"
            )
            connection.connectTimeout = 10000
            connection.readTimeout = 10000

            val result = connection.inputStream.bufferedReader().use {
                it.readText()
            }

            connection.disconnect()

            val array = JSONArray(result)

            if (array.length() == 0) return@withContext null

            val item = array.getJSONObject(0)

            CityLocation(
                name = item.getString("display_name"),
                latitude = item.getDouble("lat"),
                longitude = item.getDouble("lon")
            )
        } catch (e: Exception) {
            null
        }
    }
