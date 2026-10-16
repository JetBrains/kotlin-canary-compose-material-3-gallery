rootProject.name = "Material-3-gallery"
enableFeaturePreview("TYPESAFE_PROJECT_ACCESSORS")
include(":shared")
include(":androidApp")
include(":desktopApp")
include(":webApp")

pluginManagement {
    repositories {
        google()
        gradlePluginPortal()
        // Mirrors first to avoid HTTP 429 from repo.maven.apache.org on CI; mavenCentral() stays as fallback
        maven("https://cache-redirector.jetbrains.com/repo.maven.apache.org/maven2")
        maven("https://maven-central.storage-download.googleapis.com/maven2/")
        mavenCentral()
        maven("https://packages.jetbrains.team/maven/p/cmp/dev")
        maven("https://packages.jetbrains.team/maven/p/kt/dev")
    }
}

dependencyResolutionManagement {
    repositories {
        google()
        // Mirrors first to avoid HTTP 429 from repo.maven.apache.org on CI; mavenCentral() stays as fallback
        maven("https://cache-redirector.jetbrains.com/repo.maven.apache.org/maven2")
        maven("https://maven-central.storage-download.googleapis.com/maven2/")
        mavenCentral()
        maven("https://packages.jetbrains.team/maven/p/cmp/dev")
        maven("https://packages.jetbrains.team/maven/p/kt/dev")
    }
}
