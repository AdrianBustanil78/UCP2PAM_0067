package com.example.ternaku.modeldata

data class LoginRequest(val email: String, val password: String)
data class LoginResponse(val token: String)

// Pembungkus response GET hewan: { "data": [ ... ] }
data class ListResponse(val data: List<Katalog>)

// ⚠️ field masih tebakan, sesuaikan dengan model Sequelize Hewan
data class Katalog(
    val id: Int? = null,
    val nama: String = "",
    val jenis: String = "",
    val harga: Int = 0,
    val stok: Int = 0
)