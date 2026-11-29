#!/usr/bin/env bash
# Builds one flavor twice with no edits in between and prints the
# tasks that did real work on the second run.
# Usage: scripts/noop-rebuild.sh broken|fixed
set -euo pipefail
cd "$(dirname "$0")/.."

flavor="${1:?usage: scripts/noop-rebuild.sh broken|fixed}"
case "$flavor" in
    broken) task="assembleBrokenDebug" ;;
    fixed) task="assembleFixedDebug" ;;
    *) echo "flavor must be broken or fixed" >&2; exit 1 ;;
esac

echo "First build (warm-up): ./gradlew $task"
./gradlew "$task" --console=plain --quiet > /dev/null

echo "Second build, no edits: ./gradlew $task"
./gradlew "$task" --console=plain \
    | grep -E '^> Task|configuration cache|Configuration cache|actionable' \
    | grep -vE 'UP-TO-DATE|NO-SOURCE|SKIPPED|FROM-CACHE'
