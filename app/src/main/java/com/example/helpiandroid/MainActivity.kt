@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.helpiandroid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.ExperimentalMaterial3Api
import com.example.helpiandroid.ui.navigation.AppNavigation
import com.example.helpiandroid.ui.theme.HelpiAndroidTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()



        setContent {
            HelpiAndroidTheme {
                AppNavigation()
            }
        }
    }
}

