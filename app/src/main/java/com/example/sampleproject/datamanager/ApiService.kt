package com.example.sampleproject.datamanager

import retrofit2.http.GET

interface ApiService {

    @GET("api/random")
    suspend fun getRandomQuote(): List<ContentModel>
}