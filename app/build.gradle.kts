import java.text.SimpleDateFormat
import java.util.Date
import java.io.FileInputStream
import java.util.Properties

plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    id("com.google.dagger.hilt.android")
    id("org.jetbrains.kotlin.kapt")
    id("kotlin-parcelize")
    id("kotlin-kapt")
    id("com.google.gms.google-services")
//    id("com.google.gms.google-services")
}

//val adsConfig = rootProject.file("adsconfig.properties")
//val adsConfigProperties = Properties()
//adsConfigProperties.load(FileInputStream(adsConfig))

android {
    namespace = "com.afica.wallpaper"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.sorapop.lockscreenios.widgets"
        minSdk = 23
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"

        vectorDrawables {
            useSupportLibrary = true
        }

        multiDexEnabled = true

        val formattedDate = SimpleDateFormat("MM.dd.yyyy").format(Date())
        base.archivesBaseName = "Lockscreen_v${versionName}(${versionCode})_${formattedDate}"

    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }

        debug {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    signingConfigs {
        create("release"){
            storeFile = file("key/lockscreen.jks")
            storePassword = "Affica123456"
            keyAlias = "Affica"
            keyPassword = "Affica123456"
        }
    }

    buildFeatures {
        compose = false
        viewBinding = true
        buildConfig = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    kotlinOptions {
        jvmTarget = "17"
    }

    kotlin {
        jvmToolchain(17)
    }

    lint {
        disable.addAll(
            hashSetOf(
                "ContentDescription",
                "HardcodedText",
                "SpUsage",
                "KotlinNullnessAnnotation",
                "NotifyDataSetChanged",
                "SetTextI18n",
                "DefaultLocale",
                "GradleDynamicVersion",
                "CustomSplashScreen",
                "ClickableViewAccessibility",
                "LockedOrientationActivity",
                "StaticFieldLeak"
            )
        )
    }

//    flavorDimensions +="default"
//    productFlavors {
//        create("appDebug")  {
//            manifestPlaceholders["ad_app_id"] = "ca-app-pub-3940256099942544~3347511713"
//            buildConfigField("String", "inter_splash", adsConfigProperties.getProperty("inter_splash_debug"))
//            buildConfigField("String", "inter_main", adsConfigProperties.getProperty("inter_main_debug"))
//            buildConfigField("String", "appopen_resume", adsConfigProperties.getProperty("appopen_resume_debug"))
//            buildConfigField("String", "native_main", adsConfigProperties.getProperty("native_main_debug"))
//            buildConfigField("String", "native_setting", adsConfigProperties.getProperty("native_setting_debug"))
//            buildConfigField("String", "reward_unlock_image", adsConfigProperties.getProperty("reward_unlock_image_debug"))
//            buildConfigField("Boolean", "build_debug", "true")
//        }
//        create("appProduct") {
//            // ADS CONFIG BEGIN
//            manifestPlaceholders["ad_app_id"] = "ca-app-pub-3940256099942544~3347511713"
//            buildConfigField("String", "inter_splash", adsConfigProperties.getProperty("inter_splash"))
//            buildConfigField("String", "inter_main", adsConfigProperties.getProperty("inter_main"))
//            buildConfigField("String", "appopen_resume", adsConfigProperties.getProperty("appopen_resume"))
//            buildConfigField("String", "native_main", adsConfigProperties.getProperty("native_main"))
//            buildConfigField("String", "native_setting", adsConfigProperties.getProperty("native_setting"))
//            buildConfigField("String", "reward_unlock_image", adsConfigProperties.getProperty("reward_unlock_image"))
//            // ADS CONFIG END
//            buildConfigField ("Boolean", "build_debug", "false")
//        }
//    }
}

dependencies {

    implementation("androidx.core:core-ktx:1.12.0")
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("com.google.android.material:material:1.10.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.activity:activity:1.8.0")
    implementation("com.google.firebase:firebase-analytics:22.3.0")
    testImplementation("junit:junit:4.13.2")
    androidTestImplementation("androidx.test.ext:junit:1.1.5")
    androidTestImplementation("androidx.test.espresso:espresso-core:3.5.1")

    implementation("androidx.multidex:multidex:2.0.1")
    implementation("androidx.preference:preference-ktx:1.2.1")

    // hilt
    implementation("com.google.dagger:hilt-android:2.48.1")
    kapt("com.google.dagger:hilt-compiler:2.48.1")

    // rxkotlin
    implementation("io.reactivex.rxjava3:rxandroid:3.0.2")
    implementation("io.reactivex.rxjava3:rxkotlin:3.0.1")

    //Recycler view
    implementation("androidx.recyclerview:recyclerview:1.3.2")

    //Gson
    implementation("com.google.code.gson:gson:2.10.1")

    // Room Database
    implementation("androidx.room:room-runtime:2.6.0")
    //noinspection KaptUsageInsteadOfKsp
    kapt("androidx.room:room-compiler:2.5.2")

    //shimmer
    implementation("com.facebook.shimmer:shimmer:0.5.0")

    //AdMob
//    implementation("com.google.android.gms:play-services-ads:22.4.0")

    //Firebase
//    implementation("com.google.firebase:firebase-config-ktx:21.5.0")
//    implementation(platform("com.google.firebase:firebase-bom:32.2.3"))
//    implementation("com.google.firebase:firebase-crashlytics-ktx")
//    implementation("com.google.firebase:firebase-analytics-ktx")

    // ViewModel and LiveData
    implementation("androidx.lifecycle:lifecycle-extensions:2.2.0")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.6.2")
    implementation("androidx.lifecycle:lifecycle-common-java8:2.6.2")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.7.3")
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.6.2")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.6.2")

//    navigation
    val nav_version = "2.7.6"
    implementation("androidx.navigation:navigation-fragment-ktx:$nav_version")
    implementation("androidx.navigation:navigation-ui-ktx:$nav_version")

    //dot indicator
    implementation("com.tbuonomo:dotsindicator:5.0")

    // Permission Helper
    implementation("com.github.fondesa:kpermissions-coroutines:3.5.0")

    //Glide
    implementation("com.github.bumptech.glide:glide:4.12.0")
    kapt("com.github.bumptech.glide:compiler:4.12.0")

    //UCrop
    implementation("com.github.yalantis:ucrop:2.2.8")

    //Exo player for smoother video
    implementation ("com.google.android.exoplayer:exoplayer:2.19.0")
    implementation ("com.google.android.exoplayer:exoplayer-ui:2.19.0")

}

// Allow references to generated code
kapt {
    correctErrorTypes = true
}