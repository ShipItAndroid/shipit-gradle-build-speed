package dev.shipit.demo.core.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

val BrokenRed = Color(0xFFFF6B6B)
val FixedGreen = Color(0xFF6BE38C)

private val DemoColors = darkColorScheme(
    primary = Color(0xFF8AB4F8),
    onPrimary = Color(0xFF0B1A2E),
    background = Color(0xFF101114),
    surface = Color(0xFF101114),
    surfaceVariant = Color(0xFF1E2026),
)

@Composable
fun DemoTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = DemoColors, content = content)
}

@Composable
fun BigButton(text: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 64.dp)
            .padding(vertical = 4.dp),
    ) {
        Text(text, fontSize = 22.sp, fontWeight = FontWeight.SemiBold)
    }
}

@Composable
fun InfoCard(
    title: String,
    body: String,
    accent: Color = MaterialTheme.colorScheme.primary,
    monospace: Boolean = false,
) {
    val bodyFont = if (monospace) FontFamily.Monospace else null
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
    ) {
        Column(Modifier.padding(18.dp)) {
            Text(
                text = title,
                color = accent,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = body,
                fontSize = 20.sp,
                lineHeight = 28.sp,
                fontFamily = bodyFont,
                modifier = Modifier.padding(top = 8.dp),
            )
        }
    }
}
