package com.example.bigcounter

import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue

/**
 * Holds the counter value and the operations that can be performed on it.
 *
 * The value is backed by Compose snapshot state so any composable that reads
 * [count] automatically recomposes when it changes.
 */
@Stable
class CounterState(initialCount: Int = 0) {

    var count by mutableStateOf(initialCount)
        private set

    /** Adds one to the current value. */
    fun increment() {
        count += 1
    }

    /** Subtracts one, never going below zero. */
    fun decrement() {
        if (count > 0) count -= 1
    }

    /** Adds an arbitrary amount; negative values are ignored. */
    fun add(amount: Int) {
        if (amount > 0) count += amount
    }

    /** Returns the counter to zero. */
    fun reset() {
        count = 0
    }

    companion object {
        /** Persists only the integer value across configuration changes and process death. */
        val counterSaver: Saver<CounterState, Int> = Saver(
            save = { state -> state.count },
            restore = { saved -> CounterState(saved) }
        )
    }
}

/**
 * Remembers a [CounterState] that survives configuration changes and process death.
 */
@Composable
fun rememberCounterState(initialCount: Int = 0): CounterState =
    rememberSaveable(saver = CounterState.counterSaver) {
        CounterState(initialCount)
    }
