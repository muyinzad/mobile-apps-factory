package com.smsempire.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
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
            TopAppBar(title = { Text("SMS Empire") })
        }
    ) { padding ->
        Column(modifier = Modifier.padding(padding).padding(16.dp)) {
            TabRow(selectedTabIndex = selectedTab) {
                Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }, text = { Text("Contacts") })
                Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }, text = { Text("Campaigns") })
                Tab(selected = selectedTab == 2, onClick = { selectedTab = 2 }, text = { Text("Logs") })
            }
            Spacer(modifier = Modifier.height(16.dp))
            when (selectedTab) {
                0 -> ContactsTab()
                1 -> CampaignsTab()
                2 -> LogsTab()
            }
        }
    }
}

@Composable
fun ContactsTab() {
    Column {
        Text("Contacts", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { }) { Text("Import Contacts") }
    }
}

@Composable
fun CampaignsTab() {
    Column {
        Text("Campaigns", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { }) { Text("New Campaign") }
    }
}

@Composable
fun LogsTab() {
    Column {
        Text("SMS Logs", style = MaterialTheme.typography.headlineSmall)
    }
}
