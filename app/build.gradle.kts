import java.util.Properties
import java.io.FileInputStream

val localProperties = Properties()

// 2. Definir la ruta al archivo local.properties en la raíz del proyecto.
val localPropertiesFile = rootProject.file("local.properties")

// 3. Si el archivo existe, cargarlo en el objeto Properties.
if (localPropertiesFile.exists()) {
    localProperties.load(FileInputStream(localPropertiesFile))
}
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.kotlin.compose)
    alias(libs.plugins.hilt.plugin)
    alias(libs.plugins.kotlin.kapt)
    id("io.realm.kotlin")
    id("com.google.gms.google-services")
}

android {
    namespace = "com.example.appmovies"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.example.appmovies"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        vectorDrawables {
            useSupportLibrary = true
        }

        // Añadir la clave de API de TMDb de forma segura
        val tmdbApiKey = localProperties.getProperty("tmdb.apiKey") ?: ""
        buildConfigField("String", "TMDB_API_KEY", "\"$tmdbApiKey\"")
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
    }
    buildFeatures {
        compose = true
        buildConfig = true // Habilitar BuildConfig
    }
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.lifecycle.runtime.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)
    implementation(libs.androidx.compose.material3)

    //Hilt
    implementation(libs.hilt.android)
    kapt(libs.hilt.compiler)

    //navigation
    implementation(libs.hilt.navigation)

    //retrofit
    implementation(libs.bundles.retrofit)

    //lifecycle runtime compose
    implementation(libs.lifecycle.compose)

    // Coil (Carga de imágenes)
    implementation("io.coil-kt:coil-compose:2.5.0")

    // Firebase Analytics
    implementation(platform("com.google.firebase:firebase-bom:33.0.0"))
    implementation("com.google.firebase:firebase-analytics-ktx")

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    debugImplementation(libs.androidx.compose.ui.tooling)
    debugImplementation(libs.androidx.compose.ui.test.manifest)

    implementation("io.realm.kotlin:library-base:3.0.0")
}