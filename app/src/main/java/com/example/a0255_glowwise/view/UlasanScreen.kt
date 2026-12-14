package com.example.a0255_glowwise.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.example.a0255_glowwise.R
import com.example.a0255_glowwise.viewmodel.ReviewUiState
import com.example.a0255_glowwise.viewmodel.ReviewViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UlasanScreen(
    viewModel: ReviewViewModel,
    onNavigateBack: () -> Unit
) {
    val reviews by viewModel.reviews.collectAsState()
    val avgRating by viewModel.avgRating.collectAsState()
    val totalReviews by viewModel.totalReviews.collectAsState()
    val uiState by viewModel.uiState.collectAsState()

    var productIdText by remember { mutableStateOf("1") }
    var showAddDialog by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.loadReviews(1)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.menu_reviews)) },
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
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_small))
            ) {
                OutlinedTextField(
                    value = productIdText,
                    onValueChange = { productIdText = it },
                    label = { Text("ID Produk") },
                    singleLine = true,
                    modifier = Modifier.weight(1f)
                )
                Button(onClick = {
                    val id = productIdText.toIntOrNull() ?: 1
                    viewModel.loadReviews(id)
                }) {
                    Text(stringResource(R.string.btn_cari))
                }
            }

            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_small)))

            Card(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.padding(dimensionResource(R.dimen.padding_medium)),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.Star, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                    Spacer(modifier = Modifier.width(dimensionResource(R.dimen.spacing_small)))
                    Text(
                        text = "Rata-rata Rating: $avgRating / 5.0 ($totalReviews ulasan)",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_small)))

            if (uiState is ReviewUiState.Error) {
                Text(
                    text = (uiState as ReviewUiState.Error).message,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_small)))
            } else if (uiState is ReviewUiState.Success) {
                Text(
                    text = (uiState as ReviewUiState.Success).message,
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_small)))
            }

            if (uiState is ReviewUiState.Loading) {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_small)),
                modifier = Modifier.fillMaxSize()
            ) {
                items(reviews, key = { it.id }) { item ->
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
                                    text = "${item.nama_pengguna ?: "Pengguna"} • ★ ${item.rating}/5",
                                    style = MaterialTheme.typography.titleSmall,
                                    fontWeight = FontWeight.Bold
                                )
                                if (!item.efek_kulit.isNullOrBlank()) {
                                    Text(
                                        text = "Efek: ${item.efek_kulit}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                }
                                Text(
                                    text = item.ulasan,
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                            IconButton(onClick = {
                                val id = productIdText.toIntOrNull() ?: 1
                                viewModel.deleteReview(item.id, id)
                            }) {
                                Icon(Icons.Default.Delete, contentDescription = stringResource(R.string.btn_delete))
                            }
                        }
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        AddReviewDialog(
            onDismiss = { showAddDialog = false },
            onSave = { rating, efek, ulasan ->
                val id = productIdText.toIntOrNull() ?: 1
                viewModel.createReview(id, rating, efek, ulasan)
                showAddDialog = false
            }
        )
    }
}

@Composable
private fun AddReviewDialog(
    onDismiss: () -> Unit,
    onSave: (Int, String, String) -> Unit
) {
    var ratingText by remember { mutableStateOf("5") }
    var efek by remember { mutableStateOf("") }
    var ulasan by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Tulis Ulasan Produk") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_small))) {
                OutlinedTextField(value = ratingText, onValueChange = { ratingText = it }, label = { Text("Rating (1-5)") }, singleLine = true)
                OutlinedTextField(value = efek, onValueChange = { efek = it }, label = { Text("Efek di Kulit (Opsional)") }, singleLine = true)
                OutlinedTextField(value = ulasan, onValueChange = { ulasan = it }, label = { Text("Ulasan (min. 10 karakter)") })
            }
        },
        confirmButton = {
            Button(onClick = {
                onSave(ratingText.toIntOrNull() ?: 5, efek, ulasan)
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
