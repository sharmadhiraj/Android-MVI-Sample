package com.sharmadhiraj.android_mvi_sample.counter

const val MILESTONE_STEP = 10

fun reduce(state: CounterState, intent: CounterIntent): CounterState = when (intent) {
    CounterIntent.Increment -> state.copy(count = state.count + 1)
    CounterIntent.Decrement -> state.copy(count = state.count - 1)
    CounterIntent.Reset -> CounterState()
}

fun effectFor(state: CounterState, intent: CounterIntent): CounterEffect? =
    if (intent == CounterIntent.Increment && state.count % MILESTONE_STEP == 0) {
        CounterEffect.MilestoneReached(state.count)
    } else {
        null
    }
