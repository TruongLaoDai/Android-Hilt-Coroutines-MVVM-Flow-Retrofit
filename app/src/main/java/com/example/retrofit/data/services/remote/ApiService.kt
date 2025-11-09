package com.example.retrofit.data.services.remote

import com.example.retrofit.data.models.Dog
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {
    @GET("breeds/image/random")
    suspend fun getRandomDog(): Response<Dog>
}