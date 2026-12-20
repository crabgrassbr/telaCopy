plugins {
    alias(libs.plugins.application)
    alias(libs.plugins.kotlinAndroid)
    alias(libs.plugins.composeCompiler)
}

android {
    namespace = "com.crabgrassbr.telacopy"
    compileSdk = libs.versions.compileSdk.get().toInt()
    defaultConfig {
        minSdk = libs.versions.minSdk.get().toInt()
        applicationId = "com.crabgrassbr.telacopy"
        targetSdk = libs.versions.targetSdk.get().toInt()
        versionCode = 1
        versionName = "0.0.1-dev"
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    buildFeatures {
        compose = true
        buildConfig = true
    }
}

kotlin { jvmToolchain(17) }

dependencies {
    implementation(project(":core:designsystem"))
    implementation(project(":core:preferences"))
    implementation(project(":features:dashboard"))
    implementation(project(":features:settings"))
    implementation(platform(libs.bom))
    implementation(libs.activity)
    implementation(libs.core)
    implementation(libs.splash)
    implementation(libs.navigation)
    implementation(libs.lifecycle)
    implementation(libs.viewmodel)
    implementation(libs.coroutines)
    implementation(libs.ui)
    implementation(libs.foundation)
    implementation(libs.material)
    androidTestImplementation(platform(libs.bom))
    androidTestImplementation(libs.runner)
    androidTestImplementation(libs.extJunit)
    androidTestImplementation(libs.uiTest)
    debugImplementation(libs.uiManifest)
}
