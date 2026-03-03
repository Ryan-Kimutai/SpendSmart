// Dev 2 – Data model representing a single expense entry
package com.example.spendsmart

data class Expense(
    val id: Int = 0,
    val amount: Double,
    val description: String,
    val category: String,
    val date: String
)
