package dev.shipit.demo

import dev.shipit.demo.core.ui.FixedGreen

object Variant {
    const val LABEL = "FIXED flavor"
    val accent = FixedGreen

    const val STAMP_SOURCE =
        "versionName from the variant, wired in as a task input."

    const val STAMP_EFFECT =
        "Same input, same output. The stamp task is UP-TO-DATE, " +
            "so nothing after it has to run again."

    const val RERUN_SUMMARY =
        "assembleFixedDebug twice, no edits, configuration " +
            "cache reused. The second build has nothing to do."

    val RERUN_TASKS = listOf(
        "74 up-to-date",
        "",
        "Nothing executed.",
    )

    const val CLEAN_SUMMARY =
        "After clean, the inputs are the same as before, so " +
            "the outputs come back from the build cache."

    val CLEAN_TASKS = listOf(
        "generateFixedDebugBuildStamp",
        "  FROM-CACHE",
        "compileFixedDebugKotlin",
        "  FROM-CACHE",
        "dexBuilderFixedDebug",
        "  FROM-CACHE",
    )
}
