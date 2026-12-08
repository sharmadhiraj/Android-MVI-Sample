package com.sharmadhiraj.android_mvi_sample.counter

sealed interface CounterIntent {
    data object Increment : CounterIntent
    data object Decrement : CounterIntent
    data object Reset : CounterIntent
}
