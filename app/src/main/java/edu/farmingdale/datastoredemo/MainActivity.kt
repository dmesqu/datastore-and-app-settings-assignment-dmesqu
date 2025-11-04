package edu.farmingdale.datastoredemo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import edu.farmingdale.datastoredemo.ui.EmojiReleaseApp
import edu.farmingdale.datastoredemo.ui.theme.DataStoreDemoTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val repo = (application as EmojiReleaseApplication).userPreferencesRepository // added

        setContent {
            //observe saved theme so toggling recomposes the whole UI
            val isDark by repo.isDarkTheme.collectAsState(initial = false)
            DataStoreDemoTheme(darkTheme = isDark) {
                EmojiReleaseApp()
            }
        }
    }
}
