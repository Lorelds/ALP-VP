package com.shannon.shannonweek14.ui.view

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment

import com.shannon.shannonweek14.ui.theme.ColorPalette
import com.shannon.shannonweek14.ui.theme.Theme
import com.shannon.shannonweek14.ui.view.GuessEmojiActivity // nanti buat activity ini

class HomeActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            Theme {
                HomeScreen()
            }
        }
    }

    @Composable
    fun HomeScreen() {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text(
                text = "What do you want to do today?",
                style = MaterialTheme.typography.titleLarge,
                color = ColorPalette.textPrimary
            )

            Spacer(modifier = Modifier.height(32.dp))

            //  Songs Quiz Card
            CardMenu(
                title = "🎵 Songs Quiz",
                description = "Small fun quiz guessing song lyrics."
            ) {
                startActivity(Intent(this@HomeActivity, SongsActivity::class.java))
            }

            Spacer(modifier = Modifier.height(16.dp))

            //  Journal Card
            CardMenu(
                title = "📓 Journal",
                description = "Write and save your daily thoughts."
            ) {
                startActivity(Intent(this@HomeActivity, JournalActivity::class.java))
            }

            Spacer(modifier = Modifier.height(16.dp))

            //  Guess The Emoji Card
            CardMenu(
                title = "🤔 Guess The Emoji",
                description = "Decode the emoji puzzle!"
            ) {
                startActivity(Intent(this@HomeActivity, GuessEmojiActivity::class.java))
            }
        }
    }

    @Composable
    fun CardMenu(
        title: String,
        description: String,
        onClick: () -> Unit
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onClick() },
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = ColorPalette.background)
        ) {
            Column(
                modifier = Modifier
                    .padding(16.dp)
            ) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = ColorPalette.primary
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = ColorPalette.textPrimary
                )
            }
        }
    }
}
