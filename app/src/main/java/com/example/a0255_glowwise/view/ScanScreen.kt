package com.example.a0255_glowwise.view

import android.graphics.Bitmap
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import com.example.a0255_glowwise.R
import com.example.a0255_glowwise.repositori.PdfHelper
import com.example.a0255_glowwise.viewmodel.SkinScanUiState
import com.example.a0255_glowwise.viewmodel.SkinScanViewModel
import java.io.File

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScanScreen(
    viewModel: SkinScanViewModel,
    onNavigateBack: () -> Unit
) {
    val context = LocalContext.current
    val scans by viewModel.scans.collectAsState()
    val uiState by viewModel.uiState.collectAsState()

    var catatanKeluhan by remember { mutableStateOf("") }
    var exportedPdf by remember { mutableStateOf<File?>(null) }
    var pdfMessage by remember { mutableStateOf<String?>(null) }

    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            val tempFile = File(context.cacheDir, "scan_upload_${System.currentTimeMillis()}.jpg")
            context.contentResolver.openInputStream(it)?.use { input ->
                tempFile.outputStream().use { output -> input.copyTo(output) }
            }
            viewModel.uploadScan(tempFile, catatanKeluhan)
        }
    }

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicturePreview()
    ) { bitmap: Bitmap? ->
        bitmap?.let {
            val tempFile = File(context.cacheDir, "scan_selfie_${System.currentTimeMillis()}.jpg")
            tempFile.outputStream().use { output ->
                it.compress(Bitmap.CompressFormat.JPEG, 90, output)
            }
            viewModel.uploadScan(tempFile, catatanKeluhan)
        }
    }

    LaunchedEffect(Unit) {
        viewModel.loadScans()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.menu_skin_scan)) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Kembali")
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(dimensionResource(R.dimen.padding_medium))
        ) {
            OutlinedTextField(
                value = catatanKeluhan,
                onValueChange = { catatanKeluhan = it },
                label = { Text("Catatan Keluhan Kulit (Opsional)") },
                singleLine = true,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_small)))
            Row(
                horizontalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_small)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Button(
                    onClick = { cameraLauncher.launch(null) },
                    enabled = uiState !is SkinScanUiState.Loading,
                    modifier = Modifier
                        .weight(1f)
                        .height(dimensionResource(R.dimen.button_height))
                ) {
                    Text("Kamera (Selfie)")
                }
                Button(
                    onClick = { imagePickerLauncher.launch("image/*") },
                    enabled = uiState !is SkinScanUiState.Loading,
                    modifier = Modifier
                        .weight(1f)
                        .height(dimensionResource(R.dimen.button_height))
                ) {
                    Text("Pilih Galeri")
                }
            }

            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_small)))

            OutlinedButton(
                onClick = {
                    PdfHelper.exportSkinScanReport(context, scans)
                        .onSuccess { file ->
                            exportedPdf = file
                            pdfMessage = "PDF tersimpan: ${file.name}"
                        }
                        .onFailure { err ->
                            pdfMessage = "Gagal ekspor PDF: ${err.message}"
                        }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Ekspor Laporan PDF Lokal")
            }

            if (pdfMessage != null) {
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_small)))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = pdfMessage!!,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.weight(1f)
                    )
                    if (exportedPdf != null) {
                        TextButton(onClick = {
                            if (PdfHelper.deleteLocalPdf(exportedPdf!!)) {
                                exportedPdf = null
                                pdfMessage = "File PDF lokal berhasil dihapus"
                            }
                        }) {
                            Text("Hapus PDF", color = MaterialTheme.colorScheme.error)
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_medium)))

            if (uiState is SkinScanUiState.Error) {
                Text(
                    text = (uiState as SkinScanUiState.Error).message,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_small)))
            } else if (uiState is SkinScanUiState.Success) {
                Text(
                    text = (uiState as SkinScanUiState.Success).message,
                    color = MaterialTheme.colorScheme.primary,
                    style = MaterialTheme.typography.bodyMedium
                )
                Spacer(modifier = Modifier.height(dimensionResource(R.dimen.spacing_small)))
            }

            if (uiState is SkinScanUiState.Loading) {
                Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(dimensionResource(R.dimen.spacing_small)),
                modifier = Modifier.fillMaxSize()
            ) {
                items(scans, key = { it.id }) { item ->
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
                                    text = "Jenis Kulit: ${item.jenis_kulit_terdeteksi ?: "-"}",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "Minyak: ${item.skor_minyak ?: 0.0} | Spots: ${item.skor_spots ?: 0.0} | Jerawat: ${item.skor_jerawat ?: 0}",
                                    style = MaterialTheme.typography.bodySmall
                                )
                                Text(
                                    text = "Dark Circles: ${item.skor_dark_circles ?: 0.0} | Firmness: ${item.skor_firmness ?: 0.0}",
                                    style = MaterialTheme.typography.bodySmall
                                )
                                if (!item.catatan_keluhan.isNullOrBlank()) {
                                    Text(
                                        text = "Catatan: ${item.catatan_keluhan}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            IconButton(onClick = { viewModel.deleteScan(item.id) }) {
                                Icon(Icons.Default.Delete, contentDescription = stringResource(R.string.btn_delete))
                            }
                        }
                    }
                }
            }
        }
    }
}
