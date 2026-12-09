package com.example.ternaku.viewmodel

import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.ternaku.modeldata.Katalog
import com.example.ternaku.repositori.Repository
import kotlinx.coroutines.launch

class KatalogViewModel : ViewModel() {
    private val repo = Repository()
    var list by mutableStateOf<List<Katalog>>(emptyList())
    var search by mutableStateOf("")
    var error by mutableStateOf("")

    // Search (S di CRUDS) – filter di sisi aplikasi
    val filtered get() = list.filter { it.nama.contains(search, ignoreCase = true) }

    fun load() = launchSafe { list = repo.getAll() }

    fun save(k: Katalog, onDone: () -> Unit) = launchSafe {
        val res = if (k.id == null) repo.add(k) else repo.update(k)
        if (res.isSuccessful) { list = repo.getAll(); onDone() }
        else error = "Gagal menyimpan (${res.code()})"
    }

    fun delete(id: Int) = launchSafe {
        repo.delete(id)
        list = repo.getAll()
    }

    // helper agar try/catch tidak diulang
    private fun launchSafe(block: suspend () -> Unit) {
        viewModelScope.launch {
            try { error = ""; block() }
            catch (e: Exception) { error = e.message ?: "Terjadi kesalahan" }
        }
    }
}