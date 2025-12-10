package com.example.expensetracker.domain.usecase

import com.example.expensetracker.domain.model.Expense

class GetExpensesUseCase(
    private val repo: ExpenseRepository
) {
    suspend operator fun invoke(): List<Expense> {
        return repo.getAllExpenses()
    }
}
