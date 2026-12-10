package com.example.musicplayerui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.musicplayerui.screens.MusicPlayerScreen
import com.example.musicplayerui.ui.theme.MusicPlayerUITheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MusicPlayerUITheme {
                MusicPlayerScreen()

            }
        }
    }
}

