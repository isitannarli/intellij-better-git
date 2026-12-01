plugins { kotlin("jvm") }

repositories { mavenCentral() }

dependencies {
    // Match the Kotlin runtime in the oldest supported IDE (2024.3); the IDE supplies it.
    compileOnly("org.jetbrains.kotlin:kotlin-stdlib:2.0.21")
    implementation("com.google.code.gson:gson:2.15.0")
    constraints {
        implementation("com.google.errorprone:error_prone_annotations:2.53.0")
        compileOnly("org.jetbrains:annotations:26.1.0")
        testImplementation("org.jetbrains:annotations:26.1.0")
        testImplementation("org.jspecify:jspecify:1.0.1")
    }
    testImplementation("org.jetbrains.kotlin:kotlin-stdlib:2.0.21")
    testImplementation(platform("org.junit:junit-bom:6.1.3"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

kotlin {
    jvmToolchain(21)
    compilerOptions {
        languageVersion = org.jetbrains.kotlin.gradle.dsl.KotlinVersion.KOTLIN_2_0
        apiVersion = org.jetbrains.kotlin.gradle.dsl.KotlinVersion.KOTLIN_2_0
    }
}
tasks.test { useJUnitPlatform() }
