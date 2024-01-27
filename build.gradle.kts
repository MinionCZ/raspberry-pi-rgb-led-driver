val ktorVersion: String by project
val kotlinVersion: String by project
val logbackVersion: String by project
val exposedVersion: String by project
val hikariVersion: String by project
val postgresDriverVersion: String by project
val felGitlabUrls: String by project
val felGitlabAccessTokenName: String? by extra
val felGitlabAccessToken: String? by extra
val ledDriverVersion: String by project


plugins {
    kotlin("jvm") version "1.9.22"
    id("io.ktor.plugin") version "2.3.7"
    kotlin("plugin.serialization") version "1.9.22"

}

group = "mam.fel.cvut.cz"
version = "0.0.1"

application {
    mainClass.set("mam.fel.cvut.cz.ApplicationKt")

    val isDevelopment: Boolean = project.ext.has("development")
    applicationDefaultJvmArgs = listOf("-Dio.ktor.development=$isDevelopment")
}

repositories {
    mavenCentral()
    registerGitlabFelRepositories()
}

kotlin {
    jvmToolchain(8)
}

dependencies {
    implementation("io.ktor:ktor-server-core-jvm")
    implementation("io.ktor:ktor-server-netty-jvm")
    implementation("io.ktor:ktor-server-content-negotiation")
    implementation("io.ktor:ktor-serialization-kotlinx-json")
    implementation("ch.qos.logback:logback-classic:$logbackVersion")
    implementation("org.jetbrains.exposed:exposed-core:$exposedVersion")
    implementation("org.jetbrains.exposed:exposed-dao:$exposedVersion")
    implementation("org.jetbrains.exposed:exposed-jdbc:$exposedVersion")
    implementation("com.zaxxer:HikariCP:$hikariVersion")
    implementation("org.postgresql:postgresql:$postgresDriverVersion")
    implementation("cz.fel.mam.ws2812.led.driver:ledDriver:$ledDriverVersion")


    testImplementation("io.ktor:ktor-server-tests-jvm:$ktorVersion")
    testImplementation("org.jetbrains.kotlin:kotlin-test-junit:$kotlinVersion")
}


fun RepositoryHandler.registerGitlabFelRepositories() {
    fun getSystemEnv(name: String): String = System.getenv(name) ?: ""

    fun extractCorrectUsernames(): Pair<String, String> {
        if (felGitlabAccessTokenName != null && felGitlabAccessToken != null) {
            println("Running in local development mode")
            return Pair(felGitlabAccessTokenName!!, felGitlabAccessToken!!)
        }
        println("Running in pipeline")
        return Pair("Job-Token", getSystemEnv("CI_JOB_TOKEN"))
    }

    val (tokenName, token) = extractCorrectUsernames()
    felGitlabUrls
        .split(",")
        .filterNot { it.isBlank() }
        .forEach { gitlabUrl ->
            maven {
                name = "FelGitlabRepository"
                url = uri(gitlabUrl)
                authentication {
                    create("header", HttpHeaderAuthentication::class)
                }
                credentials(HttpHeaderCredentials::class) {
                    name = tokenName
                    value = token
                }
            }
        }
}

