package com.mirea.servicesabc.task7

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

@Composable
fun RandomNumberScreen(
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var isConnected by remember { mutableStateOf(false) }
    var lastNumber by remember { mutableStateOf(0) }

    val serviceConnection = remember {
        object : ServiceConnection {
            override fun onServiceConnected(name: ComponentName?, service: IBinder?) {
                val binder = service as RandomNumberService.RandomNumberBinder
                isConnected = true

                binder.setOnNumberUpdateListener { number ->
                    lastNumber = number
                }
            }

            override fun onServiceDisconnected(name: ComponentName?) {
                isConnected = false
            }
        }
    }

    DisposableEffect(Unit) {
        onDispose {
            if (isConnected) {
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
            text = "Random number",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(60.dp))

        Text(
            text = lastNumber.toString(),
            fontSize = 72.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(60.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(20.dp)
        ) {
            Button(
                onClick = {
                    val intent = Intent(context, RandomNumberService::class.java)
                    context.bindService(intent, serviceConnection, Context.BIND_AUTO_CREATE)
                },
                enabled = !isConnected
            ) {
                Text("Connect")
            }

            Button(
                onClick = {
                    context.unbindService(serviceConnection)
                    isConnected = false
                },
                enabled = isConnected
            ) {
                Text("Disconnect")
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