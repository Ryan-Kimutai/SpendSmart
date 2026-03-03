// Dev 5 – Shows total spending per category with a pie chart visualization
package com.example.spendsmart

import android.graphics.Color
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.components.Legend
import com.github.mikephil.charting.data.*
import com.github.mikephil.charting.formatter.ValueFormatter

class SummaryActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_summary)

        val db = DatabaseHelper(this)
        val totals = db.getTotalByCategory()
        val allExpenses = db.getAllExpenses()

        val grandTotal = allExpenses.sumOf { it.amount }
        findViewById<TextView>(R.id.tvTotal).text =
            "Total Spent: KES %.2f".format(grandTotal)

        // Pie Chart
        val entries = totals.map { PieEntry(it.value.toFloat(), it.key) }
        val dataSet = PieDataSet(entries, "").apply {
            colors = listOf(
                Color.parseColor("#1565C0"),
                Color.parseColor("#FF6F00"),
                Color.parseColor("#2E7D32"),
                Color.parseColor("#AD1457"),
                Color.parseColor("#6A1B9A"),
                Color.parseColor("#00838F"),
                Color.parseColor("#558B2F")
            )
            valueTextColor = Color.DKGRAY
            valueTextSize = 12f
            
            // Move values outside the slices
            xValuePosition = PieDataSet.ValuePosition.OUTSIDE_SLICE
            yValuePosition = PieDataSet.ValuePosition.OUTSIDE_SLICE
            valueLinePart1OffsetPercentage = 80f
            valueLinePart1Length = 0.3f
            valueLinePart2Length = 0.3f
            valueLineColor = Color.LTGRAY
        }

        val pieChart = findViewById<PieChart>(R.id.pieChart)
        val pieData = PieData(dataSet)
        
        pieData.setValueFormatter(object : ValueFormatter() {
            override fun getFormattedValue(value: Float): String {
                return "KES. %,.0f".format(value)
            }
        })
        
        pieChart.apply {
            data = pieData
            description.isEnabled = false
            isDrawHoleEnabled = true
            setHoleColor(Color.TRANSPARENT)
            holeRadius = 55f
            transparentCircleRadius = 58f
            
            setCenterText("Spending")
            setCenterTextSize(16f)
            setCenterTextColor(Color.parseColor("#1565C0"))

            setDrawEntryLabels(false)
            setUsePercentValues(false)
            
            // Reset offsets to allow the chart to fill the increased height
            setExtraOffsets(20f, 15f, 20f, 15f)

            // Legend configuration
            legend.apply {
                verticalAlignment = Legend.LegendVerticalAlignment.BOTTOM
                horizontalAlignment = Legend.LegendHorizontalAlignment.CENTER
                orientation = Legend.LegendOrientation.HORIZONTAL
                setDrawInside(false)
                isWordWrapEnabled = true
                xEntrySpace = 15f
                yEntrySpace = 10f
                textSize = 13f
                // Add more space above the legend
                yOffset = 10f
            }

            animateY(1000)
            invalidate()
        }
    }
}