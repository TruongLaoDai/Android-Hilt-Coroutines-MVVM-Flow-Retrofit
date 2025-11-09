package com.example.retrofit.data.repositories.home

import com.example.retrofit.data.models.Dog

interface HomeRepository {
    suspend fun getRandomDog(): Dog
}