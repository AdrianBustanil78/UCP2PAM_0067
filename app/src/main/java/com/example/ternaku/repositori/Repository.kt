package com.example.ternaku.repositori

import com.example.ternaku.apiservice.RetrofitClient
import com.example.ternaku.modeldata.*

class Repository {
    private val api = RetrofitClient.api

    suspend fun login(u: String, p: String) = api.login(LoginRequest(u, p))
    suspend fun getAll() = api.getAll().data
    suspend fun add(k: Katalog) = api.add(k)
    suspend fun update(k: Katalog) = api.update(k.id!!, k)
    suspend fun delete(id: Int) = api.delete(id)
}