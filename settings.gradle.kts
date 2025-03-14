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

        //pangle
        maven {
            url = uri("https://artifact.bytedance.com/repository/pangle/")
        }

        //Mintegral
        maven {
            url = uri("https://dl-maven-android.mintegral.com/repository/mbridge_android_sdk_oversea")
        }
    }
}

rootProject.name = "Lockscreen"
include(":app")
include(":ads-lib")
 