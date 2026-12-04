package com.example.jupiter_mirna.data.api

import com.example.jupiter_mirna.data.model.CatFactModel
import retrofit2.http.GET
import retrofit2.http.POST

interface CatFactApiService {
    @GET("fact")
    suspend fun getCatFact(): CatFactModel



}