package com.example.a0255_glowwise.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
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
import com.example.a0255_glowwise.modeldata.ProductItem
import com.example.a0255_glowwise.viewmodel.ProductUiState
import com.example.a0255_glowwise.viewmodel.ProductViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProdukScreen(
    viewModel: ProductViewModel,
    userRole: String,
    onNavigateBack: () -> Unit
) {
    val products by viewModel.products.collectAsState()
    val uiState by viewModel.uiState.collectAsState()

    var searchQuery by remember { mutableStateOf("") }
    var selectedKategori by remember { mutableStateOf("Semua") }
    var showFormDialog by remember { mutableStateOf(false) }
    var editingItem by remember { mutableStateOf<ProductItem?>(null) }

    val kategoriList = listOf("Semua", "Cleanser", "Toner", "Serum", "Moisturizer", "Sunscreen")
    val isAdmin = userRole.equals("admin", ignoreCase = true)

    LaunchedEffect(Unit) {
        viewModel.loadProducts()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.menu_products)) },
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
                    viewModel.loadProducts(search = it, kategori = selectedKategori)
                },
                label = { Text("Cari nama produk atau merk...") },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_small)))

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_small))
            ) {
                items(kategoriList) { kat ->
                    FilterChip(
                        selected = selectedKategori == kat,
                        onClick = {
                            selectedKategori = kat
                            viewModel.loadProducts(search = searchQuery, kategori = kat)
                        },
                        label = { Text(kat) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_small)))

            if (uiState is ProductUiState.Error) {
                Text(
                    text = (uiState as ProductUiState.Error).message,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_small)))
            } else if (uiState is ProductUiState.Success) {
                Text(
                    text = (uiState as ProductUiState.Success).message,
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_small)))
            }

            if (uiState is ProductUiState.Loading) {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_small)),
                modifier = Modifier.fillMaxSize()
            ) {
                items(products, key = { it.id }) { item ->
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
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = item.nama_produk,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${item.merk} • ${item.kategori}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                if (!item.nama_bahan.isNullOrBlank()) {
                                    Text(
                                        text = "Bahan Utama: ${item.nama_bahan}",
                                        style = MaterialTheme.typography.bodySmall
                                    )
                                }
                                if (!item.jenis_kulit_target.isNullOrBlank()) {
                                    Text(
                                        text = "Target Kulit: ${item.jenis_kulit_target}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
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
                                IconButton(onClick = { viewModel.deleteProduct(item.id) }) {
                                    Icon(Icons.Default.Delete, contentDescription = stringResource(R.string.btn_delete))
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showFormDialog) {
        ProductFormDialog(
            initialItem = editingItem,
            onDismiss = { showFormDialog = false },
            onSave = { nama, merk, kategori, fotoUrl, ingredientId ->
                if (editingItem == null) {
                    viewModel.createProduct(nama, merk, kategori, fotoUrl, ingredientId)
                } else {
                    viewModel.updateProduct(editingItem!!.id, nama, merk, kategori, fotoUrl, ingredientId)
                }
                showFormDialog = false
            }
        )
    }
}

@Composable
private fun ProductFormDialog(
    initialItem: ProductItem?,
    onDismiss: () -> Unit,
    onSave: (String, String, String, String, Int?) -> Unit
) {
    var nama by remember { mutableStateOf(initialItem?.nama_produk ?: "") }
    var merk by remember { mutableStateOf(initialItem?.merk ?: "") }
    var kategori by remember { mutableStateOf(initialItem?.kategori ?: "Serum") }
    var fotoUrl by remember { mutableStateOf(initialItem?.foto_url ?: "") }
    var ingredientIdText by remember { mutableStateOf(initialItem?.ingredient_id?.toString() ?: "") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(if (initialItem == null) "Tambah Produk" else "Edit Produk") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_small))) {
                OutlinedTextField(value = nama, onValueChange = { nama = it }, label = { Text("Nama Produk") }, singleLine = true)
                OutlinedTextField(value = merk, onValueChange = { merk = it }, label = { Text("Merk") }, singleLine = true)
                OutlinedTextField(value = kategori, onValueChange = { kategori = it }, label = { Text("Kategori (Cleanser/Toner/Serum/Moisturizer/Sunscreen)") }, singleLine = true)
                OutlinedTextField(value = ingredientIdText, onValueChange = { ingredientIdText = it }, label = { Text("ID Bahan Aktif (Opsional)") }, singleLine = true)
                OutlinedTextField(value = fotoUrl, onValueChange = { fotoUrl = it }, label = { Text("URL Foto (Opsional)") }, singleLine = true)
            }
        },
        confirmButton = {
            Button(onClick = {
                onSave(nama, merk, kategori, fotoUrl, ingredientIdText.toIntOrNull())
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
