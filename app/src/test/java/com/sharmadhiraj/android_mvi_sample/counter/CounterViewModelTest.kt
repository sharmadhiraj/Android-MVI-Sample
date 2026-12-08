package com.sharmadhiraj.android_mvi_sample.counter

import app.cash.turbine.test
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Test

class CounterViewModelTest {

    @Test
    fun intentsUpdateState() {
        val viewModel = CounterViewModel()
        viewModel.handleIntent(CounterIntent.Increment)
        viewModel.handleIntent(CounterIntent.Increment)
        viewModel.handleIntent(CounterIntent.Decrement)
        assertEquals(CounterState(1), viewModel.state.value)
    }

    @Test
    fun reachingMilestoneEmitsOneShotEffect() = runTest {
        val viewModel = CounterViewModel()
        viewModel.effects.test {
            repeat(MILESTONE_STEP) { viewModel.handleIntent(CounterIntent.Increment) }
            assertEquals(CounterEffect.MilestoneReached(MILESTONE_STEP), awaitItem())
            expectNoEvents()
        }
    }
}
