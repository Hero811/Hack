pluginManagement { repositories { google(); mavenCentral(); gradlePluginPortal() } }
dependencyResolutionManagement { repositories { google(); mavenCentral() } }
rootProject.name = "Lantern"
include(":app")
require(file("app/build.gradle.kts").isFile) { "app/build.gradle.kts is missing: upload the app folder next to settings.gradle.kts" }
