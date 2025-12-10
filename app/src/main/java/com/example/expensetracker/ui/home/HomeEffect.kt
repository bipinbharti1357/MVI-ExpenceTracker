package com.example.expensetracker.ui.home

import com.example.expensetracker.core.base.MviEffect


sealed class HomeEffect : MviEffect {
    data class ShowToast(val message: String) : HomeEffect()
}
