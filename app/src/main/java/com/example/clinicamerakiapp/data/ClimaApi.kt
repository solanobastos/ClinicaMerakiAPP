package com.example.clinicamerakiapp.data
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

data class ClimaResposta(
    val current: ClimaAtual
)

data class ClimaAtual(
    val temperature_2m: Double,
    val apparent_temperature: Double,
    val weather_code: Int
)

interface ClimaApi {

    @GET("v1/forecast")
    suspend fun buscarClima(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("current") current: String =
            "temperature_2m,apparent_temperature,weather_code"
    ): ClimaResposta
}

object RetrofitClima {

    val api: ClimaApi by lazy {

        Retrofit.Builder()
            .baseUrl("https://api.open-meteo.com/")
            .addConverterFactory(
                GsonConverterFactory.create()
            )
            .build()
            .create(ClimaApi::class.java)
    }
}