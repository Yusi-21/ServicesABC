package com.mirea.servicesabc.task5

import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.ServiceConnection
import android.os.IBinder
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import kotlin.jvm.java


@Composable
fun TimerScreen(
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var seconds by remember { mutableStateOf(0) }

    var isServiceRunning by remember { mutableStateOf(false) }

    val serviceConnection = remember {
        object : ServiceConnection {
            override fun onServiceConnected(name: ComponentName?, service: IBinder?) {
                val binder = service as TimerService.LocalBinder
                val timerService = binder.getService()
                timerService.setOnSecondsUpdateListener { newSeconds ->
                    seconds = newSeconds
                }
                isServiceRunning = true
            }

            override fun onServiceDisconnected(name: ComponentName?) {
                isServiceRunning = false
            }
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            if (isServiceRunning) {
                context.unbindService(serviceConnection)
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Spacer(modifier = Modifier.height(60.dp))

        Text(
            text = "Time counter",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(60.dp))

        Text(
            text = "%02d".format(seconds),
            fontSize = 72.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(40.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Button(
                onClick = {
                    val intent = Intent(context, TimerService::class.java)
                    ContextCompat.startForegroundService(context, intent)
                    context.bindService(intent, serviceConnection, Context.BIND_AUTO_CREATE)
                }
            ) {
                Text("Start")
            }

            Button(
                onClick = {
                    val intent = Intent(context, TimerService::class.java)
                    context.stopService(intent)
                    if (isServiceRunning) {
                        context.unbindService(serviceConnection)
                        isServiceRunning = false
                    }
                    seconds = 0
                }
            ) {
                Text("Stop")
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = onBack
        ) {
            Text("Back")
        }
    }
}