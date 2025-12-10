package com.example.expensetracker.ui.home

data class ExpenseUI(
    val id: Long,
    val title: String,
    val formattedAmount: String,
    val category: String,
    val dateFormatted: String
)
