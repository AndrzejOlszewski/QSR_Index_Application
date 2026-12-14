package com.example.qsrindex

import android.health.connect.datatypes.units.Percentage
import com.google.gson.annotations.SerializedName
import com.google.gson.internal.GsonBuildConfig
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

data class StockQuoteResponse (
    @SerializedName("c") val currentPrice: Double,
    @SerializedName("d") val change: Double,
    @SerializedName("dp") val percentagechage: Double
)

data class Qs (
    val ticker: String,
    val companyname: String,
    val price: Double,
    val percentagechage: Double

)

interface FinnhubApiService {
    @GET("api/v1/quote")
    suspend fun getQuote(
        @Query("symbol") symbol: String,
        @Query("token") apiKey: String = GsonBuildConfig.FINHUB_API_KEY

    ): StockQuoteResponse
}

object RetrofitClient {
    val api: FinnhubApiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://finnhub.io")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(FinnhubApiService::class.java)
    }
}