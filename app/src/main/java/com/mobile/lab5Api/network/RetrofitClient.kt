package com.mobile.lab5Api.network

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

private const val BASE_URL = "http://app.iotstar.vn:8081/appfoods/"

private var retrofit: Retrofit? = null

fun getClient(): Retrofit {
    if (retrofit == null) {
        retrofit = Retrofit.Builder()
                .baseUrl(BASE_URL)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
    }
    return retrofit!!
}
}
