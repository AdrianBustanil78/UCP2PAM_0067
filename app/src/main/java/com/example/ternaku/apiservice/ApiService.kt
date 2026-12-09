package com.example.ternaku.apiservice

import com.example.ternaku.modeldata.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    @POST("auth/login")
    suspend fun login(@Body body: LoginRequest): LoginResponse

    @GET("hewan")
    suspend fun getAll(): ListResponse

    @POST("hewan")
    suspend fun add(@Body k: Katalog): Response<Unit>

    @PUT("hewan/{id}")
    suspend fun update(@Path("id") id: Int, @Body k: Katalog): Response<Unit>

    @DELETE("hewan/{id}")
    suspend fun delete(@Path("id") id: Int): Response<Unit>
}