// Dev 2 – Manages local SQLite storage for all expense records
package com.example.spendsmart

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "spendsmart.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """CREATE TABLE expenses (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                amount REAL,
                description TEXT,
                category TEXT,
                date TEXT
            )"""
        )
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS expenses")
        onCreate(db)
    }

    fun addExpense(expense: Expense): Boolean {
        val db = writableDatabase
        val cv = ContentValues().apply {
            put("amount", expense.amount)
            put("description", expense.description)
            put("category", expense.category)
            put("date", expense.date)
        }
        val result = db.insert("expenses", null, cv)
        db.close()
        return result != -1L
    }

    fun getAllExpenses(): List<Expense> {
        val list = mutableListOf<Expense>()
        val db = readableDatabase
        val cursor = db.rawQuery("SELECT * FROM expenses ORDER BY id DESC", null)
        while (cursor.moveToNext()) {
            list.add(
                Expense(
                    id = cursor.getInt(0),
                    amount = cursor.getDouble(1),
                    description = cursor.getString(2),
                    category = cursor.getString(3),
                    date = cursor.getString(4)
                )
            )
        }
        cursor.close()
        db.close()
        return list
    }

    fun getTotalByCategory(): Map<String, Double> {
        val map = mutableMapOf<String, Double>()
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT category, SUM(amount) FROM expenses GROUP BY category", null
        )
        while (cursor.moveToNext()) {
            map[cursor.getString(0)] = cursor.getDouble(1)
        }
        cursor.close()
        db.close()
        return map
    }
}