import java.time.Instant

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.plugin.compose")
}

android {
    namespace = "dev.shipit.demo"
    compileSdk = 37

    defaultConfig {
        applicationId = "dev.shipit.gradlebuildspeed"
        minSdk = 29
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"
    }

    flavorDimensions += "state"
    productFlavors {
        create("broken") {
            dimension = "state"
            applicationIdSuffix = ".broken"
            resValue("string", "app_name", "Build speed (broken)")
        }
        create("fixed") {
            dimension = "state"
            applicationIdSuffix = ".fixed"
            resValue("string", "app_name", "Build speed (fixed)")
        }
    }

    buildFeatures {
        compose = true
        resValues = true
    }
}

@CacheableTask
abstract class GenerateBuildStamp : DefaultTask() {
    @get:Input
    abstract val stamp: Property<String>

    @get:OutputDirectory
    abstract val outputDir: DirectoryProperty

    @TaskAction
    fun write() {
        val file = outputDir.file("BuildStamp.kt")
        val source = buildString {
            appendLine("package dev.shipit.demo")
            appendLine()
            appendLine("object BuildStamp {")
            appendLine("    const val VALUE = \"${stamp.get()}\"")
            appendLine("}")
        }
        file.get().asFile.writeText(source)
    }
}

abstract class WallClock :
    ValueSource<String, ValueSourceParameters.None> {
    override fun obtain(): String {
        return Instant.now().toString()
    }
}

androidComponents {
    onVariants { variant ->
        val stampValue = if (variant.flavorName == "broken") {
            providers.of(WallClock::class) {}
        } else {
            val versionName = variant.outputs.single().versionName
            versionName.map { "v$it" }
        }
        val name = variant.name.replaceFirstChar { it.uppercase() }
        val stampTask = tasks.register<GenerateBuildStamp>(
            "generate${name}BuildStamp",
        ) {
            stamp.set(stampValue)
        }
        variant.sources.kotlin?.addGeneratedSourceDirectory(
            stampTask,
            GenerateBuildStamp::outputDir,
        )
    }
}

dependencies {
    implementation(project(":core:ui"))
    implementation(project(":feature:checklist"))
    implementation(platform("androidx.compose:compose-bom:2026.09.00"))
    implementation("androidx.compose.material3:material3")
    implementation("androidx.compose.ui:ui")
    implementation("androidx.activity:activity-compose:1.13.0")
}
