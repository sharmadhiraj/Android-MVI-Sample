package com.sharmadhiraj.android_mvi_sample.counter

sealed interface CounterEffect {
    data class MilestoneReached(val count: Int) : CounterEffect
}
