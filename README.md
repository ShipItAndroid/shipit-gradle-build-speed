# Gradle build speed demo

A small Android app (Compose, three modules) for the Ship It Android
video "My Gradle Build Took [X] Minutes. Now It Takes [Y]".

The problem lives in the build, not the running app. The app shows
what each flavor's build produced and which tasks did work on a
rebuild.

## What breaks

The app module generates a `BuildStamp.kt` source file per variant
(`app/build.gradle.kts`, task `generate<Variant>BuildStamp`).

- **broken** flavor: the stamp is the wall clock, read through a
  `ValueSource`. Gradle reads it again on every build, so the task
  input is new every time. That one changing value means:
  - On a rebuild with no edits, `generateBrokenDebugBuildStamp`,
    `compileBrokenDebugKotlin`, `dexBuilderBrokenDebug`,
    `mergeProjectDexBrokenDebug` and `packageBrokenDebug` all run
    again, even with the configuration cache reused.
  - After `clean`, the stamp, compile and dex tasks miss the build
    cache because their input changed.
- **fixed** flavor: the stamp is the variant's `versionName`, wired
  in as a lazy task input. A rebuild with no edits has nothing to do
  (all tasks UP-TO-DATE). After `clean`, the stamp, compile and dex
  tasks come back `FROM-CACHE`.

The task outcomes listed above were seen in real runs of this
project with `--console=plain`. No timings are recorded here.

The project also turns on the build-wide settings in
`gradle.properties`: `org.gradle.configuration-cache`,
`org.gradle.caching` and `org.gradle.parallel`. `:core:ui` and
`:feature:checklist` do not depend on each other, so parallel
execution has something to work with.

### A side effect worth knowing about

An earlier version of the broken flavor read the clock with
`providers.provider { Instant.now().toString() }`. With the
configuration cache on, that value was captured when the cache entry
was stored. Later builds reused it, so the tasks were UP-TO-DATE and
the stamp was stale. The build was fast, but the stamp was wrong.
The demo uses a `ValueSource` so the clock is read on every build,
the way a real "fresh every build" stamp behaves.

## Reproduce the break

```sh
./gradlew assembleBrokenDebug
./gradlew assembleBrokenDebug --console=plain
```

The second run reports `5 executed`. To see the build cache miss:

```sh
./gradlew clean
./gradlew assembleBrokenDebug --console=plain
```

`compileBrokenDebugKotlin` is executed instead of `FROM-CACHE`.

## Run the fix

```sh
./gradlew assembleFixedDebug
./gradlew assembleFixedDebug --console=plain
```

The second run reports all tasks UP-TO-DATE. After
`./gradlew clean`, the stamp, compile and dex tasks for the fixed
flavor are `FROM-CACHE`.

`scripts/noop-rebuild.sh broken|fixed` runs the no-edit rebuild
and lists only the tasks that did work.

## Measuring

`scripts/profile-builds.sh` runs "before" (broken flavor with
`--no-configuration-cache --no-build-cache --no-parallel`) and
"after" (fixed flavor, `gradle.properties` defaults) builds with
`--profile`. Reports go to `build/reports/profile/`. The script
prints Gradle's own output and makes up no numbers. Record the
machine and Gradle version next to any number you publish.

This is a small project, so expect seconds, not minutes. The
techniques are what carry over to a large build.

## Install

```sh
./gradlew installBrokenDebug installFixedDebug
```

Package names: `dev.shipit.gradlebuildspeed.broken` and
`dev.shipit.gradlebuildspeed.fixed`. The two install side by side.
