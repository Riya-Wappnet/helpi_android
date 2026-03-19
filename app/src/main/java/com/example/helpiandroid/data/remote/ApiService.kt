package com.example.helpiandroid.data.remote

import com.example.helpiandroid.data.model.CategoryResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("categories/customer")
    suspend fun getCategories(
        @Query("page") page: Int,
        @Query("limit") limit: Int
    ): CategoryResponse
}