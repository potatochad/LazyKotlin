
plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.android")
    id("maven-publish")
}

android {
    namespace = "com.lazy.kotlin"
    compileSdk = 36

    defaultConfig {
        minSdk = 28
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
}

afterEvaluate {
    publishing {
        publications {
            create<MavenPublication>("release") {
                from(components["release"])
                groupId = "com.github.potatochad"
                artifactId = "LazyKotlin"
                version = "1.0.0"
            }
        }
    }
}


dependencies {

implementation("com.google.code.gson:gson:2.11.0")

implementation("androidx.compose.ui:ui-graphics:1.7.0")
implementation("androidx.compose.runtime:runtime:1.7.0")

implementation("androidx.core:core-ktx:1.13.1")
implementation("org.jetbrains.kotlin:kotlin-reflect:2.0.10")

}
