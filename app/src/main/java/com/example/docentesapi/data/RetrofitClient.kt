package com.example.docentesapi.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    private const val BASE_URL = "https://itsl.academicok.com/"
//    private const val BASE_URL = "https://itsl.academicok.com/api?a=apidatosdocente&key=123&identificacion=1103685044"

    val api: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}