package com.example.composemigrationdemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.composemigrationdemo.navigation.AppNavHost
import com.example.composemigrationdemo.ui.theme.ComposeMigrationDemoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // setContent replaces setContentView(R.layout...). Everything inside this
        // lambda is described with composable functions instead of XML views.
        setContent {
            ComposeMigrationDemoTheme {
                AppNavHost()
            }
        }
    }
}

