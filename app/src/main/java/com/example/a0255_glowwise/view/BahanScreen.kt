package com.example.a0255_glowwise.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.example.a0255_glowwise.R
import com.example.a0255_glowwise.modeldata.IngredientItem
import com.example.a0255_glowwise.viewmodel.IngredientUiState
import com.example.a0255_glowwise.viewmodel.IngredientViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BahanScreen(
    viewModel: IngredientViewModel,
    userRole: String,
    onNavigateBack: () -> Unit
) {
    val ingredients by viewModel.ingredients.collectAsState()
    val uiState by viewModel.uiState.collectAsState()
    val conflictResult by viewModel.conflictResult.collectAsState()

    var searchQuery by remember { mutableStateOf("") }
    var selectedIds by remember { mutableStateOf(setOf<Int>()) }
    var showFormDialog by remember { mutableStateOf(false) }
    var editingItem by remember { mutableStateOf<IngredientItem?>(null) }

    val isAdmin = userRole.equals("admin", ignoreCase = true)

    LaunchedEffect(Unit) {
        viewModel.loadIngredients()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.menu_ingredients)) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                }
            )
        },
        floatingActionButton = {
            if (isAdmin) {
                FloatingActionButton(
                    onClick = {
                        editingItem = null
                        showFormDialog = true
                    }
                ) {
                    Icon(Icons.Default.Add, contentDescription = stringResource(R.string.btn_add))
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(dimensionResource(R.dimen.padding_medium))
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = {
                    searchQuery = it
                    viewModel.loadIngredients(it)
                },
                label = { Text("Cari bahan aktif atau fungsi...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_small)))

            if (selectedIds.size >= 2) {
                Button(
                    onClick = { viewModel.checkConflict(selectedIds.toList()) },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Cek Konflik (${selectedIds.size} Bahan Dipilih)")
                }
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_small)))
            }

            if (uiState is IngredientUiState.Error) {
                Text(
                    text = (uiState as IngredientUiState.Error).message,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_small)))
            } else if (uiState is IngredientUiState.Success) {
                Text(
                    text = (uiState as IngredientUiState.Success).message,
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_small)))
            }

            if (uiState is IngredientUiState.Loading) {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_small)),
                modifier = Modifier.fillMaxSize()
            ) {
                items(ingredients, key = { it.id }) { item ->
                    val isSelected = selectedIds.contains(item.id)
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        elevation = CardDefaults.cardElevation(defaultElevation = dimensionResource(R.dimen.card_elevation))
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(dimensionResource(R.dimen.padding_medium)),
                            verticalAlignment = Alignment.Top
                        ) {
                            Checkbox(
                                checked = isSelected,
                                onCheckedChange = { checked ->
                                    selectedIds = if (checked) selectedIds + item.id else selectedIds - item.id
                                }
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = item.nama_bahan,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Fungsi: ${item.fungsi_utama}",
                                    style = MaterialTheme.typography.bodyMedium
                                )
                                Text(
                                    text = "Target: ${item.jenis_kulit_target} | Waktu: ${item.waktu_pakai}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                                if (!item.pantangan_kombinasi.isNullOrBlank()) {
                                    Text(
                                        text = "Pantangan: ${item.pantangan_kombinasi}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.error
                                    )
                                }
                            }
                            if (isAdmin) {
                                IconButton(onClick = {
                                    editingItem = item
                                    showFormDialog = true
                                }) {
                                    Icon(Icons.Default.Edit, contentDescription = stringResource(R.string.btn_edit))
                                }
                                IconButton(onClick = { viewModel.deleteIngredient(item.id) }) {
                                    Icon(Icons.Default.Delete, contentDescription = stringResource(R.string.btn_delete))
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (conflictResult != null) {
        val res = conflictResult!!
        AlertDialog(
            onDismissRequest = { viewModel.clearConflictResult() },
            title = {
                Text(if (res.has_conflict) "Peringatan Konflik Bahan!" else "Kombinasi Aman")
            },
            text = {
                if (res.has_conflict) {
                    Column(verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_small))) {
                        res.conflicts.forEach { conflict ->
                            Text("• ${conflict.peringatan}", color = MaterialTheme.colorScheme.error)
                        }
                    }
                } else {
                    Text("Tidak ditemukan konflik di antara bahan aktif yang dipilih.")
                }
            },
            confirmButton = {
                TextButton(onClick = { viewModel.clearConflictResult() }) {
                    Text("Tutup")
                }
            }
        )
    }

    if (showFormDialog) {
        IngredientFormDialog(
            initialItem = editingItem,
            onDismiss = { showFormDialog = false },
            onSave = { nama, target, fungsi, waktu, pantangan ->
                if (editingItem == null) {
                    viewModel.createIngredient(nama, target, fungsi, waktu, pantangan)
                } else {
                    viewModel.updateIngredient(editingItem!!.id, nama, target, fungsi, waktu, pantangan)
                }
                showFormDialog = false
            }
        )
    }
}

@Composable
private fun IngredientFormDialog(
    initialItem: IngredientItem?,
    onDismiss: () -> Unit,
    onSave: (String, String, String, String, String) -> Unit
) {
    var nama by remember { mutableStateOf(initialItem?.nama_bahan ?: "") }
    var target by remember { mutableStateOf(initialItem?.jenis_kulit_target ?: "") }
    var fungsi by remember { mutableStateOf(initialItem?.fungsi_utama ?: "") }
    var waktu by remember { mutableStateOf(initialItem?.waktu_pakai ?: "AM/PM") }
    var pantangan by remember { mutableStateOf(initialItem?.pantangan_kombinasi ?: "") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initialItem == null) "Tambah Bahan Aktif" else "Edit Bahan Aktif") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_small))) {
                OutlinedTextField(value = nama, onValueChange = { nama = it }, label = { Text("Nama Bahan") }, singleLine = true)
                OutlinedTextField(value = target, onValueChange = { target = it }, label = { Text("Target Jenis Kulit") }, singleLine = true)
                OutlinedTextField(value = fungsi, onValueChange = { fungsi = it }, label = { Text("Fungsi Utama") }, singleLine = true)
                OutlinedTextField(value = waktu, onValueChange = { waktu = it }, label = { Text("Waktu Pakai (AM/PM)") }, singleLine = true)
                OutlinedTextField(value = pantangan, onValueChange = { pantangan = it }, label = { Text("Pantangan Kombinasi (Opsional)") }, singleLine = true)
            }
        },
        confirmButton = {
            Button(onClick = { onSave(nama, target, fungsi, waktu, pantangan) }) {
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
