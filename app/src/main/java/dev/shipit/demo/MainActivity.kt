package dev.shipit.demo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import dev.shipit.demo.core.ui.BigButton
import dev.shipit.demo.core.ui.DemoTheme
import dev.shipit.demo.core.ui.InfoCard
import dev.shipit.demo.feature.checklist.ChecklistSection

private enum class Section {
    Stamp,
    Reruns,
    AfterClean,
    Checklist,
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DemoTheme {
                Surface(Modifier.fillMaxSize()) {
                    DemoScreen()
                }
            }
        }
    }
}

@Composable
private fun DemoScreen() {
    var section by rememberSaveable { mutableStateOf(Section.Stamp) }
    Column(
        modifier = Modifier
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
    ) {
        Text(
            text = "Gradle build speed",
            fontSize = 30.sp,
            fontWeight = FontWeight.Bold,
        )
        Text(
            text = Variant.LABEL,
            color = Variant.accent,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 12.dp),
        )
        BigButton("Show build stamp") { section = Section.Stamp }
        BigButton("Show what reruns") { section = Section.Reruns }
        BigButton("Show after clean") { section = Section.AfterClean }
        BigButton("Show build checklist") {
            section = Section.Checklist
        }
        Column(Modifier.padding(top = 12.dp)) {
            when (section) {
                Section.Stamp -> StampSection()
                Section.Reruns -> RerunsSection()
                Section.AfterClean -> AfterCleanSection()
                Section.Checklist -> ChecklistSection()
            }
        }
    }
}

@Composable
private fun StampSection() {
    InfoCard(
        title = "BuildStamp.VALUE",
        body = BuildStamp.VALUE,
        accent = Variant.accent,
        monospace = true,
    )
    InfoCard(
        title = "Where it comes from",
        body = Variant.STAMP_SOURCE,
    )
    InfoCard(title = "What that costs", body = Variant.STAMP_EFFECT)
}

@Composable
private fun RerunsSection() {
    InfoCard(
        title = "No-change rebuild",
        body = Variant.RERUN_SUMMARY,
        accent = Variant.accent,
    )
    InfoCard(
        title = "Task outcomes",
        body = Variant.RERUN_TASKS.joinToString(separator = "\n"),
        monospace = true,
    )
}

@Composable
private fun AfterCleanSection() {
    InfoCard(
        title = "clean, then build again",
        body = Variant.CLEAN_SUMMARY,
        accent = Variant.accent,
    )
    InfoCard(
        title = "Task outcomes",
        body = Variant.CLEAN_TASKS.joinToString(separator = "\n"),
        monospace = true,
    )
}
