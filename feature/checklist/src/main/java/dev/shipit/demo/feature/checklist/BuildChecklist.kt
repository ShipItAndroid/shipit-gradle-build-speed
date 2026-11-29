package dev.shipit.demo.feature.checklist

/**
 * The gradle.properties settings this demo project ships with.
 * Plain data so the app can show them on screen.
 */
data class BuildSetting(
    val key: String,
    val value: String,
    val why: String,
)

val buildChecklist = listOf(
    BuildSetting(
        key = "org.gradle.configuration-cache",
        value = "true",
        why = "Reuses the task graph instead of rerunning scripts.",
    ),
    BuildSetting(
        key = "org.gradle.caching",
        value = "true",
        why = "Loads task outputs from the build cache after a clean.",
    ),
    BuildSetting(
        key = "org.gradle.parallel",
        value = "true",
        why = "Runs independent modules at the same time.",
    ),
    BuildSetting(
        key = "Task inputs",
        value = "stable",
        why = "No clock or random values, so tasks can be UP-TO-DATE.",
    ),
)
