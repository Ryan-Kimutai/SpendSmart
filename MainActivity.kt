// Dev 3 – Handles the Add Expense screen: input validation and saving to database
package com.example.spendsmart

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import java.text.SimpleDateFormat
import java.util.*

class MainActivity : AppCompatActivity() {

    private lateinit var db: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        db = DatabaseHelper(this)

        val etAmount = findViewById<EditText>(R.id.etAmount)
        val etDescription = findViewById<EditText>(R.id.etDescription)
        val spinner = findViewById<Spinner>(R.id.spinnerCategory)
        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnHistory = findViewById<Button>(R.id.btnHistory)
        val btnSummary = findViewById<Button>(R.id.btnSummary)

        val categories = listOf("Food", "Transport", "Housing", "Health", "Education", "Entertainment", "Other")
        spinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, categories)

        btnAdd.setOnClickListener {
            val amount = etAmount.text.toString().toDoubleOrNull()
            val desc = etDescription.text.toString().trim()

            if (amount == null || amount <= 0) {
                Toast.makeText(this, "Enter a valid amount", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            if (desc.isEmpty()) {
                Toast.makeText(this, "Enter a description", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val date = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
            val expense = Expense(
                amount = amount,
                description = desc,
                category = spinner.selectedItem.toString(),
                date = date
            )

            if (db.addExpense(expense)) {
                Toast.makeText(this, "Expense added!", Toast.LENGTH_SHORT).show()
                etAmount.text.clear()
                etDescription.text.clear()
            } else {
                Toast.makeText(this, "Failed to save", Toast.LENGTH_SHORT).show()
            }
        }

        btnHistory.setOnClickListener {
            startActivity(Intent(this, HistoryActivity::class.java))
        }

        btnSummary.setOnClickListener {
            startActivity(Intent(this, SummaryActivity::class.java))
        }
    }
}