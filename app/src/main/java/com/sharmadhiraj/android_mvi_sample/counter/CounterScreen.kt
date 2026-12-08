package com.sharmadhiraj.android_mvi_sample.counter

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CounterScreen(viewModel: CounterViewModel = viewModel()) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(viewModel) {
        viewModel.effects.collect { effect ->
            when (effect) {
                is CounterEffect.MilestoneReached ->
                    snackbarHostState.showSnackbar("Milestone: ${effect.count}")
            }
        }
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text("MVI Counter") }) },
        snackbarHost = { SnackbarHost(snackbarHostState) },
    ) { padding ->
        CounterContent(
            state = state,
            onIntent = viewModel::handleIntent,
            modifier = Modifier.padding(padding),
        )
    }
}

@Composable
fun CounterContent(
    state: CounterState,
    onIntent: (CounterIntent) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(24.dp, Alignment.CenterVertically),
    ) {
        Text(text = "Count: ${state.count}", style = MaterialTheme.typography.displayMedium)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Button(
                onClick = { onIntent(CounterIntent.Decrement) },
                modifier = Modifier.weight(1f),
            ) { Text("Decrement") }
            Button(
                onClick = { onIntent(CounterIntent.Increment) },
                modifier = Modifier.weight(1f),
            ) { Text("Increment") }
        }
        OutlinedButton(onClick = { onIntent(CounterIntent.Reset) }) { Text("Reset") }
    }
}

@Preview
@Composable
private fun CounterContentPreview() {
    CounterContent(state = CounterState(count = 3), onIntent = {})
}
