package com.nurses.data.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Punto único de acceso a la API (singleton).
 *
 * BASE_URL:
 *  - Emulador de Android Studio: 10.0.2.2 es el "localhost" de tu PC.
 *  - Móvil físico: pon la IP local de tu PC (ej. http://192.168.1.35:8083/),
 *    con el móvil en la misma WiFi y el firewall permitiendo el puerto 8083.
 *  - El puerto 8083 viene de server.port en application.properties del back.
 *  - Debe terminar siempre en "/".
 */
object RetrofitClient {

    private const val BASE_URL = "http://10.0.2.2:8083/"

    val api: NurseApi by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(NurseApi::class.java)
    }
}