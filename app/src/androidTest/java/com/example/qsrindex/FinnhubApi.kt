package com.example.qsrindex

import android.health.connect.datatypes.units.Percentage
import com.google.gson.annotations.SerializedName
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

data class Qs (
    val ticker: String,
    val companyname: String,
    val price: Double,
    val percentageChange: Double

)