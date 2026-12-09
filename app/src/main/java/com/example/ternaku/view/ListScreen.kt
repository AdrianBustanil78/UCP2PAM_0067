package com.example.ternaku.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ternaku.viewmodel.KatalogViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListScreen(
    vm: KatalogViewModel,
    onAdd: () -> Unit,
    onEdit: (Int) -> Unit,
    onLogout: () -> Unit
) {
    LaunchedEffect(Unit) { vm.load() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Katalog Hewan") },
                actions = { TextButton(onClick = onLogout) { Text("Logout") } }
            )
        },
        floatingActionButton = { FloatingActionButton(onClick = onAdd) { Text("+") } }
    ) { pad ->
        Column(Modifier.padding(pad).padding(12.dp)) {
            OutlinedTextField(
                vm.search, { vm.search = it },
                label = { Text("Cari nama hewan") },
                modifier = Modifier.fillMaxWidth()
            )
            if (vm.error.isNotEmpty())
                Text(vm.error, color = MaterialTheme.colorScheme.error)
            LazyColumn {
                items(vm.filtered) { k ->
                    Card(
                        Modifier.fillMaxWidth().padding(vertical = 4.dp)
                            .clickable { onEdit(k.id!!) }
                    ) {
                        Row(
                            Modifier.padding(12.dp).fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column {
                                Text(k.nama, style = MaterialTheme.typography.titleMedium)
                                Text("${k.jenis} | Rp${k.harga} | Stok ${k.stok}")
                            }
                            TextButton(onClick = { vm.delete(k.id!!) }) { Text("Hapus") }
                        }
                    }
                }
            }
        }
    }
}