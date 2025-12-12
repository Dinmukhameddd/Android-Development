#!/usr/bin/env sh
# Minimal Gradle wrapper script stub.
# If gradle/wrapper/gradle-wrapper.jar is missing, Android Studio can regenerate it:
#   Gradle tool window -> (⋮) -> "Generate Gradle Wrapper"
#
# This file is provided so the project structure matches a standard Gradle project.
DIR="$(cd "$(dirname "$0")" && pwd)"
java -jar "$DIR/gradle/wrapper/gradle-wrapper.jar" "$@"
