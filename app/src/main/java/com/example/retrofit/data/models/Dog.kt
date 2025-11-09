package com.example.retrofit.data.models

import com.google.gson.annotations.SerializedName

data class Dog(
    @SerializedName("message")
    val imageUrl: String,
    val status: String
)