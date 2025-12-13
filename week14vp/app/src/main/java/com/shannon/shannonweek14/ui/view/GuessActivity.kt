package com.shannon.shannonweek14.ui.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.shannon.shannonweek14.ui.theme.ColorPalette
import com.shannon.shannonweek14.ui.theme.Theme
import com.shannon.shannonweek14.ui.viewmodel.EmojiQuizViewModel

class GuessEmojiActivity : ComponentActivity() {

    private val vm = EmojiQuizViewModel()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Theme {
                if (vm.showResult.value) {
                    EmojiResultScreen(vm)
                } else {
                    EmojiQuizScreen(vm)
                }
            }
        }
    }
}

@Composable
fun EmojiQuizScreen(vm: EmojiQuizViewModel) {
    val quiz = vm.quizList[vm.currentIndex.value]

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("🤔 Guess The Emoji", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(24.dp))

        Text(quiz.emoji, style = MaterialTheme.typography.displayMedium)

        Spacer(modifier = Modifier.height(12.dp))

        Text("What word is this?", style = MaterialTheme.typography.bodyLarge)

        Spacer(modifier = Modifier.height(24.dp))

        quiz.options.forEach { option ->
            val isSelected = vm.selectedAnswer.value == option
            val background = when {
                isSelected && option == quiz.correctAnswer -> ColorPalette.primary
                isSelected && option != quiz.correctAnswer -> Color.Red
                else -> ColorPalette.secondary
            }
            Button(
                onClick = { if (vm.selectedAnswer.value == null) vm.selectAnswer(option) },
                colors = ButtonDefaults.buttonColors(containerColor = background),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
            ) {
                Text(option)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = { vm.nextQuestion() },
            enabled = vm.selectedAnswer.value != null,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Next →")
        }
    }
}

@Composable
fun EmojiResultScreen(vm: EmojiQuizViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("🎉 Emoji Challenge Done!", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(24.dp))

        Text("Your Score", style = MaterialTheme.typography.bodyLarge)
        Text("${vm.score.value} / ${vm.quizList.size}", style = MaterialTheme.typography.displayMedium)

        Spacer(modifier = Modifier.height(24.dp))

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            Button(onClick = { vm.resetQuiz() }, modifier = Modifier.weight(1f)) {
                Text("Play Again")
            }

            Button(onClick = { /* Back to Home */ }, modifier = Modifier.weight(1f)) {
                Text("Home")
            }
        }
    }
}
