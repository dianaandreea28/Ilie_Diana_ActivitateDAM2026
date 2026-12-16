pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Ilie_Diana_ActivitateDAM2026"
include(":Laborator2-3")
include(":Laborator4-6")
include(":laborator8")
include(":laborator9")
include(":laborator10-11")
include(":lucratpttest")
include(":lucratpttest2")
include(":lucratpttest3")
include(":lucratpttest4")
