plugins {
    kotlin("jvm") version "2.0.0"
    application
    // 如需 @Serializable 再打開下面這行
    // kotlin("plugin.serialization") version "2.0.0"
}

dependencies {
    val ktor = "2.3.12"

    implementation("io.ktor:ktor-server-core-jvm:$ktor")
    implementation("io.ktor:ktor-server-netty-jvm:$ktor")
    implementation("io.ktor:ktor-serialization-kotlinx-json-jvm:$ktor")
    implementation("io.ktor:ktor-server-content-negotiation-jvm:$ktor")
    implementation("io.ktor:ktor-server-cors-jvm:$ktor")

    testImplementation(kotlin("test"))
    // 如需 JSON 序列化（配合上面的 serialization plugin）再加：
    // implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.7.3")
}

application {
    // 對應 src/main/kotlin/com/example/Application.kt
    mainClass.set("com.example.ApplicationKt")
}

tasks.withType<org.jetbrains.kotlin.gradle.tasks.KotlinCompile> {
    kotlinOptions.jvmTarget = "21"
}
