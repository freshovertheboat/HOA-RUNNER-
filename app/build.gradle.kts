plugins { id("com.android.application"); id("org.jetbrains.kotlin.android") }
android {
    namespace = "com.hoa.polycatrunner"
    compileSdk = 36
    defaultConfig {
        applicationId = "com.hoa.polycatrunner"
        minSdk = 26; targetSdk = 36; versionCode = 1; versionName = "1.0"
    }
    compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
    kotlinOptions { jvmTarget = "17" }
}
