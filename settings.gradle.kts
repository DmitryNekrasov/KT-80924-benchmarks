pluginManagement {
    repositories {
        mavenLocal()
        gradlePluginPortal()
        mavenCentral()
    }

    // Select the locally published Kotlin build under test: -PkotlinVersion=2.4.255-kt80924base for the baseline.
    val kotlinVersion = settings.providers.gradleProperty("kotlinVersion").getOrElse("2.4.255-kt80924opt")

    plugins {
        kotlin("multiplatform") version kotlinVersion
        id("org.gradle.toolchains.foojay-resolver-convention") version "0.8.0"
    }
}

dependencyResolutionManagement {
    repositories {
        mavenLocal()
        mavenCentral()
    }
}

rootProject.name = "KT-80924-benchmarks"
