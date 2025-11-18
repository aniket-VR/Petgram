package com.atdev.petgram.model

import retrofit2.http.Query

class ImageRepository {

    val apiService by lazy { RetroFitInstance.getApiService() }
    suspend fun getImages(query: Query){
        try{
            val resp = apiService.getProfile();
            Result.success(resp.hits)
        }catch (e: Exception){
            Result.failure(e)
        }
    }
}