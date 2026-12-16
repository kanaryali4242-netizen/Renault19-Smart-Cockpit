package com.renault19.smartcockpit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { CockpitScreen() }
    }
}

@Composable
fun CockpitScreen() {
    Row(
        modifier = Modifier.fillMaxSize().background(Color(0xFF101820)).padding(18.dp),
        horizontalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Column(
            modifier = Modifier.weight(0.9f).fillMaxHeight(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("RENAULT 19", color = Color.White, fontSize = 25.sp)
            Text("SMART COCKPIT", color = Color(0xFF80CBC4), fontSize = 15.sp)
            Spacer(Modifier.height(12.dp))
            Text("YouTube Music", color = Color.White, fontSize = 20.sp)
            Text("Şu anda çalan parça burada görünecek", color = Color.LightGray)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = {}) { Text("Önceki") }
                Button(onClick = {}) { Text("Oynat") }
                Button(onClick = {}) { Text("Sonraki") }
            }
            Spacer(Modifier.height(8.dp))
            Text("Aramalar ve bildirimler", color = Color.White, fontSize = 18.sp)
            Text("Telefon bağlantısı bekleniyor…", color = Color.LightGray)
        }
        Box(
            modifier = Modifier.weight(1.5f).fillMaxHeight()
                .background(Color(0xFF263238), RoundedCornerShape(18.dp)),
            contentAlignment = Alignment.Center
        ) {
            Text("Google Maps alanı\n(entegrasyon henüz yapılmadı)", color = Color.White,
                fontSize = 20.sp)
        }
    }
}
