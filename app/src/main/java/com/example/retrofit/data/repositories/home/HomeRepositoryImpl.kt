package com.example.retrofit.data.repositories.home

import com.example.retrofit.data.models.Dog
import com.example.retrofit.data.services.remote.RemoteDataSource
import javax.inject.Inject

class HomeRepositoryImpl @Inject constructor(
    private val remoteDataSource: RemoteDataSource
) : HomeRepository {
    override suspend fun getRandomDog(): Dog {
        val response = remoteDataSource.getRandomDog()

        if (response.isSuccessful && response.body() != null) {
            return response.body()!!
        } else {
            throw Exception("Failed load data.")
        }
    }
}