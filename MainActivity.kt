package com.universalcamera.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { UniversalCameraApp() }
    }
}

@Composable
fun UniversalCameraApp() {
    var cameraName by remember { mutableStateOf("") }
    var cameraAddress by remember { mutableStateOf("") }
    var cameras by remember { mutableStateOf(listOf<Pair<String, String>>()) }

    MaterialTheme(colorScheme = darkColorScheme(
        primary = Color(0xFF53B7A5),
        background = Color(0xFF101820),
        surface = Color(0xFF1B2833)
    )) {
        Surface(Modifier.fillMaxSize(), color = Color(0xFF101820)) {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                item {
                    Text("الكاميرات الموحدة", color = Color.White, fontSize = 27.sp, fontWeight = FontWeight.Bold)
                    Text("منصة واحدة لإدارة كاميراتك المختلفة", color = Color(0xFFB7C7D1), fontSize = 14.sp)
                }
                item {
                    Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF1B2833))) {
                        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text("إضافة كاميرا", color = Color.White, fontSize = 19.sp, fontWeight = FontWeight.SemiBold)
                            OutlinedTextField(
                                value = cameraName, onValueChange = { cameraName = it },
                                label = { Text("اسم الكاميرا") }, singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                            OutlinedTextField(
                                value = cameraAddress, onValueChange = { cameraAddress = it },
                                label = { Text("عنوان الشبكة أو IP (اختياري الآن)") }, singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Button(
                                onClick = {
                                    if (cameraName.isNotBlank()) {
                                        cameras = cameras + (cameraName.trim() to cameraAddress.trim())
                                        cameraName = ""; cameraAddress = ""
                                    }
                                },
                                modifier = Modifier.fillMaxWidth()
                            ) { Text("إضافة إلى القائمة") }
                        }
                    }
                }
                item {
                    Text("كاميراتي", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
                    if (cameras.isEmpty()) {
                        Text("لم تتم إضافة كاميرات بعد.", color = Color(0xFFB7C7D1), modifier = Modifier.padding(top = 8.dp))
                    }
                }
                items(cameras.size) { index ->
                    Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF1B2833))) {
                        Row(
                            Modifier.fillMaxWidth().padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(Modifier.weight(1f)) {
                                Text(cameras[index].first, color = Color.White, fontWeight = FontWeight.Bold)
                                Text(cameras[index].second.ifBlank { "لم يُحدد عنوان اتصال" }, color = Color(0xFFB7C7D1), fontSize = 12.sp)
                            }
                            Text("غير متصلة", color = Color(0xFFFFC36B), fontSize = 12.sp)
                        }
                    }
                }
                item {
                    Card(colors = CardDefaults.cardColors(containerColor = Color(0xFF263744))) {
                        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text("نسخة تأسيسية 0.1.0", color = Color.White, fontWeight = FontWeight.Bold)
                            Text(
                                "هذه النسخة تختبر الواجهة وإضافة الكاميرات إلى القائمة فقط. لم يُفعّل بث الفيديو أو اتصال Yoosee بعد.",
                                color = Color(0xFFD4E0E6), fontSize = 13.sp
                            )
                        }
                    }
                }
            }
        }
    }
}
