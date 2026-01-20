plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    id("kotlin-kapt")
}

android {
    namespace = "com.example.manajemenkeuanganku"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.manajemenkeuanganku"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildFeatures {
        viewBinding = true
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    kotlinOptions {
        jvmTarget = "11"
    }
}

dependencies {

    // ===== CORE ANDROIDX =====
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat)
    implementation(libs.material)
    implementation(libs.androidx.constraintlayout)
    implementation(libs.androidx.activity)


    // ===== RECYCLERVIEW =====
    implementation("androidx.recyclerview:recyclerview:1.3.2")

    // ===== ROOM DATABASE =====
    implementation("androidx.room:room-runtime:2.6.1")
    implementation("androidx.room:room-ktx:2.6.1")
    kapt("androidx.room:room-compiler:2.6.1")

    // ===== COROUTINES =====
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.7.3")

    // ===== LIFECYCLE (TERBARU & WAJIB viewModels {}) =====
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.4")
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.8.4")
    implementation("androidx.lifecycle:lifecycle-runtime-ktx:2.8.4")

    // ===== FRAGMENT KTX (by viewModels {}) =====
    implementation("androidx.fragment:fragment-ktx:1.6.2")

    implementation("com.google.android.material:material:1.9.0")

    // Untuk build.gradle.kts (Kotlin DSL)
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.7.0")

    // Untuk build.gradle.kts (Kotlin DSL)
    implementation("com.github.PhilJay:MPAndroidChart:v3.1.0")

}
