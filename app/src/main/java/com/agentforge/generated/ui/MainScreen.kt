package com.agentforge.generated.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    var counter by remember { mutableIntStateOf(0) }
    var taskTime by remember { mutableIntStateOf(0) }

    Scaffold(
        topBar = { TopAppBar(title = { Text("أذكار ومؤقت مهام") }) }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text("الذكر الحالي: $counter", style = MaterialTheme.typography.headlineMedium)
            Button(onClick = { counter++ }, modifier = Modifier.padding(top = 16.dp)) {
                Text("تسبيح")
            }
            Spacer(modifier = Modifier.height(32.dp))
            Text("مؤقت المهام: $taskTime ثانية", style = MaterialTheme.typography.titleLarge)
            Button(onClick = { taskTime += 60 }, modifier = Modifier.padding(top = 16.dp)) {
                Text("إضافة دقيقة")
            }
        }
    }
}