plugins {
    id("net.fabricmc.fabric-loom")
    `maven-publish`
}

repositories {
    mavenCentral()
    exclusiveContent {
        forRepository {
            maven {
                name = "GeckoLib"
                url = uri("https://dl.cloudsmith.io/public/geckolib3/geckolib/maven/")
            }
        }
        filter {
            includeGroupAndSubgroups("com.geckolib")
        }
    }

    exclusiveContent {
        forRepository {
            maven {
                name = "RedlanceMinecraft"
                url = uri("https://repo.redlance.org/public")
            }
        }
        filter {
            includeGroupAndSubgroups("com.zigythebird.playeranim")
            includeGroupAndSubgroups("org.redlance")
        }
    }
}

loom {
    splitEnvironmentSourceSets()

    mods {
        register("animations-api") {
            sourceSet(sourceSets.main.get())
            sourceSet(sourceSets.getByName("client"))
        }
    }
}

fabricApi {
    configureDataGeneration {
        client = true
        modId = "animations-api"
    }
}

dependencies {
    minecraft("com.mojang:minecraft:${providers.gradleProperty("minecraft_version").get()}")
    implementation("net.fabricmc:fabric-loader:${providers.gradleProperty("loader_version").get()}")
    implementation("net.fabricmc.fabric-api:fabric-api:${providers.gradleProperty("fabric_api_version").get()}")
    implementation("com.geckolib:geckolib-fabric-${providers.gradleProperty("minecraft_version").get()}:${providers.gradleProperty("geckolib_version").get()}")
    implementation("com.zigythebird.playeranim:PlayerAnimationLib:${providers.gradleProperty("pal_version").get()}") {
    capabilities {
        requireCapability("com.zigythebird.playeranim:PlayerAnimationLib-${providers.gradleProperty("minecraft_version").get()}-fabric")
    }
}
}

tasks.processResources {
    val version = version
    inputs.property("version", version)

    filesMatching("fabric.mod.json") {
        expand("version" to version)
    }
}

tasks.withType<JavaCompile>().configureEach {
    options.release = 25
}

java {
    withSourcesJar()

    sourceCompatibility = JavaVersion.VERSION_25
    targetCompatibility = JavaVersion.VERSION_25
}

tasks.jar {
    val projectName = project.name
    inputs.property("projectName", projectName)

    from("LICENSE") {
        rename { "${it}_$projectName" }
    }

    manifest {
        attributes("Bundle-License" to "GPL-3.0-only")
    }
}
publishing {
    publications {
        register<MavenPublication>("mavenJava") {
            from(components["java"])
        }
    }

    repositories {

    }
}
