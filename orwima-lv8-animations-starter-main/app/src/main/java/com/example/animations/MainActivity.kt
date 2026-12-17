package com.example.animations

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.animations.ui.theme.AnimationsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // TODO 7a: Spremiti darkTheme kao stanje (start from isSystemInDarkTheme()) i iskoristiti ga ispod.
            AnimationsTheme(darkTheme = false) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    AppNavigation(darkTheme = false, onToggleTheme = {})
                }
            }
        }
    }
}
