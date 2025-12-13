package com.shannon.shannonweek14.ui.view

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.shannon.shannonweek14.data.datastore.TokenManager
import com.shannon.shannonweek14.ui.theme.ColorPalette
import com.shannon.shannonweek14.ui.theme.Theme
import com.shannon.shannonweek14.ui.viewmodel.JournalViewModel
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.graphics.Color

class JournalActivity : ComponentActivity() {

    private lateinit var vm: JournalViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val tokenManager = TokenManager(this)

        lifecycleScope.launch {
            val token = tokenManager.getToken() ?: ""
            vm = JournalViewModel(token)
            vm.loadJournals()

            setContent {
                Theme {
                    JournalMainScreen(
                        vm = vm,
                        onBackHome = { finish() }
                    )
                }
            }
        }
    }
}

@Composable
fun JournalMainScreen(
    vm: JournalViewModel,
    onBackHome: () -> Unit
) {
    var newEntry by remember { mutableStateOf("") }
    var showHistory by remember { mutableStateOf(false) }

    val journals by vm.journals.collectAsState()
    val loading by vm.loading.collectAsState()
    val error by vm.error.collectAsState()

    if (showHistory) {
        JournalHistoryScreen(journals) {
            showHistory = false
        }
    } else {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(rememberScrollState())
        ) {
            Text("📓 Journal", style = MaterialTheme.typography.titleLarge)

            Spacer(modifier = Modifier.height(24.dp))

            if (loading) Text("Loading...")

            error?.let {
                Spacer(modifier = Modifier.height(8.dp))
                Text(it, color = MaterialTheme.colorScheme.error)
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = newEntry,
                onValueChange = { newEntry = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                placeholder = { Text("Write something...") },
                maxLines = 10
            )

            Spacer(modifier = Modifier.height(24.dp))

            Button(
                onClick = {
                    if (newEntry.isNotBlank()) {
                        vm.createJournal(newEntry)
                        newEntry = ""
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save Entry")
            }

            Spacer(modifier = Modifier.height(12.dp))

            Button(
                onClick = { showHistory = true },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("View Previous Notes")
            }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = onBackHome,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = ColorPalette.primary
                )
            ) {
                Text("⬅ Back to Home")
            }
        }
    }
}

@Composable
fun JournalHistoryScreen(
    journals: List<com.shannon.shannonweek14.data.model.Journal>,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text("📝 Previous Journal Entries", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(16.dp))

        if (journals.isEmpty()) {
            Text("No previous entries yet.")
        } else {
            journals.reversed().forEach { journal ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    shape = RoundedCornerShape(8.dp),
                    colors = CardDefaults.cardColors(containerColor = ColorPalette.background)
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = journal.content,
                            color = ColorPalette.textPrimary
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = onBack,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Back")
        }
    }
}
