plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
}

// Keep androidx.core aligned with compileSdk 35 + AGP 8.7 (Media3 etc. may request newer)
configurations.configureEach {
    resolutionStrategy {
        force("androidx.core:core:1.15.0")
        force("androidx.core:core-ktx:1.15.0")
    }
}

android {
    namespace = "com.example.hhhh"
    compileSdk = 35

    defaultConfig {
        applicationId = "com.example.hhhh"
        minSdk = 21
        targetSdk = 35
        versionCode = 1
        versionName = "1.0"

    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    kotlinOptions {
        jvmTarget = "11"
        // Media3 (ExoPlayer, PlayerView, SubtitleView, etc.) uses @RequiresOptIn(UnstableApi)
        freeCompilerArgs += "-opt-in=androidx.media3.common.util.UnstableApi"
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.leanback)
    implementation(libs.glide)

    // ExoPlayer + Media3 for full subtitle and video support
    implementation("androidx.media3:media3-exoplayer:1.3.1")
    implementation("androidx.media3:media3-exoplayer-hls:1.3.1")
    implementation("androidx.media3:media3-exoplayer-dash:1.3.1")
    implementation("androidx.media3:media3-exoplayer-smoothstreaming:1.3.1")
    implementation("androidx.media3:media3-ui:1.3.1")
    implementation("androidx.media3:media3-common:1.3.1")
    implementation("androidx.media3:media3-session:1.3.1")

    // Networking
    implementation("com.squareup.retrofit2:retrofit:2.9.0")
    implementation("com.squareup.retrofit2:converter-gson:2.9.0")

    // Coroutines
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")
   //
    implementation("com.github.bumptech.glide:glide:4.13.2")
    //
    implementation("com.google.android.flexbox:flexbox:3.0.0")
    implementation(libs.filament.android)
    annotationProcessor("com.github.bumptech.glide:compiler:4.13.2")

    implementation("jp.wasabeef:glide-transformations:4.3.0")

    implementation("androidx.cardview:cardview:1.0.0")
}