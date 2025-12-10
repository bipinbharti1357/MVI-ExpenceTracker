package com.example.expensetracker.domain.usecase

import com.example.expensetracker.domain.model.Expense

interface ExpenseRepository {
    suspend fun getAllExpenses(): List<Expense>
}
