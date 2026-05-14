package com.matrusneh.app

import android.content.Context
import android.content.Intent
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import androidx.core.content.FileProvider
import com.matrusneh.app.data.database.BpLog
import com.matrusneh.app.data.database.Checkup
import com.matrusneh.app.data.database.KickEvent
import com.matrusneh.app.data.database.UserProfile
import com.matrusneh.app.data.database.WeightLog
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object PdfExportService {

    fun generateAndShare(
        context: Context,
        profile: UserProfile?,
        kicks: List<KickEvent>,
        weights: List<WeightLog>,
        bpLogs: List<BpLog>,
        checkups: List<Checkup>
    ) {
        val pdfDocument = PdfDocument()
        val pageInfo = PdfDocument.PageInfo.Builder(595, 842, 1).create()
        val page = pdfDocument.startPage(pageInfo)
        val canvas = page.canvas

        val titlePaint = Paint().apply {
            textSize = 22f
            isFakeBoldText = true
            color = android.graphics.Color.parseColor("#B5451B")
        }
        val headerPaint = Paint().apply {
            textSize = 16f
            isFakeBoldText = true
            color = android.graphics.Color.parseColor("#1565C0")
        }
        val bodyPaint = Paint().apply {
            textSize = 13f
            color = android.graphics.Color.parseColor("#1A1A2E")
        }
        val subPaint = Paint().apply {
            textSize = 11f
            color = android.graphics.Color.parseColor("#6B7280")
        }
        val linePaint = Paint().apply {
            color = android.graphics.Color.parseColor("#E5E7EB")
            strokeWidth = 1f
        }

        var y = 60f

        // Title
        canvas.drawText("Matru-Sneh — ಮಾತೃ ಸ್ನೇಹ", 40f, y, titlePaint)
        y += 20f
        canvas.drawText("Maternal Health Report", 40f, y, subPaint)
        y += 10f
        canvas.drawLine(40f, y, 555f, y, linePaint)
        y += 24f

        // Generated date
        val dateStr = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.ENGLISH).format(Date())
        canvas.drawText("Generated: $dateStr", 40f, y, subPaint)
        y += 28f

        // Mother details
        canvas.drawText("ತಾಯಿಯ ವಿವರ · Mother Details", 40f, y, headerPaint)
        y += 20f
        canvas.drawLine(40f, y, 555f, y, linePaint)
        y += 18f

        profile?.let {
            canvas.drawText("Name: ${it.motherName}", 40f, y, bodyPaint)
            y += 18f
            val eddStr = if (it.expectedDeliveryDate > 0)
                SimpleDateFormat("dd MMM yyyy", Locale.ENGLISH).format(Date(it.expectedDeliveryDate))
            else "Not set"
            canvas.drawText("Expected Delivery Date: $eddStr", 40f, y, bodyPaint)
            y += 18f
            canvas.drawText("Gravida: ${it.gravida}    Para: ${it.para}", 40f, y, bodyPaint)
            y += 18f
            if (it.ashaWorkerPhone.isNotBlank()) {
                canvas.drawText("ASHA Worker: ${it.ashaWorkerPhone}", 40f, y, bodyPaint)
                y += 18f
            }
        } ?: run {
            canvas.drawText("No profile data available", 40f, y, bodyPaint)
            y += 18f
        }

        y += 10f

        // Kick summary
        canvas.drawText("ಒದೆತ ಸಾರಾಂಶ · Kick Count Summary", 40f, y, headerPaint)
        y += 20f
        canvas.drawLine(40f, y, 555f, y, linePaint)
        y += 18f

        val totalKicks = kicks.size
        val todayStart = System.currentTimeMillis() - (24 * 60 * 60 * 1000)
        val todayKicks = kicks.count { it.timestamp >= todayStart }
        canvas.drawText("Total kicks recorded: $totalKicks", 40f, y, bodyPaint)
        y += 18f
        canvas.drawText("Kicks in last 24 hours: $todayKicks", 40f, y, bodyPaint)
        y += 18f
        val goalMet = if (todayKicks >= 10) "Yes ✓" else "No — Please monitor"
        canvas.drawText("Daily goal (10 kicks) met: $goalMet", 40f, y, bodyPaint)
        y += 28f

        // Weight summary
        canvas.drawText("ತೂಕ · Weight Log", 40f, y, headerPaint)
        y += 20f
        canvas.drawLine(40f, y, 555f, y, linePaint)
        y += 18f

        if (weights.isEmpty()) {
            canvas.drawText("No weight data recorded", 40f, y, bodyPaint)
            y += 18f
        } else {
            weights.take(5).forEach { log ->
                val dateLabel = SimpleDateFormat("dd MMM", Locale.ENGLISH).format(Date(log.loggedAt))
                canvas.drawText("$dateLabel — ${log.weightKg} kg", 40f, y, bodyPaint)
                y += 16f
            }
        }
        y += 14f

        // BP summary
        canvas.drawText("ರಕ್ತದೊತ್ತಡ · Blood Pressure Log", 40f, y, headerPaint)
        y += 20f
        canvas.drawLine(40f, y, 555f, y, linePaint)
        y += 18f

        if (bpLogs.isEmpty()) {
            canvas.drawText("No BP data recorded", 40f, y, bodyPaint)
            y += 18f
        } else {
            bpLogs.take(5).forEach { log ->
                val dateLabel = SimpleDateFormat("dd MMM", Locale.ENGLISH).format(Date(log.loggedAt))
                val status = when {
                    log.systolic >= 140 || log.diastolic >= 90 -> "HIGH"
                    log.systolic >= 130 || log.diastolic >= 80 -> "ELEVATED"
                    else -> "Normal"
                }
                canvas.drawText(
                    "$dateLabel — ${log.systolic}/${log.diastolic} mmHg ($status)",
                    40f, y, bodyPaint
                )
                y += 16f
            }
        }
        y += 14f

        // Checkups
        canvas.drawText("ತಪಾಸಣೆ · Upcoming Checkups", 40f, y, headerPaint)
        y += 20f
        canvas.drawLine(40f, y, 555f, y, linePaint)
        y += 18f

        if (checkups.isEmpty()) {
            canvas.drawText("No upcoming checkups scheduled", 40f, y, bodyPaint)
            y += 18f
        } else {
            checkups.take(5).forEach { checkup ->
                val dateLabel = SimpleDateFormat(
                    "dd MMM yyyy", Locale.ENGLISH
                ).format(Date(checkup.scheduledDate))
                val daysLeft = ((checkup.scheduledDate - System.currentTimeMillis()) /
                        (1000 * 60 * 60 * 24)).toInt()
                canvas.drawText(
                    "${checkup.title} — $dateLabel ($daysLeft days remaining)",
                    40f, y, bodyPaint
                )
                y += 16f
            }
        }

        y += 20f
        canvas.drawLine(40f, y, 555f, y, linePaint)
        y += 16f
        canvas.drawText(
            "This report was generated by Matru-Sneh app for ASHA worker review.",
            40f, y, subPaint
        )

        pdfDocument.finishPage(page)

        // Save to file
        val fileName = "MatruSneh_Report_${
            SimpleDateFormat("yyyyMMdd_HHmm", Locale.ENGLISH).format(Date())
        }.pdf"
        val file = File(context.getExternalFilesDir(null), fileName)
        pdfDocument.writeTo(FileOutputStream(file))
        pdfDocument.close()

        // Share
        val uri = FileProvider.getUriForFile(
            context,
            "${context.packageName}.provider",
            file
        )
        val intent = Intent(Intent.ACTION_SEND).apply {
            type = "application/pdf"
            putExtra(Intent.EXTRA_STREAM, uri)
            putExtra(Intent.EXTRA_SUBJECT, "Matru-Sneh Health Report — ${ profile?.motherName ?: "" }")
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
        }
        context.startActivity(Intent.createChooser(intent, "Share Health Report"))
    }
}