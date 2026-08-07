package com.mrashidcit.memoryleaksplayground

import android.content.Intent
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mrashidcit.memoryleaksplayground.ui.theme.MemoryLeaksPlaygroundTheme
import com.mrashidcit.memoryleaksplayground.util.Analytics


private val TAG = MainActivity::class.simpleName

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MemoryLeaksPlaygroundTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun MainScreen(modifier: Modifier = Modifier) {
    
    val context = LocalContext.current
    
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "MainActivity",
            modifier = modifier
        )
        Spacer(modifier = Modifier.height(6.dp))
        Button(
            onClick = {
                
                val intent = Intent(context, SettingActivity::class.java)
                context.startActivity(intent)
                
            }
        ) {
            Text("Next")

        }

        Spacer(modifier = Modifier.height(6.dp))

        Button(
            onClick = {
                Log.d(TAG, "MainScreen: context = ${Analytics.context.hashCode()}")
            }
        ) {
            Text("Test")
        }

    }

}

@Preview(showBackground = true)
@Composable
fun MainScreenPreview() {
    MemoryLeaksPlaygroundTheme {
        MainScreen()
    }
}