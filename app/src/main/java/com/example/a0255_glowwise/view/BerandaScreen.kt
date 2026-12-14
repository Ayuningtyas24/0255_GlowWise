package com.example.a0255_glowwise.view

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.example.a0255_glowwise.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BerandaScreen(
    namaPengguna: String,
    rolePengguna: String,
    onNavigateToBahan: () -> Unit,
    onNavigateToProduk: () -> Unit,
    onNavigateToRutinitas: () -> Unit,
    onNavigateToUlasan: () -> Unit,
    onNavigateToScan: () -> Unit,
    onLogout: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.app_name)) },
                actions = {
                    IconButton(onClick = onLogout) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                            contentDescription = stringResource(R.string.btn_logout)
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(dimensionResource(R.dimen.padding_large)),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Selamat Datang, $namaPengguna!",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_small)))
            AssistChip(
                onClick = {},
                label = { Text("Peran: ${rolePengguna.uppercase()}") }
            )
            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_large)))
            Text(
                text = if (rolePengguna == "admin") {
                    "Anda masuk sebagai Administrator. Anda dapat mengelola Master Bahan Aktif & Katalog Produk."
                } else {
                    "Anda masuk sebagai Pengguna. Anda dapat melakukan Scan Kulit, Cek Konflik Bahan, Mengatur Rutinitas AM/PM, dan Memberi Ulasan."
                },
                style = MaterialTheme.typography.bodyMedium
            )
            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_large)))
            Button(
                onClick = onNavigateToBahan,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(dimensionResource(R.dimen.button_height))
            ) {
                Text(stringResource(R.string.menu_ingredients))
            }
            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_small)))
            Button(
                onClick = onNavigateToProduk,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(dimensionResource(R.dimen.button_height))
            ) {
                Text(stringResource(R.string.menu_products))
            }
            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_small)))
            Button(
                onClick = onNavigateToRutinitas,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(dimensionResource(R.dimen.button_height))
            ) {
                Text(stringResource(R.string.menu_routines))
            }
            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_small)))
            Button(
                onClick = onNavigateToUlasan,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(dimensionResource(R.dimen.button_height))
            ) {
                Text(stringResource(R.string.menu_reviews))
            }
            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_small)))
            Button(
                onClick = onNavigateToScan,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(dimensionResource(R.dimen.button_height))
            ) {
                Text(stringResource(R.string.menu_skin_scan))
            }
        }
    }
}
