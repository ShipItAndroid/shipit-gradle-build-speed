package dev.shipit.demo

import dev.shipit.demo.core.ui.BrokenRed

object Variant {
    const val LABEL = "BROKEN flavor"
    val accent = BrokenRed

    const val STAMP_SOURCE =
        "The wall clock, read by a ValueSource on every build."

    const val STAMP_EFFECT =
        "The value is new on every build, so the generated file " +
            "changes, Kotlin recompiles and the APK is rebuilt, " +
            "even when no source file changed."

    const val RERUN_SUMMARY =
        "assembleBrokenDebug twice, no edits, configuration " +
            "cache reused. The second build still does real work."

    val RERUN_TASKS = listOf(
        "5 executed, 69 up-to-date",
        "",
        "generateBrokenDebugBuildStamp",
        "compileBrokenDebugKotlin",
        "dexBuilderBrokenDebug",
        "mergeProjectDexBrokenDebug",
        "packageBrokenDebug",
    )

    const val CLEAN_SUMMARY =
        "After clean, the stamp has a new value, so the cache " +
            "key changes and compile misses the build cache."

    val CLEAN_TASKS = listOf(
        "generateBrokenDebugBuildStamp",
        "  executed",
        "compileBrokenDebugKotlin",
        "  executed",
        "dexBuilderBrokenDebug",
        "  executed",
    )
}
