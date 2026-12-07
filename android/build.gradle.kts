plugins {
    id("com.android.library")
    id("org.jetbrains.kotlin.android")
}

// Kotlin half of rustcanvas-bevy (compile-only so far).
version = "0.0.1"
group = "io.github.trmquang93.rustcanvas.bevy"

android {
    namespace = "io.github.trmquang93.rustcanvas.bevy"
    compileSdk = 36
    defaultConfig { minSdk = 24 }
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
}

dependencies {
    // The app replaces this with its own copy of the kit (`rustcanvas plugin add` adds the substitution).
    implementation("com.github.trmquang93:RustCanvasPluginKit-Android:v0.1.0")   // JitPack: the version is the git tag
}
