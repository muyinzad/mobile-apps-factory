package com.waautomator.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                MainScreen()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainScreen() {
    var selectedTab by remember { mutableIntStateOf(0) }
    
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("WA Automator") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer
                )
            )
        },
        bottomBar = {
            NavigationBar {
                NavigationBarItem(selected = selectedTab == 0, onClick = { selectedTab = 0 }, icon = { Icon(Icons.Default.AutoAwesome, null) }, label = { Text("Auto") })
                NavigationBarItem(selected = selectedTab == 1, onClick = { selectedTab = 1 }, icon = { Icon(Icons.Default.Campaign, null) }, label = { Text("Bulk") })
                NavigationBarItem(selected = selectedTab == 2, onClick = { selectedTab = 2 }, icon = { Icon(Icons.Default.Bolt, null) }, label = { Text("Quick") })
                NavigationBarItem(selected = selectedTab == 3, onClick = { selectedTab = 3 }, icon = { Icon(Icons.Default.Schedule, null) }, label = { Text("Schedule") })
                NavigationBarItem(selected = selectedTab == 4, onClick = { selectedTab = 4 }, icon = { Icon(Icons.Default.History, null) }, label = { Text("Logs") })
            }
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            when (selectedTab) {
                0 -> AutoReplyTab()
                1 -> BulkMessageTab()
                2 -> QuickReplyTab()
                3 -> ScheduleTab()
                4 -> LogsTab()
            }
        }
    }
}

@Composable
fun AutoReplyTab() {
    Column {
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Auto Replies", style = MaterialTheme.typography.headlineSmall)
            Button(onClick = { }) { Text("Add") }
        }
    }
}

@Composable
fun BulkMessageTab() {
    Column {
        Text("Bulk Message", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(16.dp))
        OutlinedTextField(value = "", onValueChange = { }, label = { Text("Message") }, modifier = Modifier.fillMaxWidth(), minLines = 3)
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(value = "", onValueChange = { }, label = { Text("Phone Numbers") }, modifier = Modifier.fillMaxWidth(), minLines = 4)
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { }, modifier = Modifier.fillMaxWidth()) { Text("Send to All") }
    }
}

@Composable
fun QuickReplyTab() {
    Column {
        Text("Quick Replies", style = MaterialTheme.typography.headlineSmall)
    }
}

@Composable
fun ScheduleTab() {
    Column {
        Text("Scheduled Messages", style = MaterialTheme.typography.headlineSmall)
    }
}

@Composable
fun LogsTab() {
    Column {
        Text("Message Logs", style = MaterialTheme.typography.headlineSmall)
    }
}
