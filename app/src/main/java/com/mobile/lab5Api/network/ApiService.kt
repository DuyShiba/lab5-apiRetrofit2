package com.mobile.lab5Api.network

import com.mobile.lab5Api.model.Category
import retrofit2.Call
import retrofit2.http.GET

interface ApiService {

    @GET("categories.php")
    fun getCategoryAll(): Call<List<Category>>
}
