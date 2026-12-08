package com.sharmadhiraj.android_mvi_sample.counter

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class CounterReducerTest {

    @Test
    fun incrementAddsOne() {
        assertEquals(CounterState(1), reduce(CounterState(0), CounterIntent.Increment))
    }

    @Test
    fun decrementSubtractsOne() {
        assertEquals(CounterState(-1), reduce(CounterState(0), CounterIntent.Decrement))
    }

    @Test
    fun resetReturnsInitialState() {
        assertEquals(CounterState(), reduce(CounterState(7), CounterIntent.Reset))
    }

    @Test
    fun milestoneEffectOnlyOnIncrementToMultipleOfStep() {
        assertEquals(
            CounterEffect.MilestoneReached(MILESTONE_STEP),
            effectFor(CounterState(MILESTONE_STEP), CounterIntent.Increment),
        )
        assertNull(effectFor(CounterState(MILESTONE_STEP), CounterIntent.Decrement))
        assertNull(effectFor(CounterState(MILESTONE_STEP + 1), CounterIntent.Increment))
    }
}
