#!/usr/bin/env bash
# Produces Gradle --profile reports for the "before" and "after"
# setups. It prints no numbers of its own. Read the timings from
# Gradle's output and from build/reports/profile/*.html.
#
# before: broken flavor, configuration cache, build cache and
#         parallel execution turned off on the command line.
# after:  fixed flavor, settings from gradle.properties.
#
# Usage: scripts/profile-builds.sh
set -euo pipefail
cd "$(dirname "$0")/.."

before_flags=(
    --no-configuration-cache
    --no-build-cache
    --no-parallel
)

run() {
    local label="$1"
    shift
    echo
    echo "=== $label"
    echo "./gradlew $*"
    ./gradlew --profile --console=plain "$@" \
        | grep -E 'BUILD|actionable|onfiguration cache'
}

# Start the daemon so the first measured build is not paying for it.
./gradlew help --quiet > /dev/null

# Scenario 1: no-change rebuild (second build of the same task).
./gradlew assembleBrokenDebug "${before_flags[@]}" --quiet > /dev/null
run "before, no-change rebuild" \
    assembleBrokenDebug "${before_flags[@]}"

./gradlew assembleFixedDebug --quiet > /dev/null
run "after, no-change rebuild" assembleFixedDebug

# Scenario 2: clean build (outputs deleted, caches kept).
./gradlew clean --quiet
run "before, clean build" assembleBrokenDebug "${before_flags[@]}"

./gradlew assembleFixedDebug --quiet > /dev/null
./gradlew clean --quiet
run "after, clean build" assembleFixedDebug

echo
echo "Profile reports: build/reports/profile/"
echo "Record the hardware with: sysctl -n machdep.cpu.brand_string"
