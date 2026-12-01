plugins {
    id("com.android.application")
    id("kotlin-android")
    id("dev.flutter.flutter-gradle-plugin")
}

android {
    namespace = "com.example.face_recognition_flutter_example"
    compileSdk = flutter.compileSdkVersion
    ndkVersion = flutter.ndkVersion

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    kotlinOptions {
        jvmTarget = "17"
    }

    defaultConfig {
        applicationId = "com.example.face_recognition_flutter_example"
        minSdk = flutter.minSdkVersion
        targetSdk = 34
        versionCode = flutter.versionCode
        versionName = flutter.versionName
    }

    buildTypes {
        release {
            signingConfig = signingConfigs.getByName("debug")
        }
    }
}

dependencies {
    // The plugin compiles against this local AAR. The app packages it.
    implementation(files(rootProject.project(":face_recognition_flutter").file("libs/FaceSDKLib-release.aar")))
    // Lint resolves the AAR's activity base classes on the app compile classpath.
    implementation("androidx.appcompat:appcompat:1.6.0")
}

flutter {
    source = "../.."
}
