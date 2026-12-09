package com.example.ternaku

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.ternaku.navigation.AppNavigation
import com.example.ternaku.ui.theme.TernakuTheme // sesuaikan nama theme project kamu

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TernakuTheme { AppNavigation() }
        }
    }
}