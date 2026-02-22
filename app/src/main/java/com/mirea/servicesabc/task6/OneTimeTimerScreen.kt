package com.mirea.servicesabc.task6

import android.content.Context
import android.content.Intent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlin.jvm.java

@Composable
fun OneTimeTimerScreen(
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var secondsInput by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.height(60.dp))

        Text(
            text = "One-time timer",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(40.dp))

        OutlinedTextField(
            value = secondsInput,
            onValueChange = { secondsInput = it.filter { char -> char.isDigit() } },
            label = { Text("Seconds") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Spacer(modifier = Modifier.height(30.dp))

        Button(
            onClick = {
                val seconds = secondsInput.toIntOrNull() ?: return@Button
                startTimer(context, seconds)
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = secondsInput.isNotBlank()
        ) {
            Text("Start the timer")
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = onBack
        ) {
            Text("Back")
        }
    }
}

private fun startTimer(context: Context, seconds: Int) {
    val intent = Intent(context, OneTimeTimerService::class.java).apply {
        putExtra("seconds", seconds)
    }
    context.startService(intent)
}