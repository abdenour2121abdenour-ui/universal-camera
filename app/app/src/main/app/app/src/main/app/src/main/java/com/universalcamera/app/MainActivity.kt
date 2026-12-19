package com.universalcamera.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CameraApp()
        }
    }
}

@Composable
fun CameraApp() {
    var cameraName by remember { mutableStateOf("") }
    var cameras by remember { mutableStateOf(listOf<String>()) }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp)
        ) {
            Text(
                text = "الكاميرات الموحدة",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = cameraName,
                onValueChange = { cameraName = it },
                label = { Text("اسم الكاميرا") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = {
                    if (cameraName.isNotBlank()) {
                        cameras = cameras + cameraName
                        cameraName = ""
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("إضافة كاميرا")
            }

            Spacer(modifier = Modifier.height(20.dp))

            Text("قائمة الكاميرات")

            LazyColumn {
                items(cameras) { camera ->
                    Text(
                        text = "📷 $camera",
                        modifier = Modifier.padding(10.dp)
                    )
                }
            }
        }
    }
}
