import io.channel.bezier.gradle.GenerateBezierIconsTask
import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidMultiplatformLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    `maven-publish`
}

val generateBezierIcons = tasks.register<GenerateBezierIconsTask>("generateBezierIcons") {
    iconXmlFiles.from(fileTree("src/main/res/drawable") { include("icon_*.xml") })
    commonOutputDirectory.set(layout.buildDirectory.dir("generated/bezierIcons/commonMain/kotlin"))
    androidOutputDirectory.set(layout.buildDirectory.dir("generated/bezierIcons/androidMain/kotlin"))
}

kotlin {
    android {
        namespace = "io.channel.bezier.compose"
        compileSdk = 36
        minSdk = 23
        compilerOptions { jvmTarget.set(JvmTarget.JVM_17) }
        androidResources.enable = true
        withHostTest { isIncludeAndroidResources = true }
        withDeviceTest {
            instrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
        }
    }
    @OptIn(org.jetbrains.kotlin.gradle.ExperimentalWasmDsl::class)
    wasmJs { browser() }
    iosArm64()
    iosSimulatorArm64()

    applyDefaultHierarchyTemplate {
        common {
            group("nonAndroid") {
                withWasmJs()
                withIos()
            }
        }
    }

    compilerOptions {
        freeCompilerArgs.add("-Xexpect-actual-classes")
    }

    sourceSets {
        commonMain {
            kotlin.srcDir(generateBezierIcons.flatMap { it.commonOutputDirectory })
        }
        commonMain.dependencies {
            api(libs.multiplatform.foundation)
            api(libs.multiplatform.ui)
            api(libs.multiplatform.material)
        }
        commonTest.dependencies { implementation(kotlin("test")) }
        androidMain {
            // MOB-8411..8414에서 점진적으로 이동할 기존 Android 구현입니다.
            kotlin.srcDir("src/main/java")
            kotlin.srcDir(generateBezierIcons.flatMap { it.androidOutputDirectory })
            dependencies {
                implementation(libs.core.ktx)
                implementation(libs.material)
                implementation(libs.ui.tooling.preview)
                implementation(libs.coil)
                implementation(libs.coil.gif)
            }
        }
        getByName("androidHostTest") {
            kotlin.srcDir("src/test/java")
            dependencies { implementation(libs.junit) }
        }
        getByName("androidDeviceTest") {
            kotlin.srcDir("src/androidTest/java")
            dependencies {
                implementation(libs.androidx.test.ext.junit)
                implementation(libs.espresso.core)
                implementation(libs.ui.test.junit4)
                implementation(libs.ui.test.manifest)
            }
        }
    }
}

androidComponents {
    onVariants { variant ->
        // 아이콘 생성기와 기존 XML 소비자의 경로를 유지합니다.
        variant.sources.res?.addStaticSourceDirectory("src/main/res")
    }
}

tasks.matching { it.name == "prepareKotlinIdeaImport" }.configureEach { dependsOn(generateBezierIcons) }

composeCompiler {
    reportsDestination = layout.buildDirectory.dir("compose_compiler")
}
