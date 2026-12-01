group = "com.github.fstaudt"
version = "0.1.0"

plugins {
    id("buildSrc.aoc")
}

val gradleWrapperVersion = extra["gradleWrapperVersion"]
tasks.wrapper {
    gradleVersion = "$gradleWrapperVersion"
}