plugins {
  kotlin("jvm") version embeddedKotlinVersion
  id("buildSrc.aoc")
}

repositories {
  mavenCentral()
}

dependencies {
  implementation(project(":shared"))
}

testing {
  suites {
    @Suppress("UnstableApiUsage")
    named<JvmTestSuite>("test") {
      useJUnitJupiter()
      val junitVersion = extra["junitVersion"]
      val assertjVersion = extra["assertjVersion"]
      dependencies {
        implementation("org.junit.jupiter:junit-jupiter-api:${junitVersion}")
        implementation("org.assertj:assertj-core:${assertjVersion}")
        implementation("org.junit.jupiter:junit-jupiter-params:${junitVersion}")
        runtimeOnly("org.junit.jupiter:junit-jupiter-engine:${junitVersion}")
      }
    }
  }
}

adventOfCode {
  year = 2026
}
