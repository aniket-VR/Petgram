package com.atdev.petgram.model

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetroFitInstance {
    fun getInstance(): Retrofit {
        return Retrofit.Builder().baseUrl("").addConverterFactory(GsonConverterFactory.create()).build()
    }

    fun getApiService(): ApiService{
        return getInstance().create(ApiService::class.java)
    }
}