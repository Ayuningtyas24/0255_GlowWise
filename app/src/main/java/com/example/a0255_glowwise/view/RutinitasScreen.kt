package com.example.a0255_glowwise.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.example.a0255_glowwise.R
import com.example.a0255_glowwise.viewmodel.RoutineUiState
import com.example.a0255_glowwise.viewmodel.RoutineViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RutinitasScreen(
    viewModel: RoutineViewModel,
    onNavigateBack: () -> Unit
) {
    val routines by viewModel.routines.collectAsState()
    val uiState by viewModel.uiState.collectAsState()

    var selectedFilter by remember { mutableStateOf("Semua") }
    var showAddDialog by remember { mutableStateOf(false) }

    val filterOptions = listOf("Semua", "AM", "PM")

    LaunchedEffect(Unit) {
        viewModel.loadRoutines()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.menu_routines)) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = { showAddDialog = true }) {
                Icon(Icons.Default.Add, contentDescription = stringResource(R.string.btn_add))
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(dimensionResource(R.dimen.padding_medium))
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_small))) {
                filterOptions.forEach { waktu ->
                    FilterChip(
                        selected = selectedFilter == waktu,
                        onClick = {
                            selectedFilter = waktu
                            viewModel.loadRoutines(waktu)
                        },
                        label = { Text(waktu) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_small)))

            if (uiState is RoutineUiState.Error) {
                Text(
                    text = (uiState as RoutineUiState.Error).message,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_small)))
            } else if (uiState is RoutineUiState.Success) {
                Text(
                    text = (uiState as RoutineUiState.Success).message,
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_small)))
            }

            if (uiState is RoutineUiState.Loading) {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_small)),
                modifier = Modifier.fillMaxSize()
            ) {
                items(routines, key = { it.id }) { item ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        elevation = CardDefaults.cardElevation(defaultElevation = dimensionResource(R.dimen.card_elevation))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(dimensionResource(R.dimen.padding_medium)),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = item.status_selesai,
                                onCheckedChange = {
                                    viewModel.toggleRoutineStatus(item.id, selectedFilter)
                                }
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${item.waktu_rutinitas} • Langkah ${item.urutan_langkah}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                Text(
                                    text = item.nama_produk ?: "Produk #${item.product_id}",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${item.merk ?: "-"} (${item.kategori ?: "-"}) • ${item.hari}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                            IconButton(onClick = { viewModel.deleteRoutine(item.id, selectedFilter) }) {
                                Icon(Icons.Default.Delete, contentDescription = stringResource(R.string.btn_delete))
                            }
                        }
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        AddRoutineDialog(
            onDismiss = { showAddDialog = false },
            onSave = { productId, waktu, langkah, hari ->
                viewModel.createRoutine(productId, waktu, langkah, hari, selectedFilter)
                showAddDialog = false
            }
        )
    }
}

@Composable
private fun AddRoutineDialog(
    onDismiss: () -> Unit,
    onSave: (Int?, String, Int, String) -> Unit
) {
    var productIdText by remember { mutableStateOf("") }
    var waktu by remember { mutableStateOf("AM") }
    var langkahText by remember { mutableStateOf("1") }
    var hari by remember { mutableStateOf("Setiap Hari") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Tambah Jadwal Rutinitas") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_small))) {
                OutlinedTextField(value = productIdText, onValueChange = { productIdText = it }, label = { Text("ID Produk") }, singleLine = true)
                OutlinedTextField(value = waktu, onValueChange = { waktu = it }, label = { Text("Waktu (AM / PM)") }, singleLine = true)
                OutlinedTextField(value = langkahText, onValueChange = { langkahText = it }, label = { Text("Urutan Langkah") }, singleLine = true)
                OutlinedTextField(value = hari, onValueChange = { hari = it }, label = { Text("Hari") }, singleLine = true)
            }
        },
        confirmButton = {
            Button(onClick = {
                onSave(productIdText.toIntOrNull(), waktu, langkahText.toIntOrNull() ?: 1, hari)
            }) {
                Text(stringResource(R.string.btn_save))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.btn_cancel))
            }
        }
    )
}
