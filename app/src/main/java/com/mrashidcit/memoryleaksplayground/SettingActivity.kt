package com.mrashidcit.memoryleaksplayground

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.lifecycleScope
import com.mrashidcit.memoryleaksplayground.ui.theme.MemoryLeaksPlaygroundTheme
import com.mrashidcit.memoryleaksplayground.util.Analytics
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.Runnable
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class SettingActivity : ComponentActivity() {

    private val TAG = SettingActivity::class.java.simpleName

    val runnable = Runnable {

        try {
            for (i in 0..2000) {
                Log.d(TAG, "Runnable - $i ... SettingActivity = ${this@SettingActivity.hashCode()}")

                if (Thread.currentThread().isInterrupted) {
                    Log.d(TAG, "Thread interrupted")

                    return@Runnable
                }

                Thread.sleep(2000L)
            }
        } catch (_: InterruptedException) {
            Log.d(TAG, "$TAG - Thread interrupted while sleeping")
        }


    }

    var thread: Thread? = null

    // private val handler: Handler? = Looper.myLooper()?.let { Handler(it) }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Analytics.context = this

        Log.d(TAG, "$TAG - onCreate: context = ${Analytics.context?.hashCode()}")

        /**
        thread = Thread(runnable).apply {
        start()
        }
         */

        // handler?.postDelayed(runnable, 2000L)

        // +++++++ Wrong Approach +++++++
        /**
        GlobalScope.launch {
        for(i in 0..2000) {
        Log.d(TAG, "coroutineScope - $i ... SettingActivity = ${this@SettingActivity.hashCode()}")

        delay(2000L)
        }
        }
         */


        // +++++++ Correct Approach ++++++
        lifecycleScope.launch {
            for (i in 0..2000) {
                Log.d(
                    TAG,
                    "coroutineScope - $i ... SettingActivity = ${this@SettingActivity.hashCode()}"
                )

                delay(2000L)
            }
        }


        enableEdgeToEdge()
        setContent {
            MemoryLeaksPlaygroundTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    SettingScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }


    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "$TAG - onDestroy: ")

        /**
        thread?.interrupt()
        thread = null
         */

        // handler?.removeCallbacksAndMessages(null)

    }
}

@Composable
fun SettingScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Setting Screen",
            modifier = modifier
        )
    }
}

@Preview(showBackground = true)
@Composable
fun SettingScreen() {
    MemoryLeaksPlaygroundTheme {
        SettingScreen()
    }
}