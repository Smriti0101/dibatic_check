package com.worldheart.utils

import android.content.Context
import android.os.Environment
import com.itextpdf.text.*
import com.itextpdf.text.pdf.PdfPCell
import com.itextpdf.text.pdf.PdfPTable
import com.itextpdf.text.pdf.PdfWriter
import com.worldheart.data.model.PredictionResult
import com.worldheart.data.model.HealthData
import timber.log.Timber
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.*

object PDFReportGenerator {
    
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault())
    
    fun generateHealthReport(
        context: Context,
        predictionResult: PredictionResult,
        healthData: HealthData?,
        fileName: String? = null
    ): File? {
        return try {
            val file = File(
                context.getExternalFilesDir(Environment.DIRECTORY_DOCUMENTS),
                fileName ?: "health_report_${System.currentTimeMillis()}.pdf"
            )
            
            val document = Document(PageSize.A4)
            PdfWriter.getInstance(document, FileOutputStream(file))
            document.open()
            
            // Title
            val titleFont = Font(Font.FontFamily.HELVETICA, 20f, Font.BOLD, BaseColor.BLACK)
            val title = Paragraph("Diabetes risk report", titleFont)
            title.alignment = Element.ALIGN_CENTER
            title.spacingAfter = 20f
            document.add(title)
            
            // Date
            val dateFont = Font(Font.FontFamily.HELVETICA, 10f, Font.NORMAL, BaseColor.GRAY)
            val date = Paragraph("Generated: ${dateFormat.format(Date())}", dateFont)
            date.alignment = Element.ALIGN_CENTER
            date.spacingAfter = 20f
            document.add(date)
            
            // Prediction Result Section
            addSectionTitle(document, "Prediction Result")
            val resultTable = PdfPTable(2)
            resultTable.widthPercentage = 100f
            
            addTableRow(resultTable, "Prediction", predictionResult.prediction.name)
            addTableRow(resultTable, "Risk Level", predictionResult.riskLevel.name)
            addTableRow(resultTable, "Probability", "${(predictionResult.probability * 100).toInt()}%")
            addTableRow(resultTable, "Confidence", "${(predictionResult.confidence * 100).toInt()}%")
            addTableRow(resultTable, "Model Version", predictionResult.modelVersion)
            
            document.add(resultTable)
            document.add(Paragraph(" "))
            
            // Health Data Section
            if (healthData != null) {
                addSectionTitle(document, "Health Data")
                val healthTable = PdfPTable(2)
                healthTable.widthPercentage = 100f
                
                addTableRow(healthTable, "Age", healthData.age.toString())
                addTableRow(healthTable, "Gender", healthData.gender.name)
                addTableRow(healthTable, "Pregnancies", healthData.pregnancies.toString())
                addTableRow(healthTable, "Glucose", "${healthData.glucose} mg/dL")
                addTableRow(healthTable, "Blood pressure", "${healthData.bloodPressure} mmHg")
                addTableRow(healthTable, "Skin thickness", "${healthData.skinThickness} mm")
                addTableRow(healthTable, "Insulin", "${healthData.insulin} μU/mL")
                addTableRow(healthTable, "BMI", String.format(Locale.getDefault(), "%.1f", healthData.bmi))
                addTableRow(
                    healthTable,
                    "Diabetes pedigree",
                    String.format(Locale.getDefault(), "%.3f", healthData.diabetesPedigreeFunction)
                )
                
                document.add(healthTable)
                document.add(Paragraph(" "))
            }
            
            // Recommendations Section
            addSectionTitle(document, "Recommendations")
            predictionResult.recommendations.forEachIndexed { index, recommendation ->
                val rec = Paragraph("${index + 1}. $recommendation")
                rec.spacingAfter = 5f
                document.add(rec)
            }
            
            document.close()
            
            Timber.d("PDF report generated: ${file.absolutePath}")
            file
        } catch (e: Exception) {
            Timber.e(e, "Error generating PDF report")
            null
        }
    }
    
    private fun addSectionTitle(document: Document, title: String) {
        val font = Font(Font.FontFamily.HELVETICA, 14f, Font.BOLD, BaseColor.BLACK)
        val paragraph = Paragraph(title, font)
        paragraph.spacingBefore = 10f
        paragraph.spacingAfter = 10f
        document.add(paragraph)
    }
    
    private fun addTableRow(table: PdfPTable, label: String, value: String) {
        val labelCell = PdfPCell(Phrase(label))
        labelCell.backgroundColor = BaseColor.LIGHT_GRAY
        labelCell.setPadding(5f)

        val valueCell = PdfPCell(Phrase(value))
        valueCell.setPadding(5f)
        
        table.addCell(labelCell)
        table.addCell(valueCell)
    }
}

