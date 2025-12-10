package com.example.expensetracker.ui.home

import androidx.lifecycle.viewModelScope
import com.example.expensetracker.core.base.BaseViewModel
import com.example.expensetracker.domain.usecase.GetExpensesUseCase
import kotlinx.coroutines.launch

class HomeViewModel(
    private val getExpensesUseCase: GetExpensesUseCase
) : BaseViewModel<HomeIntent, HomeState, HomeEffect>() {

    override fun initialState() = HomeState()

    override fun handleIntent(intent: HomeIntent) {
        when (intent) {
            is HomeIntent.LoadData -> loadData()
            is HomeIntent.OnExpenseClick -> onExpenseClick(intent.id)
        }
    }

    private fun loadData() {
        viewModelScope.launch {
            setState { copy(isLoading = true) }

            val expenses = getExpensesUseCase()
            setState {
                copy(
                    isLoading = false,
                    expenses = expenses,
                    totalBalance = expenses.sumOf { it.amount }
                )
            }
        }
    }

    private fun onExpenseClick(id: Long) {
        viewModelScope.launch {
            sendEffect(HomeEffect.ShowToast("Expense ID: $id"))
        }
    }
}
