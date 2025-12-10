package com.example.expensetracker.core.base


import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow

abstract class BaseViewModel<I : MviIntent, S : MviState, E : MviEffect> :
    ViewModel() {

    private val _state = MutableStateFlow(initialState())
    val state: StateFlow<S> = _state

    private val _effect = MutableSharedFlow<E>()
    val effect = _effect.asSharedFlow()

    fun sendIntent(intent: I) {
        handleIntent(intent)
    }

    protected fun setState(reduce: S.() -> S) {
        _state.value = _state.value.reduce()
    }

    protected suspend fun sendEffect(effect: E) {
        _effect.emit(effect)
    }

    protected abstract fun initialState(): S
    protected abstract fun handleIntent(intent: I)
}