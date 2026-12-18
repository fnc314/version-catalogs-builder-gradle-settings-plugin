plugins {
  id("dev.fnc314.gradle.plugins.settings.version-catalogs-builder-gradle-settings-plugin") version "3.2.0"
}

versionCatalogsBuilder {
  catalog("libs")
}

dependencyResolutionManagement {
  repositories {
    mavenCentral()
  }
}

rootProject.name = "sample-multi-project-shared-catalog"

include(":app", ":core")
