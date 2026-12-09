package com.example.ternaku.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.ternaku.modeldata.Katalog
import com.example.ternaku.viewmodel.KatalogViewModel

@Composable
fun FormScreen(vm: KatalogViewModel, id: Int?, onDone: () -> Unit) {
    val old = vm.list.find { it.id == id }
    var nama by remember { mutableStateOf(old?.nama ?: "") }
    var jenis by remember { mutableStateOf(old?.jenis ?: "") }
    var harga by remember { mutableStateOf(old?.harga?.toString() ?: "") }
    var stok by remember { mutableStateOf(old?.stok?.toString() ?: "") }
    val num = KeyboardOptions(keyboardType = KeyboardType.Number)

    Column(Modifier.padding(24.dp)) {
        Text(if (id == null) "Tambah Hewan" else "Edit Hewan",
            style = MaterialTheme.typography.headlineSmall)
        OutlinedTextField(nama, { nama = it }, label = { Text("Nama") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(jenis, { jenis = it }, label = { Text("Jenis") }, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(harga, { harga = it }, label = { Text("Harga") },
            keyboardOptions = num, modifier = Modifier.fillMaxWidth())
        OutlinedTextField(stok, { stok = it }, label = { Text("Stok") },
            keyboardOptions = num, modifier = Modifier.fillMaxWidth())
        if (vm.error.isNotEmpty())
            Text(vm.error, color = MaterialTheme.colorScheme.error)
        Spacer(Modifier.height(16.dp))
        Button(
            onClick = {
                vm.save(Katalog(id, nama, jenis, harga.toIntOrNull() ?: 0, stok.toIntOrNull() ?: 0), onDone)
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Simpan") }
    }
}