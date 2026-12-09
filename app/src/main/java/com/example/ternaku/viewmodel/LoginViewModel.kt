package com.example.ternaku.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternaku.apiservice.Session
import com.example.ternaku.repositori.Repository
import kotlinx.coroutines.launch

class LoginViewModel : ViewModel() {
    private val repo = Repository()
    var error by mutableStateOf("")
    var loading by mutableStateOf(false)

    fun login(username: String, password: String, onSuccess: () -> Unit) {
        if (username.isBlank() || password.isBlank()) {
            error = "Username dan password wajib diisi"; return
        }
        viewModelScope.launch {
            loading = true
            try {
                Session.token = repo.login(username, password).token
                error = ""
                onSuccess()
            } catch (e: Exception) {
                error = "Login gagal: ${e.message}"
            }
            loading = false
        }
    }
}