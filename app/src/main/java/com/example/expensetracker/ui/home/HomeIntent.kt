package com.example.expensetracker.ui.home

import com.example.expensetracker.core.base.MviIntent

sealed class HomeIntent : MviIntent {
    object LoadData : HomeIntent()
    data class OnExpenseClick(val id: Long) : HomeIntent()
}
