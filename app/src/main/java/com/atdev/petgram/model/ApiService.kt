package com.atdev.petgram.model

import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("")
    fun getProfile( @Query("key") apiKey: String ="",
                    @Query("q") query: String ="")
}