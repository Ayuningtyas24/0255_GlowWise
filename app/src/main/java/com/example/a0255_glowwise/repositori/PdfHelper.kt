package com.example.a0255_glowwise.repositori

import android.content.Context
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.os.Environment
import com.example.a0255_glowwise.modeldata.SkinScanItem
import java.io.File
import java.io.FileOutputStream

object PdfHelper {

    fun exportSkinScanReport(context: Context, scans: List<SkinScanItem>): Result<File> {
        return try {
            val document = PdfDocument()
            val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
            val page = document.startPage(pageInfo)
            val canvas = page.canvas

            val titlePaint = Paint().apply {
                textSize = 18f
                isFakeBoldText = true
            }
            val bodyPaint = Paint().apply {
                textSize = 12f
            }

            var y = 50f
            canvas.drawText("Laporan Analisis Kulit GlowWise", 40f, y, titlePaint)
            y += 30f

            if (scans.isEmpty()) {
                canvas.drawText("Belum ada riwayat scan kulit.", 40f, y, bodyPaint)
            } else {
                scans.take(15).forEachIndexed { index, item ->
                    if (y > 780f) return@forEachIndexed
                    canvas.drawText(
                        "${index + 1}. Jenis Kulit: ${item.jenis_kulit_terdeteksi ?: "-"}",
                        40f,
                        y,
                        bodyPaint
                    )
                    y += 18f
                    canvas.drawText(
                        "   Minyak: ${item.skor_minyak ?: 0.0} | Spots: ${item.skor_spots ?: 0.0} | Jerawat: ${item.skor_jerawat ?: 0}",
                        40f,
                        y,
                        bodyPaint
                    )
                    y += 18f
                    if (!item.catatan_keluhan.isNullOrBlank()) {
                        canvas.drawText("   Catatan: ${item.catatan_keluhan}", 40f, y, bodyPaint)
                        y += 18f
                    }
                    y += 10f
                }
            }

            document.finishPage(page)

            val dir = context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS) ?: context.filesDir
            if (!dir.exists()) dir.mkdirs()
            val file = File(dir, "Laporan_GlowWise_${System.currentTimeMillis()}.pdf")
            FileOutputStream(file).use { out ->
                document.writeTo(out)
            }
            document.close()
            Result.success(file)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun deleteLocalPdf(file: File): Boolean {
        return file.exists() && file.delete()
    }
}
