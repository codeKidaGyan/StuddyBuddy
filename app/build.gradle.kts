plugins {
    id("com.android.application")
    id("com.google.gms.google-services")
}

android {
    namespace = "com.studybuddy.app"
    compileSdk = 36

    defaultConfig {
        applicationId = "com.studybuddy.app"
        minSdk = 26
        targetSdk = 36
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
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

    buildFeatures {
        viewBinding = true
    }
}

dependencies {


    implementation(libs.appcompat)
    implementation(libs.activity)
    implementation(libs.constraintlayout)

// Firebase BOM
    implementation(platform("com.google.firebase:firebase-bom:32.7.0"))

// Firebase Authentication
    implementation("com.google.firebase:firebase-auth")

// Firebase Firestore
    implementation("com.google.firebase:firebase-firestore")

    implementation("com.github.mhiew:android-pdf-viewer:3.2.0-beta.3")


    implementation(libs.material)

    testImplementation(libs.junit)
    androidTestImplementation(libs.ext.junit)
    androidTestImplementation(libs.espresso.core)


}

