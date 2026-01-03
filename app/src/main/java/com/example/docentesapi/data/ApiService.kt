package com.example.docentesapi.data

import com.example.docentesapi.model.DocenteResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("api")
    suspend fun getDocente(
        @Query("a") accion: String = "apidatosdocente",
        @Query("key") key: String = "123",
        @Query("identificacion") cedula: String
    ): DocenteResponse
}