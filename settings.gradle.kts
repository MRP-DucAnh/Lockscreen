pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()

        //ucrop
        maven { url = uri("https://jitpack.io")}
    }
}

rootProject.name = "ProjectBase"
include(":app")
 