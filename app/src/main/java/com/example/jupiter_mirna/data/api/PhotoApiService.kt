package com.example.jupiter_mirna.data.api

import com.example.jupiter_mirna.data.model.PhotoModel
import retrofit2.http.GET

interface PhotoApiService {
    @GET("list")
    suspend fun getPhotos(): List<PhotoModel>
}