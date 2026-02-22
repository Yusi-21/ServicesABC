package com.mirea.servicesabc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.*
import androidx.navigation.compose.rememberNavController
import com.mirea.servicesabc.navigation.NavGraph
import com.mirea.servicesabc.ui.theme.ServicesABCTheme
import androidx.compose.foundation.lazy.items

data class TaskCard(
    val id: Int,
    val title: String,
    val description: String,
    val color: androidx.compose.ui.graphics.Color
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ServicesABCTheme {
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(top = 32.dp),
                    color = MaterialTheme.colorScheme.background
                ) {
                    val navController = rememberNavController()
                    NavGraph(navController = navController)
                }
            }
        }
    }
}

@Composable
fun MainScreen(
    onTimerClick: () -> Unit,
    onOneTimeTimerClick: () -> Unit,
    onRandomNumberClick: () -> Unit
) {
    val tasks = listOf(
        TaskCard(
            id = 1,
            title = "Task 5: Time counter",
            description = "Foreground service with notifications",
            color = MaterialTheme.colorScheme.primary
        ),
        TaskCard(
            id = 2,
            title = "Task 6: One-time timer",
            description = "Background service with notifications",
            color = MaterialTheme.colorScheme.secondary
        ),
        TaskCard(
            id = 3,
            title = "Task 7: Random number",
            description = "Bound service (connect / disconnect)",
            color = MaterialTheme.colorScheme.tertiary
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Services ABC",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 16.dp)
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(tasks) { task ->
                TaskCardItem(
                    task = task,
                    onClick = when(task.id) {
                        1 -> onTimerClick
                        2 -> onOneTimeTimerClick
                        else -> onRandomNumberClick
                    }
                )
            }
        }
    }
}

@Composable
fun TaskCardItem(
    task: TaskCard,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp),
        colors = CardDefaults.cardColors(
            containerColor = task.color.copy(alpha = 0.1f)
        ),
        onClick = onClick
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .fillMaxHeight()
                    .background(task.color)
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column {
                Text(
                    text = task.title,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = task.description,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun DefaultPreview() {
    ServicesABCTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            val navController = rememberNavController()
            NavGraph(navController = navController)
        }
    }
}