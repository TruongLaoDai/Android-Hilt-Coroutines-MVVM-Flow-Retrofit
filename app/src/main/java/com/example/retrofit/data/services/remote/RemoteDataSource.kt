package com.example.retrofit.data.services.remote

import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RemoteDataSource @Inject constructor(
    private val apiService: ApiService
) {
    suspend fun getRandomDog() = apiService.getRandomDog()
}