package dev.shipit.demo.feature.checklist

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ChecklistSection() {
    Column {
        Text(
            text = "Build checklist",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(vertical = 8.dp),
        )
        buildChecklist.forEach { setting ->
            SettingRow(setting)
        }
    }
}

@Composable
private fun SettingRow(setting: BuildSetting) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
    ) {
        Column(Modifier.padding(16.dp)) {
            Text(
                text = "${setting.key}=${setting.value}",
                color = MaterialTheme.colorScheme.primary,
                fontFamily = FontFamily.Monospace,
                fontSize = 17.sp,
            )
            Text(
                text = setting.why,
                fontSize = 20.sp,
                lineHeight = 27.sp,
                modifier = Modifier.padding(top = 6.dp),
            )
        }
    }
}
