package com.sharmadhiraj.android_mvi_sample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.sharmadhiraj.android_mvi_sample.counter.CounterScreen
import com.sharmadhiraj.android_mvi_sample.theme.AndroidMVISampleTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AndroidMVISampleTheme {
                CounterScreen()
            }
        }
    }
}
