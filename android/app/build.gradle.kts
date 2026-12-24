plugins { id("com.android.application") version "8.7.3"; id("org.jetbrains.kotlin.android") version "2.0.21" }
android {
 namespace = "com.vxncius.cheatdeck"
 compileSdk = 35
 defaultConfig { applicationId = "com.vxncius.cheatdeck"; minSdk = 26; targetSdk = 34; versionCode = 1; versionName = "0.1.0-alpha" }
 flavorDimensions += "game"
 productFlavors { create("gtavc") { dimension = "game"; applicationIdSuffix = ".gtavc" } }
 sourceSets.getByName("main").assets.srcDir("../../catalog/games")
 compileOptions { sourceCompatibility = JavaVersion.VERSION_17; targetCompatibility = JavaVersion.VERSION_17 }
 kotlinOptions { jvmTarget = "17" }
}