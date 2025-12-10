package com.example.expensetracker.ui.home

import com.example.expensetracker.core.base.MviState
import com.example.expensetracker.domain.model.Expense

data class HomeState(
    val isLoading: Boolean = false,
    val expenses: List<Expense> = emptyList(),
    val totalBalance: Double = 0.0
) : MviState
